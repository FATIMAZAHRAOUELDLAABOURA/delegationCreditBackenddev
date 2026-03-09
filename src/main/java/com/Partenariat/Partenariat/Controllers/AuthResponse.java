package com.Partenariat.Partenariat.Controllers;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;
    public AuthResponse() {}

}
