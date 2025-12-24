package com.grocery.inventory.service;

import com.grocery.inventory.entity.Item;
import com.grocery.inventory.repository.ItemRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;

    public ItemServiceImpl(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public Item createItem(Item item) {
        return itemRepository.save(item);
    }

    @Override
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    @Override
    public Item getItemById(Long id) {
        return itemRepository.findById(id).orElse(null);
    }

    @Override
    public Item updateItem(Long id, Item item) {
        Item existing = itemRepository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setName(item.getName());
        existing.setCategory(item.getCategory());
        existing.setQuantity(item.getQuantity());
        existing.setPrice(item.getPrice());
        return itemRepository.save(existing);
    }

    @Override
    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }
}