package com.example.lab3pt3.service;

import com.example.lab3pt3.domain.Address;
import com.example.lab3pt3.repository.AddressRepository;
import com.example.lab3pt3.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressService {
    private final AddressRepository addressRepository;

    private final UserRepository userRepository;

    public AddressService(AddressRepository addressRepository, UserRepository userRepository) {
        this.addressRepository = addressRepository;
        this.userRepository = userRepository;
    }
    public List<Address> getAllAddresses()
    {
        return addressRepository.findAll();
    }
    public Address createAddress(Address address)
    {
        addressRepository.save(address);
        return address;
    }
}
