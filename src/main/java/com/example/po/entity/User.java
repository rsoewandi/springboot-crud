package com.example.po.entity;

import com.example.po.request.RequestUser;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String phone;
    private String createdBy;
    private String updatedBy;
    private LocalDateTime createdDatetime;
    private LocalDateTime updatedDatetime;

    public static User setRegister(RequestUser req){
        return User.builder().
                firstName(req.getFirstName()).
                lastName(req.getLastName()).
                email(req.getEmail()).
                password(req.getPassword()).
                phone(req.getPhone()).
                createdBy(req.getEmail()).
                createdDatetime(LocalDateTime.now()).
                build();
    }
}
