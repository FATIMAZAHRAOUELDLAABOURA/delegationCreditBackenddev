package com.Partenariat.Partenariat.Controllers;

import com.Partenariat.Partenariat.Dtos.UserDto;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface UserController {
    ResponseEntity<List<UserDto>> getAllUsers();
    ResponseEntity<UserDto> getUserById(@PathVariable Long id);
    ResponseEntity<UserDto> updateUser(@PathVariable Long id, @RequestBody UserDto dto);
    ResponseEntity<Void> deleteUser(@PathVariable Long id);
}
