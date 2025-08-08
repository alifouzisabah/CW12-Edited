package model;

import base.model.BaseModel;

public class Employee extends BaseModel<Integer> {
    private String fullName;
    private String email;
    private String jobTitle;
    private int salary;

    public Employee(String fullName, String email, String jobTitle, int salary) {
        this.fullName = fullName;
        this.email = email;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    public Employee(Integer id, String fullName, String email, String jobTitle, int salary) {
        super.setId(id);
        this.fullName = fullName;
        this.email = email;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public int getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", jobTitle='" + jobTitle + '\'' +
                ", salary=" + salary +
                '}';
    }
}
