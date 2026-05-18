package com.example.HealthCareApp.Service;

import com.example.HealthCareApp.DTO.User.UserGetDTO;
import com.example.HealthCareApp.DTO.User.UserPostDTO;
import com.example.HealthCareApp.DTO.User.UserUpdateDTO;
import com.example.HealthCareApp.Entity.User;
import com.example.HealthCareApp.Repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    public UserGetDTO save(UserPostDTO dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(dto.getRole());

        return toDTO(repo.save(user));
    }

    public Page<UserGetDTO> getAll(Pageable pageable) {
        return repo.findAll(pageable).map(this::toDTO);
    }

    public UserGetDTO getById(int id) {
        return repo.findById(id).map(this::toDTO).orElse(null);
    }

    public UserGetDTO update(int id, UserUpdateDTO dto) {
        User user = repo.findById(id).orElse(null);

        if (user == null) {
            return null;
        }

        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());

        return toDTO(repo.save(user));
    }

    public void delete(int id) {
        repo.deleteById(id);
    }

    private UserGetDTO toDTO(User user) {
        UserGetDTO dto = new UserGetDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        return dto;
    }
}
