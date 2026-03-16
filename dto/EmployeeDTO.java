package tech.codehunt.dto;

public class EmployeeDTO {

    private String username;
    private String password;
    private String fullName;
    private String address;
    private int salary;

    public EmployeeDTO() {

    }

    public EmployeeDTO(String username, String password, String fullName, String address, int salary) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.address = address;
        this.salary = salary;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
}
