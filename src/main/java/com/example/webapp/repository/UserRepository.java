package com.example.webapp.repository;

import com.example.webapp.entity.Address;
import com.example.webapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Returns if a user has the given address
    boolean existsByHomeAddress(Address homeAddress);
    boolean existsByWorkAddress(Address workAddress);
}