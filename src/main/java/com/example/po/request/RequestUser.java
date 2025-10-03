package com.example.po.request;

import lombok.Data;

@Data
public class RequestUser {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String phone;
}
