package com.dangerarmy.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="emp_db")
public class EmployeeEntity {

    @Id
    private long id;

    private String name;
    private String email;
    private String phone;
}
 