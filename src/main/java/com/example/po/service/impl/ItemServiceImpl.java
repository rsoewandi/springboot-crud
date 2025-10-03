package com.example.po.service.impl;

import com.example.po.entity.Item;
import com.example.po.exception.ResourceNotFoundException;
import com.example.po.repo.ItemRepository;
import com.example.po.request.RequestItem;
import com.example.po.service.ItemService;
import com.example.po.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;

    @Override
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    @Override
    public Item getItemById(Integer id) {
        return itemRepository.findById(id).get();
    }

    @Override
    public Item createItem(RequestItem req) {
        Item item = Item.setFromReq(req);
        item.setCreatedBy(SecurityUtils.getCurrentUsername());
        item.setCreatedDatetime(LocalDateTime.now());
        return itemRepository.save(item);
    }

    @Override
    public Item updateItem(Integer id, RequestItem item) {
        Item existing = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + id));

        existing.setName(item.getName());
        existing.setDescription(item.getDescription());
        existing.setPrice(item.getPrice());
        existing.setCost(item.getCost());
        existing.setUpdatedBy(SecurityUtils.getCurrentUsername());
        existing.setUpdatedDatetime(LocalDateTime.now());

        return itemRepository.save(existing);
    }

    @Override
    public void deleteItem(Integer id) {
        if (!itemRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found with id: " + id);
        }
        itemRepository.deleteById(id);
    }
}
