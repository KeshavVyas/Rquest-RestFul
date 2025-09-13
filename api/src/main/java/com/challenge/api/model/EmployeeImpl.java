package com.challenge.api.model;


import java.time.Instant;
import java.util.UUID;


public class EmployeeImpl implements Employee {


    private UUID uuid;
    private String first_name;
    private String last_name;
    private String full_name;
    private Integer salary;
    private Integer age;
    private String job_title;
    private String email;
    private Instant contract_hire_date;
    private Instant contract_termination_date;


    public EmployeeImpl() {
    }


    public EmployeeImpl(String first_name, String last_name, Integer salary, Integer age, String job_title, String email) {
        this.first_name = first_name;
        this.last_name = last_name;
        this.salary = salary;
        this.age = age;
        this.job_title = job_title;
        this.email = email;
        this.full_name = first_name + " " + last_name;
        this.contract_hire_date = Instant.now();
    }


    public UUID getUuid() {
        return uuid;
    }


    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }


    public String getFirstName() {
        return first_name;
    }


    public void setFirstName(String first_name) {
        this.first_name = first_name;
    }


    public String getLastName() {
        return last_name;
    }


    public void setLastName(String last_name) {
        this.last_name = last_name;
    }


    public String getFullName() {
        return full_name;
    }


    public void setFullName(String full_name) {
        this.full_name = full_name;
    }


    public Integer getSalary() {
        return salary;
    }


    public void setSalary(Integer salary) {
        this.salary = salary;
    }


    public Integer getAge() {
        return age;
    }


    public void setAge(Integer age) {
        this.age = age;
    }


    public String getJobTitle() {
        return job_title;
    }


    public void setJobTitle(String job_title) {
        this.job_title = job_title;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public Instant getContractHireDate() {
        return contract_hire_date;
    }


    public void setContractHireDate(Instant contract_hire_date) {
        this.contract_hire_date = contract_hire_date;
    }


    public Instant getContractTerminationDate() {
        return contract_termination_date;
    }


    public void setContractTerminationDate(Instant contract_termination_date) {
        this.contract_termination_date = contract_termination_date;
    }


}