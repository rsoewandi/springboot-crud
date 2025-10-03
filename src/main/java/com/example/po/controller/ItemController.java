package com.example.po.controller;

import com.example.po.request.RequestItem;
import com.example.po.service.ItemService;
import com.example.po.util.ResponseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @GetMapping
    public ResponseEntity<?> getItems(@RequestParam(required = false) Integer id) {
        if (id != null) {
            return ResponseEntity.ok(ResponseUtil.success("",itemService.getItemById(id)));
        }
        return ResponseEntity.ok(ResponseUtil.success("",itemService.getAllItems()));
    }

    @PostMapping
    public ResponseEntity<?> createItem(@RequestBody RequestItem req) {
        return ResponseEntity.ok(ResponseUtil.success("Item created successfully",itemService.createItem(req)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateItem(@PathVariable Integer id, @RequestBody RequestItem req) {
        return ResponseEntity.ok(ResponseUtil.success("Item updated successfully",itemService.updateItem(id, req)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteItem(@PathVariable Integer id) {
        itemService.deleteItem(id);
        return ResponseEntity.ok(ResponseUtil.success("Item deleted successfully",null));
    }
}
