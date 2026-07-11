package com.banco.register.service;

import com.banco.register.database.dto.UserCreateDTO;
import com.banco.register.database.dto.UserResponseDTO;
import com.banco.register.database.dto.UserUpdateDTO;
import com.banco.register.database.model.User;
import com.banco.register.database.repository.UserRepository;
import com.banco.register.exception.EmailAlreadyExistsException;
import com.banco.register.exception.UserNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public User metodoCreate(UserCreateDTO dto){
        if( userRepository.findByEmail(dto.getEmail()).isPresent()){
            throw new EmailAlreadyExistsException("Email já cadastrado");
        }
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setCreatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    public List<UserResponseDTO> metodoListar(){
        return userRepository.findAll()
                .stream()
                .map(user -> new UserResponseDTO(user))
                .toList();

    }

    public User metodoBuscarId(Long id){
       return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Erro ao achar Usuário"));
    }
    public UserResponseDTO buscarPorIdResponse(Long id){
        User user = metodoBuscarId(id);
        return new UserResponseDTO(user);
    }

    public User metodoUpdate(Long id, UserUpdateDTO dto){
        User userAtual = metodoBuscarId(id);

        userAtual.setUsername(dto.getUsername());

        return userRepository.save(userAtual);
    }

    public void metodoDelete(Long id){
        User user = metodoBuscarId(id);
        userRepository.delete(user);
    }
}
