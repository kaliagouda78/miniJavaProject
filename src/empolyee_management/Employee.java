package empolyee_management;

public class Employee {
    private String employeeId;
    private String name;
    private String email;
    private Address address;
    private String hiredate;
    private Performance performance;

    public Employee(String employeeId, String name, String email, String hiredate) {
        this.employeeId = employeeId;
        this.name = name;
        setEmail(email);
        this.hiredate = hiredate;
    }

    public String getEmployeeId() {
        return employeeId;
    }
    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public Address getAddress() {
        return address;
    }
    public void setAddress(Address address) {
        this.address = address;
    }

    public String getHiredate() {
        return hiredate;
    }
    public void setHiredate(String hiredate) {
        this.hiredate = hiredate;
    }

    public Performance getPerformance() {
        return performance;
    }
    public void setPerformance(Performance performance) {
        this.performance = performance;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            System.out.println("Invalid email: must contain '@'");
        } else {
            this.email = email;
        }
    }

    public double calculateSalary() {
        return 0.0; // base class default
    }

    @Override
    public String toString() {
        return "Employee [id=" + employeeId + ", name=" + name + ", email=" + email + "]";
    }
}
