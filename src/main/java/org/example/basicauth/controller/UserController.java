package org.example.basicauth.controller;

import io.swagger.v3.oas.annotations.Hidden;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.basicauth.constants.BaseUrl;
import org.example.basicauth.dto.GlobalResponse;
import org.example.basicauth.dto.RegisterDto;
import org.example.basicauth.exceptions.CustomException;
import org.example.basicauth.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping(BaseUrl.API + BaseUrl.V1 + BaseUrl.USER)
public class UserController {

    private final UserService userService;

    @Hidden
    @PostMapping("/register")
    public GlobalResponse<?> register(@Valid @RequestBody RegisterDto dto) throws CustomException {
        userService.register(dto);
        return GlobalResponse.success("SUCCESS");
    }
}
