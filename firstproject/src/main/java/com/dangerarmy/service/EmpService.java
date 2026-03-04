package com.dangerarmy.service;
import java.util.List;

import com.dangerarmy.model.EmployeeModel;

public interface EmpService {
    
    List<EmployeeModel> getAllEmployees();                      //get
    String addEmployee(EmployeeModel employee);                 //post
    boolean deleteEmployee(long id);                            //delete
    boolean updateEmployee(long id , EmployeeModel employee);   //put
    EmployeeModel getEmployeeById(long id);
}
