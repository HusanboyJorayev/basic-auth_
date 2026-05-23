package org.example.basicauth.service;

import org.example.basicauth.dto.RegisterDto;
import org.example.basicauth.exceptions.CustomException;

public interface UserService {

    void register(RegisterDto dto) throws CustomException;
}
