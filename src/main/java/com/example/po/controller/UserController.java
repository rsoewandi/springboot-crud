package com.example.po.controller;

import com.example.po.entity.Item;
import com.example.po.request.RequestItem;
import com.example.po.request.RequestUser;
import com.example.po.service.UserService;
import com.example.po.util.ResponseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<?> getUsers(@RequestParam(required = false) Integer id) {
        if (id != null) {
            return ResponseEntity.ok(ResponseUtil.success("",userService.getUserById(id)));
        }
        return ResponseEntity.ok(ResponseUtil.success("",userService.getAllUsers()));
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody RequestUser req) {
        return ResponseEntity.ok(ResponseUtil.success("User created successfully",userService.createUser(req)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @RequestBody RequestUser req) {
        return ResponseEntity.ok(ResponseUtil.success("User updated successfully",userService.updateUser(id, req)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(ResponseUtil.success("User deleted successfully",null));
    }
}
