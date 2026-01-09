package com.example.webapp.controller;

import com.example.webapp.dto.userDTO;
import com.example.webapp.entity.Address;
import com.example.webapp.entity.User;
import com.example.webapp.repository.AddressRepository;
import com.example.webapp.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@Controller
public class UsersController {

    private final UserRepository userRepository;
    private final AddressRepository addressRepository;

    // needed for spring
    public UsersController(UserRepository userRepository, AddressRepository addressRepository) {
        this.userRepository = userRepository;
        this.addressRepository = addressRepository;
    }

    // Show the create-user form
    // HTTP GET
    @GetMapping("/createuser")
    public String showCreateUserForm(Model model) {
        model.addAttribute("user", new User());
        return "create-user";
    }

    // Handle form submission
    // HTTP POST
    @PostMapping("/users")
    public String createUser(@ModelAttribute userDTO userForm) {
        // Convert form to entity
        User user = new User(
                userForm.getName(),
                userForm.getSurname(),
                userForm.getGender(),
                userForm.getBirthdate()
        );

        // Save
        userRepository.save(user);

        // Handle Home Address
        if (userForm.getHomeAddress() != null && !userForm.getHomeAddress().isEmpty()) {
            // check if address exists
            Address home = addressRepository
                    .findByAddressAndAddressType(userForm.getHomeAddress(), Address.AddressType.HOME)
                    .orElse(null);

            // if it doesnt create a new one
            if (home == null) {
                home = new Address(Address.AddressType.HOME);
                home.setAddress(userForm.getHomeAddress());
                addressRepository.save(home);
            }

            user.setHomeAddress(home);
        }

        // Handle Work Address
        if (userForm.getWorkAddress() != null && !userForm.getWorkAddress().isEmpty()) {
            // check if it exists as a work address
            Address work = addressRepository
                    .findByAddressAndAddressType(userForm.getWorkAddress(), Address.AddressType.WORK)
                    .orElse(null);

            // if not create a new work address
            if (work == null) {
                work = new Address(Address.AddressType.WORK);
                work.setAddress(userForm.getWorkAddress());
                addressRepository.save(work);
            }

            user.setWorkAddress(work);
        }

        // Update user with the address
        userRepository.save(user);
        return "redirect:/users";
    }

    // HTTP GET
    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "list-users";
    }

    @GetMapping("/home")
    public String index() {
        return "index";
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        User user = userRepository.findById(id).orElse(null);

        // Check if the user exists
        if (user == null) {
            return ResponseEntity.notFound().build();
        }


        // Get user's addresses
        Address homeAddress = user.getHomeAddress();
        Address workAddress = user.getWorkAddress();

        //Remove user to address relationship
        user.setHomeAddress(null);
        user.setWorkAddress(null);
        userRepository.save(user);

        // Delete user
        userRepository.deleteById(id);


        // check if the address is still used by someone
        if (homeAddress != null) {
            boolean homeUsedByOthers = userRepository.existsByHomeAddress(homeAddress);
            if (!homeUsedByOthers) {
                addressRepository.delete(homeAddress);
            }
        }

        if (workAddress != null) {
            boolean workUsedByOthers = userRepository.existsByWorkAddress(workAddress);
            if (!workUsedByOthers) {
                addressRepository.delete(workAddress);
            }
        }

        return ResponseEntity.ok().build();
    }



}
