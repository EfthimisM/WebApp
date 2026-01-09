package com.example.webapp.dto;

import com.example.webapp.entity.Address;
import com.example.webapp.entity.User;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@Getter
@Setter
public class userDTO {
    private Long id;

    private String name;
    private String surname;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthdate;
    private User.genderType gender;

    // Address IDs
    private String homeAddress;
    private  String workAddress;
}