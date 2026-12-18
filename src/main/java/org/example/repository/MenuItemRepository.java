package org.example.repository;

import org.example.entity.MenuItem;
import org.example.enums.ItemType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {

    Optional<MenuItem> findByCode(String code);


    List<MenuItem> findByType(ItemType type);
}
