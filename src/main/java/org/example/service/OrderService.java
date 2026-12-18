package org.example.service;

import org.example.dto.CartLine;
import org.example.dto.OrderLineResponse;
import org.example.dto.OrderRequest;
import org.example.dto.OrderResponse;
import org.example.dto.QuoteResponse;
import org.example.entity.MenuItem;
import org.example.entity.Order;
import org.example.entity.OrderItem;
import org.example.enums.Audience;
import org.example.enums.ItemType;
import org.example.exception.BusinessRuleException;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.MenuItemRepository;
import org.example.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    // one validated cart line: the real menu item from the database + the quantity
    private record Line(MenuItem item, int quantity) {
    }

    private final MenuItemRepository menuItemRepository;
    private final OrderRepository orderRepository;
    private final EligibilityService eligibilityService;
    private final PricingService pricingService;

    public OrderService(MenuItemRepository menuItemRepository,
                        OrderRepository orderRepository,
                        EligibilityService eligibilityService,
                        PricingService pricingService) {
        this.menuItemRepository = menuItemRepository;
        this.orderRepository = orderRepository;
        this.eligibilityService = eligibilityService;
        this.pricingService = pricingService;
    }

    // Calculates the bill and saves nothing (used for the live bill on the page)
    @Transactional(readOnly = true)
    public QuoteResponse quote(OrderRequest request) {
        List<Line> lines = validate(request);
        PricingService.Totals totals = pricingService.calculate(subtotal(lines), request.getAttendanceType());

        List<OrderLineResponse> lineResponses = lines.stream()
                .map(l -> new OrderLineResponse(
                        l.item().getName(),
                        l.quantity(),
                        l.item().getPrice(),
                        l.item().getPrice().multiply(BigDecimal.valueOf(l.quantity()))))
                .toList();

        return new QuoteResponse(lineResponses, totals.subtotal(), totals.coupleDiscount(),
                totals.bulkDiscount(), totals.total());
    }

    // Validates, calculates and saves the order (used at checkout)
    @Transactional
    public OrderResponse create(OrderRequest request) {
        List<Line> lines = validate(request);
        PricingService.Totals totals = pricingService.calculate(subtotal(lines), request.getAttendanceType());

        Order order = new Order();
        order.setCustomerName(request.getCustomerName());
        order.setAge(request.getAge());
        order.setAttendanceType(request.getAttendanceType());
        order.setSubtotal(totals.subtotal());
        order.setCoupleDiscount(totals.coupleDiscount());
        order.setBulkDiscount(totals.bulkDiscount());
        order.setTotal(totals.total());
        order.setCreatedAt(LocalDateTime.now());

        for (Line line : lines) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);                          // fills order_id
            orderItem.setMenuItem(line.item());
            orderItem.setQuantity(line.quantity());
            orderItem.setUnitPrice(line.item().getPrice());     // price comes from the database
            order.getItems().add(orderItem);
        }

        Order saved = orderRepository.save(order);             // cascade saves the items too
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public OrderResponse get(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + id));
        return toResponse(order);
    }


    private List<Line> validate(OrderRequest request) {
        Audience category = eligibilityService.categoryFor(request.getAge());
        boolean canBuyAlcohol = eligibilityService.canBuyAlcohol(request.getAge());

        List<Line> lines = new ArrayList<>();
        boolean hasTicket = false;

        for (CartLine cartLine : request.getItems()) {
            MenuItem item = menuItemRepository.findByCode(cartLine.getItemCode())
                    .orElseThrow(() -> new ResourceNotFoundException("Unknown item: " + cartLine.getItemCode()));

            if (item.getType() == ItemType.TICKET) {
                hasTicket = true;
                if (item.getAudience() != category) {
                    throw new BusinessRuleException(category == Audience.Kids
                            ? "Sorry, you qualify for kids tickets only."
                            : "Adults must purchase adult category tickets.");
                }
            }

            if (item.getType() == ItemType.ALCOHOL && !canBuyAlcohol) {
                throw new BusinessRuleException("You must be 18 or older to buy alcoholic drinks.");
            }

            lines.add(new Line(item, cartLine.getQuantity()));
        }

        if (!hasTicket) {
            throw new BusinessRuleException("At least one ticket is required.");
        }
        return lines;
    }

    private BigDecimal subtotal(List<Line> lines) {
        return lines.stream()
                .map(l -> l.item().getPrice().multiply(BigDecimal.valueOf(l.quantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private OrderResponse toResponse(Order order) {
        List<OrderLineResponse> lines = order.getItems().stream()
                .map(i -> new OrderLineResponse(
                        i.getMenuItem().getName(),
                        i.getQuantity(),
                        i.getUnitPrice(),
                        i.getUnitPrice().multiply(BigDecimal.valueOf(i.getQuantity()))))
                .toList();

        return new OrderResponse(order.getId(), order.getCustomerName(), lines,
                order.getSubtotal(), order.getCoupleDiscount(), order.getBulkDiscount(),
                order.getTotal(), order.getCreatedAt());
    }
}
