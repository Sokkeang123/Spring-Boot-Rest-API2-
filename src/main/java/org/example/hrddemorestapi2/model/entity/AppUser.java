package org.example.hrddemorestapi2.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppUser {
    private Long userId;
    private String username;
    private String email;
    private String password;
    private String fullName;
}
