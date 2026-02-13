package com.example.lab3pt3.repository;

import com.example.lab3pt3.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository <User, Long>{

}
