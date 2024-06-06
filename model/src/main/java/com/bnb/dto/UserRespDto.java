package com.bnb.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;
import java.util.UUID;

@Data
@AllArgsConstructor
public class UserRespDto implements Serializable {

    private String name;
    private String email;
    private String phone;
    private String address;

    public UserRespDto(String name, String email){
        this.name = name;
        this.email=email;
    }


}
