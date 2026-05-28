package com.helpdeskticketingsystem.repository;

import com.helpdeskticketingsystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findAllByOrderByNameAsc();

    Optional<User> findByEmailIgnoreCase(String email);
}
