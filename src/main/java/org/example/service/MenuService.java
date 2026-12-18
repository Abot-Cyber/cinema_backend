package org.example.service;

import org.example.dto.MenuItemResponse;
import org.example.repository.MenuItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuService {
    private final MenuItemRepository menuItemRepository;

    public MenuService(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }
    public List<MenuItemResponse>getMenu(){
        return menuItemRepository.findAll()
                .stream()
                .map(item -> new MenuItemResponse(
                        item.getCode(),
                        item.getName(),
                        item.getPrice(),
                        item.getType(),
                        item.getAudience()
                )).toList();
    }
}
