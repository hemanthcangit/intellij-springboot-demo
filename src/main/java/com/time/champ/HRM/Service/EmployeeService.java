package com.time.champ.HRM.Service;

import com.time.champ.HRM.Exception.ResourceNotFoundException;
import com.time.champ.HRM.Model.Employee;
import com.time.champ.HRM.Repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeerepo;

    public List<Employee> getAllEmployees(){
        return employeerepo.findAll();
    }

    public Employee getEmployeeById(int id){
        return employeerepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee Not Found with Id: "+id));
    }

    public Employee saveEmployee(Employee emp){
        return employeerepo.save(emp);
    }
    public Employee updateEmployee(int id,Employee emp){
        Employee existing = employeerepo.findById(id).orElse(null);
        if(existing!=null){
            existing.setName(emp.getName());
            existing.setRole(emp.getRole());
            return employeerepo.save(existing);
        }
        return null;
    }
    public String deleteEmployee(int id) {
        employeerepo.deleteById(id);
        return "Deleted successfully";
    }
}
