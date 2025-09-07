package empolyee_management;

public class Department {
    private String departmentId;
    private String name;
    private Employee employee1;
    private Employee employee2;
    private Employee employee3;
    private Employee employee4;
    private double budget;

    public Department(String departmentId, String name) {
        this.departmentId = departmentId;
        this.name = name;
    }

    public double calculateDepartmentCosts() {
        double total = 0.0;
        if (employee1 != null) total += employee1.calculateSalary();
        if (employee2 != null) total += employee2.calculateSalary();
        if (employee3 != null) total += employee3.calculateSalary();
        if (employee4 != null) total += employee4.calculateSalary();
        return total;
    }

    public boolean addEmployee(Employee e) {
        if (employee1 == null) {
            employee1 = e;
            return true;
        } else if (employee2 == null) {
            employee2 = e;
            return true;
        } else if (employee3 == null) {
            employee3 = e;
            return true;
        } else if (employee4 == null) {
            employee4 = e;
            return true;
        }
        return false;
    }
}
