package org.example;

import model.Employee;
import repository.EmployeeRepository;
import repository.impl.EmployeeRepositoryImpl;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws SQLException {
        EmployeeRepository employeeRepository = new EmployeeRepositoryImpl();
        Employee employee = new Employee("Ali", "Ali@gmail.com", "IT", 15000);
//        employeeRepository.save(employee);
//        employeeRepository.save(new Employee("Hossein","Hossein@gmail.com","IT",250000));
//        employeeRepository.save(new Employee("Mahdi","Mahdi@gmail.com","IT",300000));
        Employee employee1 = new Employee(1, "Hassan", "H@gmail.com", "Computer", 15000000);
//        employeeRepository.update(employee1);
//        employeeRepository.delete(2);

//        Optional<Employee> byId = employeeRepository.findById(3);
//        if (byId!=null){
//            System.out.println(byId);
//        }
        List<Employee> all = employeeRepository.findAll();
        for (Employee employee2:all){
            System.out.println(employee2);
        }

    }
}