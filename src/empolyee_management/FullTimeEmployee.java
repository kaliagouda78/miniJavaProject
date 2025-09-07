package empolyee_management;

public class FullTimeEmployee extends Employee {
    private double baseSalary;
    private double benefits;

    public FullTimeEmployee(String employeeId, String name, String email, String hiredate,
                            double baseSalary, double benefits) {
        super(employeeId, name, email, hiredate);
        this.baseSalary = baseSalary;
        this.benefits = benefits;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + benefits;
    }

    public double getBaseSalary() {
        return baseSalary;
    }
    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public double getBenefits() {
        return benefits;
    }
    public void setBenefits(double benefits) {
        this.benefits = benefits;
    }

    @Override
    public String toString() {
        return super.toString() + " [FullTimeEmployee salary=" + calculateSalary() + "]";
    }
}
