package com.time.champ.HRM.Controller;

import com.time.champ.HRM.Model.Addresses;
import com.time.champ.HRM.Model.Employee;
import com.time.champ.HRM.Model.Passport;
import com.time.champ.HRM.Service.EmployeeService;
import com.time.champ.HRM.dto.AddressDTO;
import com.time.champ.HRM.dto.EmployeeDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class EmployeeController {
    @Autowired
    private EmployeeService empService;

//    public List<Employee> getAllEmployees(){
//        return empService.getAllEmployees();
//    }
//    @GetMapping("emps")
//    public ResponseEntity<List<EmployeeDTO>> getAllEmployees(){
//        List<Employee> employeeList = empService.getAllEmployees();
//        List<EmployeeDTO> dtoList = new ArrayList<>();
//        for(Employee emp: employeeList){
//            EmployeeDTO dto = new EmployeeDTO();
//            dto.setName(emp.getName());
//            dtoList.add(dto);
//        }
//        return ResponseEntity.ok(dtoList);
//    }



//    public Employee getEmployeeById(@PathVariable int id){
//        return empService.getEmployeeById(id);
//    }
//    @GetMapping("emp/{id}")
//    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable int id){
//        Employee emp= empService.getEmployeeById(id);
//        EmployeeDTO dto=new EmployeeDTO();
//        dto.setName(emp.getName());
//        return ResponseEntity.ok(dto);
//
//    }
//    @PutMapping("/emp/update/{id}")
//    public Employee updateEmployee(@PathVariable int id, @RequestBody Employee emp){
//        return empService.updateEmployee(id,emp);
//
//    }
    @PostMapping("/emp-add-dto")
    public EmployeeDTO EmployeeAdd(@RequestBody EmployeeDTO employeeDTO){
        Employee emp = new Employee();
        emp.setName(employeeDTO.getName());
        emp.setRole(employeeDTO.getRole());

        List<Addresses> addressList = new ArrayList<>();

        if(employeeDTO.getAddresses()!=null){
            for(AddressDTO addrDTO : employeeDTO.getAddresses()){
                Addresses addr = new Addresses();
                addr.setCity(addrDTO.getCity());
                addr.setState(addrDTO.getState());
                addr.setEmployee(emp);
                addressList.add(addr);

            }
        }
        emp.setAddresses(addressList);

        Employee saved = empService.saveEmployee(emp);

        // 🔁 ENTITY → DTO
        EmployeeDTO response = new EmployeeDTO();
        response.setName(saved.getName());
        response.setRole(saved.getRole());

        return response;


    }

//    @PostMapping("/passport")
//    public Employee savePassport(@RequestBody Passport pass){
//        if(pass.getEmployee() == null || pass.getEmployee().getId() == 0){
//            throw new RuntimeException("Employee ID is required");
//        }
//
//        Employee emp = empService.getEmployeeById(pass.getEmployee().getId());
//
//        if(emp == null){
//            throw new RuntimeException("Employee not found");
//        }
//
//        pass.setEmployee(emp);
//        emp.setPassport(pass);
//
//        return empService.saveEmployee(emp);
//
//    }
//    @PostMapping("/emp")
//    public ResponseEntity<EmployeeDTO> addEmployee(@Valid @RequestBody EmployeeDTO dto){
//        Employee emp = new Employee();
//        emp.setName(dto.getName());
//        emp.setId(dto.getId());
//        emp.setRole(dto.getRole());
//        Employee saved = empService.saveEmployee(emp);
//        EmployeeDTO response = new EmployeeDTO();
//        response.setName(saved.getName());
//        response.setId(saved.getId());
//        response.setRole(saved.getRole());
//        return ResponseEntity.status(201).body(response);
//    }
//    @DeleteMapping("/emp/delete/{id}")
//    public String deleteEmployee(@PathVariable int id) {
//        return empService.deleteEmployee(id);
//    }
}
