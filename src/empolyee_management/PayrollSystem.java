package empolyee_management;

public class PayrollSystem {
    private Employee employee1;
    private Employee employee2;
    private Employee employee3;
    private Employee employee4;
    private Employee employee5;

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
        } else if (employee5 == null) {
            employee5 = e;
            return true;
        }
        return false;
    }

    public double calculatePayroll() {
        double total = 0.0;
        if (employee1 != null) total += employee1.calculateSalary();
        if (employee2 != null) total += employee2.calculateSalary();
        if (employee3 != null) total += employee3.calculateSalary();
        if (employee4 != null) total += employee4.calculateSalary();
        if (employee5 != null) total += employee5.calculateSalary();
        return total;
    }

    public void generatePaySlips() {
        if (employee1 != null) System.out.println("PaySlip - " + employee1.getName() + " : " + employee1.calculateSalary());
        if (employee2 != null) System.out.println("PaySlip - " + employee2.getName() + " : " + employee2.calculateSalary());
        if (employee3 != null) System.out.println("PaySlip - " + employee3.getName() + " : " + employee3.calculateSalary());
        if (employee4 != null) System.out.println("PaySlip - " + employee4.getName() + " : " + employee4.calculateSalary());
        if (employee5 != null) System.out.println("PaySlip - " + employee5.getName() + " : " + employee5.calculateSalary());
    }
}
