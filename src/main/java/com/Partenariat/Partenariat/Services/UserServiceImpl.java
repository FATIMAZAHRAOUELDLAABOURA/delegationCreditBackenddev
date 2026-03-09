package com.Partenariat.Partenariat.Services;

import com.Partenariat.Partenariat.Dtos.UserDto;
import com.Partenariat.Partenariat.Entities.User;
import com.Partenariat.Partenariat.Repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.Conditions;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;

    public User register(UserDto dto) {
        User user = User.builder()
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .role(dto.getRole())
                .region(dto.getRegion())
                .province(dto.getProvince())
                .build();
        return userRepository.save(user);
    }

    public List<UserDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(user -> modelMapper.map(user, UserDto.class))
                .collect(Collectors.toList());
    }

    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        return modelMapper.map(user, UserDto.class);
    }

    public UserDto updateUser(Long id, UserDto dto) {
        // 1. Récupérer l'utilisateur existant
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // 2. Mapper les autres champs sauf le mot de passe
        modelMapper.getConfiguration().setPropertyCondition(Conditions.isNotNull());
        modelMapper.map(dto, existingUser);

        // 3. Si mot de passe non vide => encoder & mettre à jour (après mapping)
        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        // 4. Sauvegarder
        User updated = userRepository.save(existingUser);

        // 5. Retourner DTO
        return modelMapper.map(updated, UserDto.class);

    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

}
