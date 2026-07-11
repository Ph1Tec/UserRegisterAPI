package com.banco.register.database.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UserCreateDTO {
    private String username;
    private String email;
    private String password;
}
