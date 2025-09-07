package empolyee_management;

public class Contractor extends Employee {
    private double contractRate;
    private int contractDuration;

    public Contractor(String employeeId, String name, String email, String hiredate,
                      double contractRate, int contractDuration) {
        super(employeeId, name, email, hiredate);
        this.contractRate = contractRate;
        this.contractDuration = contractDuration;
    }

    @Override
    public double calculateSalary() {
        return contractRate;
    }

    @Override
    public String toString() {
        return super.toString() + " [Contractor salary=" + calculateSalary() + "]";
    }
}
