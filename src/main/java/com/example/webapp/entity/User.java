package com.example.webapp.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Entity
@Table(name = "users")
@Data
@Getter
@Setter
public class User {

    //ID
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Name
    @Column(nullable = false)
    private String name;

    //Surname
    @Column(nullable = false)
    private String surname;

    //Gender M/F
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private genderType gender;

    //Birthdate
    @Column(nullable = false)
    private LocalDate birthdate;

    // Work address
    @ManyToOne
    @JoinColumn(name = "work_address_id")
    private Address workAddress;

    // Home address
    @ManyToOne
    @JoinColumn(name = "home_address_id")
    private Address homeAddress;

    public enum genderType{
        M,F
    }

    public User(){}
    public User(String name, String surname,
                genderType gender, LocalDate birthdate){
        this.name = name;
        this.surname = surname;
        this.gender = gender;
        this.birthdate = birthdate;
    }

    // Helper methods
    public String getFullName() {
        return name + " " + surname;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", gender='" + gender + '\'' +
                ", birthdate=" + birthdate +
                '}';
    }
}
