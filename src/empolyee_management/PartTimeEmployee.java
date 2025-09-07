package empolyee_management;

public class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(String employeeId, String name, String email, String hiredate,
                            double hourlyRate, int hoursWorked) {
        super(employeeId, name, email, hiredate);

        if (hoursWorked < 0 || hoursWorked > 40) {
            System.err.println("Enter valid hours (0-40)");
            System.exit(0);
        }

        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public String toString() {
        return super.toString() + " [PartTimeEmployee salary=" + calculateSalary() + "]";
    }
}
