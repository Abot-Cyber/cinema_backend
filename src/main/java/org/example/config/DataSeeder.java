package org.example.config;

import org.example.entity.MenuItem;
import org.example.enums.Audience;
import org.example.enums.ItemType;
import org.example.repository.MenuItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {
    private final MenuItemRepository repo;

    public DataSeeder(MenuItemRepository repo){
        this.repo = repo;
    }
    @Override
    public void run(String...args){
        if (repo.count()>0){
            return;
        }
        repo.saveAll(List.of(
                new MenuItem("t-kid-std", "Kid Standard Ticket", new BigDecimal("6.00"), ItemType.TICKET, Audience.Kids),
                new MenuItem("t-kid-3d", "Kid 3D Ticket", new BigDecimal("8.00"), ItemType.TICKET, Audience.Kids),
                new MenuItem("t-adult-std", "Adult Standard Ticket", new BigDecimal("12.00"), ItemType.TICKET, Audience.Adults),
                new MenuItem("t-adult-vip", "Adult VIP Ticket", new BigDecimal("18.00"), ItemType.TICKET, Audience.Adults),
                new MenuItem("s-popcorn", "Medium Popcorn", new BigDecimal("5.00"), ItemType.SNACK, Audience.ALL),
                new MenuItem("s-nachos", "Large Nachos", new BigDecimal("7.00"), ItemType.SNACK, Audience.ALL),
                new MenuItem("d-soda", "Fountain Soda", new BigDecimal("4.00"), ItemType.SNACK, Audience.ALL),
                new MenuItem("a-beer", "Craft Beer", new BigDecimal("8.00"), ItemType.ALCOHOL, Audience.Adults),
                new MenuItem("a-wine", "Red Wine Glass", new BigDecimal("10.00"), ItemType.ALCOHOL, Audience.Adults)
        ));
    }

}
