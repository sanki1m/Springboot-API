package com.grocery.inventory.service;

import com.grocery.inventory.entity.Item;
import java.util.List;

public interface ItemService {
    Item createItem(Item item);
    List<Item> getAllItems();
    Item getItemById(Long id);
    Item updateItem(Long id, Item item);
    void deleteItem(Long id);
}