package com.time.champ.HRM.dto;


import com.time.champ.HRM.Model.Addresses;

import java.util.List;

public class AddressDTO {
    private String city;
    private String state;

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getState() {
        return state;
    }


}
