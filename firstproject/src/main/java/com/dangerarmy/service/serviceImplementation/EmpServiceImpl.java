package com.dangerarmy.service.serviceImplementation;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.dangerarmy.entity.EmployeeEntity;
import com.dangerarmy.model.EmployeeModel;
import com.dangerarmy.repository.EmployeeRepository;
import com.dangerarmy.service.EmpService;

@Service
public class EmpServiceImpl implements EmpService{

    EmployeeRepository employeeRepository;

    EmpServiceImpl(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    @Override
    public String addEmployee(EmployeeModel employee){
        EmployeeEntity employeeEntity = new EmployeeEntity();
        BeanUtils.copyProperties(employee, employeeEntity);
        employeeRepository.save(employeeEntity);
        return "Employee record added successfully!";
    }

    @Override
    public List<EmployeeModel> getAllEmployees(){
        List<EmployeeEntity> employeeEntities = employeeRepository.findAll();
        List<EmployeeModel> employeeList = new ArrayList<>();

        for (EmployeeEntity emp: employeeEntities) {
            EmployeeModel employee = new EmployeeModel();

            BeanUtils.copyProperties(emp, employee);

            // employee.setId(emp.getId());
            // employee.setEmail(emp.getEmail());
            // employee.setName(emp.getName());
            // employee.setPhone(emp.getPhone());

            employeeList.add(employee);
        }
        return employeeList;
    }

    @Override
    public EmployeeModel getEmployeeById(long id) {
        EmployeeEntity employeeEntity = employeeRepository.findById(id).get();
        EmployeeModel employeeModel = new EmployeeModel();
        BeanUtils.copyProperties(employeeEntity, employeeModel);
        return employeeModel;
    }

    @Override
    public boolean deleteEmployee(long id){
        //Instead of findAll() method we can do with findById() also as done in updateEmployee()
        List<EmployeeEntity> employeeEntities = employeeRepository.findAll();
        for(EmployeeEntity employeeEntity : employeeEntities){
            if(id == employeeEntity.getId()){
                employeeRepository.delete(employeeEntity);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean updateEmployee(long id, EmployeeModel employee) {
        Optional<EmployeeEntity> employeeEntityOptional = employeeRepository.findById(id);
        EmployeeEntity employeeEntity = employeeEntityOptional.get();

        //1st way
        // BeanUtils.copyProperties(employee, employeeEntity);

        //2nd way
        employeeEntity.setId(employee.getId());
        employeeEntity.setEmail(employee.getEmail());
        employeeEntity.setName(employee.getName());
        employeeEntity.setPhone(employee.getPhone());
        
        employeeRepository.save(employeeEntity);
        return true;
    }



    
}
























