package com.practice.iSys.Service;

import org.springframework.stereotype.Service;
import com.practice.iSys.Repository.UserRepository;
import jakarta.transaction.Transactional;
import java.util.List;

import com.practice.iSys.DTO.UserDTO;
import com.practice.iSys.Entity.User;

@Service
@Transactional
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    // Get All Users
    public List<User> getAllUsers() {
        return repository.findAll();
    }

    // Create user
    public User createUser(UserDTO dto) {
        User user = new User(dto.getName(), dto.getEmail(), dto.getPhone(), dto.getDescription());
        // Set user properties from DTO
        return repository.save(user);
    }

    // Update user
    public User updateUser(Long id, UserDTO dto) {
        User user = repository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        return repository.save(user);
    }

    // Delete user
    public void deleteUser(Long id) {
        repository.deleteById(id);
    }
}
