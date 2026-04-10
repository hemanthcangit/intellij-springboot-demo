package com.time.champ.HRM.dto;
import com.time.champ.HRM.Model.Addresses;
import jakarta.validation.constraints.*;

import java.util.List;

public class EmployeeDTO {
    @NotBlank(message = "Name should not be empty")
    private String name;
    @NotNull(message = "Id should not be null")
    private int id;
    private String role;
    //getters and Setters
    private List<AddressDTO> addresses;



    public void setId(@NotNull(message = "Id should not be null") int id) {
        this.id = id;
    }
    @NotNull(message = "Id should not be null")
    public int getId() {
        return id;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }



    public void setName(@NotBlank(message = "Name should not be empty") String name) {
        this.name = name;
    }
    @NotBlank(message = "Name should not be empty")
    public String getName() {
        return name;
    }

    public void setAddresses(List<AddressDTO> addresses) {
        this.addresses = addresses;
    }

    public List<AddressDTO> getAddresses() {
        return addresses;
    }
}
