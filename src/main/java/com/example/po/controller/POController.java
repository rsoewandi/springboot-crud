package com.example.po.controller;

import com.example.po.entity.POHeader;
import com.example.po.request.RequestPOHeader;
import com.example.po.service.POService;
import com.example.po.util.ResponseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/po")
@RequiredArgsConstructor
public class POController {

    private final POService poService;

    @PostMapping
    public ResponseEntity<?> createPO(@RequestBody RequestPOHeader req) {
        POHeader resp = poService.createPO(req);
        return ResponseEntity.ok(ResponseUtil.success("PO created successfully",resp));
    }

    @GetMapping
    public ResponseEntity<?> getPO(@RequestParam(required = false) Integer id) {
        if (id != null) {
            return ResponseEntity.ok(ResponseUtil.success("",poService.getPOById(id).get()));
        }
        return ResponseEntity.ok(ResponseUtil.success("",poService.getAllPO()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updatePO(
            @PathVariable Integer id,
            @RequestBody RequestPOHeader req) {

        POHeader resp = poService.updatePO(id, req);
        return ResponseEntity.ok(ResponseUtil.success("PO updated successfully",resp));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteItem(@PathVariable Integer id) {
        poService.deletePO(id);
        return ResponseEntity.ok(ResponseUtil.success("PO deleted successfully",null));
    }
}
