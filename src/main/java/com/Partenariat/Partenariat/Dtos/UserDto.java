package com.Partenariat.Partenariat.Dtos;

import com.Partenariat.Partenariat.Entities.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private Long id;

    private String email;

    private String password;

    private Role role;

    private String region;

    private String province;

}
