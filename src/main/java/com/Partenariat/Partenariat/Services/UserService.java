package com.Partenariat.Partenariat.Services;

import com.Partenariat.Partenariat.Dtos.UserDto;
import com.Partenariat.Partenariat.Entities.User;


import java.util.List;

public interface UserService {
    User register(UserDto dto);
    List<UserDto> getAllUsers();
    UserDto getUserById(Long id);
    UserDto updateUser(Long id, UserDto dto);
    void deleteUser(Long id);
}
