package org.example.basicauth.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.basicauth.dto.RegisterDto;
import org.example.basicauth.entity.Users;
import org.example.basicauth.exceptions.CustomException;
import org.example.basicauth.repository.UserRepository;
import org.example.basicauth.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    @Override
    public void register(RegisterDto dto) throws CustomException {

        Optional<Users> optional = userRepository.findByUsername(dto.getUsername());
        if (optional.isPresent()) {
            throw new CustomException("User already exist");
        }

        Users user = Users.builder()
                .role(dto.getRole())
                .username(dto.getUsername())
                .password(passwordEncoder.encode(dto.getPassword()))
                .build();

        userRepository.save(user);

    }
}
