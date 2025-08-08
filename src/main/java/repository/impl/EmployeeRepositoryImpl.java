package repository.impl;

import DBUtils.DBUtil;
import base.repository.impl.BaseRepositoryImpl;
import model.Employee;
import repository.EmployeeRepository;

import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeRepositoryImpl extends BaseRepositoryImpl<Employee> implements EmployeeRepository {
    DBUtil dbUtil = new DBUtil();
    @Override
    public String getTableName() {
        return "employee";
    }

    @Override
    public Employee mapResultSet(ResultSet resultSet) throws SQLException {
        return new Employee(
                resultSet.getInt("id"),
                resultSet.getString("full_name"),
                resultSet.getString("email"),
                resultSet.getString("job_title"),
                resultSet.getInt("salary")
        );
    }

    @Override
    public void save(Employee employee) {
        String sql = "insert into employee (full_name , job_title, email, salary) values(?,?,?,?)";
        dbUtil.updateQuery(sql,
                employee.getFullName(),
                employee.getJobTitle(),
                employee.getEmail(),
                employee.getSalary());
    }

    @Override
    public void update(Employee employee) {
        String sql = "update employee set full_name = ?, job_title = ? , email = ? , salary =? where id =?";
        dbUtil.updateQuery(sql,
                employee.getFullName(),
                employee.getJobTitle(),
                employee.getEmail(),
                employee.getSalary(),
                employee.getid());
    }
}
