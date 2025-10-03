package com.example.po.service;

import com.example.po.entity.Item;
import com.example.po.request.RequestItem;

import java.util.List;

public interface ItemService {
    List<Item> getAllItems();
    Item getItemById(Integer id);
    Item createItem(RequestItem item);
    Item updateItem(Integer id, RequestItem item);
    void deleteItem(Integer id);
}
