package com.banco.register.controller;


import com.banco.register.database.dto.UserCreateDTO;
import com.banco.register.database.dto.UserResponseDTO;
import com.banco.register.database.dto.UserUpdateDTO;
import com.banco.register.database.model.User;
import com.banco.register.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@RequestBody UserCreateDTO dto){
        return userService.metodoCreate(dto);
    }
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<UserResponseDTO> listar(){
        return userService.metodoListar();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UserResponseDTO search(@PathVariable Long id){
        return userService.buscarPorIdResponse(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public User update(@PathVariable Long id, @RequestBody UserUpdateDTO dto){
        return userService.metodoUpdate(id,dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void delete(@PathVariable Long id){
        userService.metodoDelete(id);
    }
}
