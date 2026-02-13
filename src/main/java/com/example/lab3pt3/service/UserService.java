package com.example.lab3pt3.service;

import com.example.lab3pt3.domain.User;
import com.example.lab3pt3.repository.AddressRepository;
import com.example.lab3pt3.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    private final AddressRepository addressRepository;

    public UserService(UserRepository userRepository, AddressRepository addressRepository)
    {
        this.userRepository=userRepository;
        this.addressRepository=addressRepository;
    }

    public List<User> getAllUsers()
    {
        return userRepository.findAll();
    }

    public User createUser(User user)
    {
        userRepository.save(user);
        return user;
    }
}
