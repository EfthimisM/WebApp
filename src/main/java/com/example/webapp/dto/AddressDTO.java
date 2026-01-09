package com.example.webapp.dto;

import com.example.webapp.entity.Address;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class AddressDTO {
    private Long id;
    private String address;
    private Address.AddressType addressType;
}