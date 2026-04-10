package com.time.champ.HRM.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Employee")
public class Employee {
    @Id
    @Column(name="id")
    @GeneratedValue
    private int id;
    @Column(name = "name")
    private String name;
    @Column(name = "role")
    private String role;

    @OneToOne(mappedBy = "employee", cascade = CascadeType.ALL)
    private Passport passport;
    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private List<Addresses> addresses;

    public List<Addresses> getAddresses() {
        return addresses;
    }

    public void setAddresses(List<Addresses> addresses) {
        this.addresses = addresses;
    }

    public Passport getPassport() {
        return passport;
    }

    public void setPassport(Passport passport) {
        this.passport = passport;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }


}
