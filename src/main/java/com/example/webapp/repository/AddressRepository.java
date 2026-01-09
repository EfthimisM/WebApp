package com.example.webapp.repository;

import com.example.webapp.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

    // Could return NULL
    // Return the address with a specific address and type
    Optional<Address> findByAddressAndAddressType(String address, Address.AddressType addressType);

}
