package repository;

import base.repository.BaseRepository;
import model.Employee;

import java.sql.ResultSet;
import java.sql.SQLException;

public interface EmployeeRepository extends BaseRepository<Employee> {
    void save(Employee employee);

    void update(Employee employee);

    }
