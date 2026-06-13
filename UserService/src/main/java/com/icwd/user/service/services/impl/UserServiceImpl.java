package com.icwd.user.service.services.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.icwd.user.service.entities.User;
import com.icwd.user.service.exceptions.ResourceNotfoundException;
import com.icwd.user.service.repositories.UserRepository;
import com.icwd.user.service.services.UserService;

@Service
public class UserServiceImpl implements UserService {
    
    private final UserRepository userRepository;

    // Constructor injection (no @Autowired is needed if it is the only constructor)
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User saveUser(User user) {
        String randomUserId = UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(String userId) {
        return userRepository.findById(userId).orElseThrow(() -> new ResourceNotfoundException("User with given id is not found on server : " + userId));
    }
}
