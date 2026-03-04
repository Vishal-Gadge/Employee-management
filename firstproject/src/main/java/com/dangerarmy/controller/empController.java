package com.dangerarmy.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dangerarmy.model.EmployeeModel;
import com.dangerarmy.service.EmpService;
import com.dangerarmy.service.serviceImplementation.EmpServiceImpl;

@RestController
@RequestMapping("/employee")
public class empController {
    
    //@Autowired
    EmpService empService;

    // constructor dependency injection by maintaining abstraction by using interface
    empController(EmpServiceImpl empServiceImpl){
        this.empService = empServiceImpl;
    }

    @Autowired           //automatically detects required bean
    private String welcomeString;

    @GetMapping()       //default welcome message on /employee route
    public String welcome(){
        return welcomeString;
    }

    @PostMapping("/addEmp")
    public String AddEmployee(@RequestBody EmployeeModel employee){
        return empService.addEmployee(employee);
    }

    @GetMapping("/getEmp")
    public List<EmployeeModel> getAllEmployees(){
        return empService.getAllEmployees();
    }

    @GetMapping("/getEmp/{id}")
    public EmployeeModel getEmployeeById(@PathVariable long id){
        return empService.getEmployeeById(id);
    }

    @DeleteMapping("/delEmp/{id}")
    public String deleteEmployee(@PathVariable("id") long id){
        if (empService.deleteEmployee(id)) {
            return "deleted employee record successfully";
        }
        return "record was not deleted";
    }

    @PutMapping("/updateEmp/{id}")
    public String updateEmployee(@PathVariable long id, @RequestBody EmployeeModel employee){
        if(empService.updateEmployee(id, employee)){
            return "Employee updated successfully";
        }
        return "Employee was not updated";
    }
}