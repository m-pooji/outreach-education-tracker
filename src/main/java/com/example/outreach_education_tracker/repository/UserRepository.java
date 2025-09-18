package com.example.outreach_education_tracker.repository;


import com.example.outreach_education_tracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    // Spring Data JPA will automatically create a query for this method
    Optional<User> findByEmail(String email);
}