package com.time.champ.HRM.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name="passport_details")
public class Passport {
    @Id
    @GeneratedValue
    private int id;
    private int passport_number;
    @OneToOne
    @JoinColumn(name = "emp_id") // ✅ FK here
    @JsonIgnore
    private Employee employee;
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPassport_number() {
        return passport_number;
    }

    public void setPassport_number(int passport_number) {
        this.passport_number = passport_number;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Employee getEmployee() {
        return employee;
    }
}
