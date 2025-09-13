package com.challenge.api.dto;


public class CreateEmployeeRequest {


    private String first_name;
    private String last_name;
    private Integer salary;
    private Integer age;
    private String job_title;
    private String email;


    public CreateEmployeeRequest() {
    }


    public String getFirst_name() {
        return first_name;
    }


    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }


    public String getLast_name() {
        return last_name;
    }


    public void setLast_name(String last_name) {
        this.last_name = last_name;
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


    public String getJob_title() {
        return job_title;
    }


    public void setJob_title(String job_title) {
        this.job_title = job_title;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


}