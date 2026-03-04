package com.dangerarmy.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data                    //getters and setters
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeModel {
    private long id;
    private String name;
    private String email;
    private String phone;
}
