package empolyee_management;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ITDepartment itDept = new ITDepartment("D101", "IT", 200000, 50000);
        HRDepartment hrDept = new HRDepartment("D102", "HR", 100000, 30000);

        System.out.print("How many employees do you want to add? ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        Employee[] employees = new Employee[n];
        Manager manager = null;

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1));

            System.out.print("ID: ");
            String id = sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Hire Date: ");
            String hireDate = sc.nextLine();

            System.out.println("Choose Employee Type:");
            System.out.println("1. FullTimeEmployee");
            System.out.println("2. PartTimeEmployee");
            System.out.println("3. Contractor");
            System.out.println("4. Manager");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            // Salary/Rate input based on type
            switch (choice) {
                case 1:
                    System.out.print("Base Salary: ");
                    double base = sc.nextDouble();
                    System.out.print("Benefits: ");
                    double benefits = sc.nextDouble();
                    sc.nextLine();
                    employees[i] = new FullTimeEmployee(id, name, email, hireDate, base, benefits);
                    break;
                case 2:
                    System.out.print("Hourly Rate: ");
                    double hr = sc.nextDouble();
                    System.out.print("Hours Worked: ");
                    int hw = sc.nextInt();
                    sc.nextLine();
                    employees[i] = new PartTimeEmployee(id, name, email, hireDate, hr, hw);
                    break;
                case 3:
                    System.out.print("Contract Rate: ");
                    double cr = sc.nextDouble();
                    System.out.print("Contract Duration (months): ");
                    int cd = sc.nextInt();
                    sc.nextLine();
                    employees[i] = new Contractor(id, name, email, hireDate, cr, cd);
                    break;
                case 4:
                    System.out.print("Base Salary: ");
                    double mBase = sc.nextDouble();
                    System.out.print("Benefits: ");
                    double mBen = sc.nextDouble();
                    System.out.print("Management Bonus: ");
                    double mBonus = sc.nextDouble();
                    sc.nextLine();
                    manager = new Manager(id, name, email, hireDate, mBase, mBen, mBonus);
                    employees[i] = manager;
                    break;
                default:
                    System.out.println("Invalid choice. Skipping this employee.");
            }

            // Step 4: Address input
            System.out.println("\nEnter Address for " + name);
            System.out.print("Street: "); String street = sc.nextLine();
            System.out.print("City: "); String city = sc.nextLine();
            System.out.print("State: "); String state = sc.nextLine();
            System.out.print("ZipCode: "); String zip = sc.nextLine();
            Address addr = new Address(street, city, state, zip);
            employees[i].setAddress(addr);

            // Step 5: Performance input
            System.out.println("\nEnter Performance for " + name);
            System.out.print("Rating (1.0 - 5.0): "); double rating = sc.nextDouble();
            sc.nextLine();
            System.out.print("Review Date: "); String reviewDate = sc.nextLine();
            System.out.print("Comments: "); String comments = sc.nextLine();
            Performance perf = new Performance(rating, reviewDate, comments, "Goal1", "Goal2", "Goal3");
            employees[i].setPerformance(perf);
        }

        // Step 6: After all employees created, assign departments using switch
        for (Employee e : employees) {
            System.out.println("\nAssign department for " + e.getName());
            System.out.println("1. IT Department");
            System.out.println("2. HR Department");
            System.out.print("Enter choice: ");
            int deptChoice = sc.nextInt();
            sc.nextLine();

            switch (deptChoice) {
                case 1:
                    itDept.addEmployee(e);
                    System.out.println(e.getName() + " added to IT Department.");
                    break;
                case 2:
                    hrDept.addEmployee(e);
                    System.out.println(e.getName() + " added to HR Department.");
                    break;
                default:
                    System.out.println("Invalid department choice. Skipping assignment.");
            }
        }

        // Step 7: Manager adds subordinates
        if (manager != null) {
            for (Employee e : employees) {
                if (e != null && e != manager) {
                    manager.addSubordinate(e);
                }
            }
            System.out.println("\nManager " + manager.getName() + " has " + manager.getTeamSize() + " subordinates.");
        }
        Project prj = new Project("P101", "ERP Implementation", "2025-06-30");
        for (Employee e : employees) {
            if (e != null) prj.assignEmployee(e);
        }
        System.out.println("\nProject " + prj.getName() + " Team Size: " + prj.getTeamSize());
        System.out.println("\n=== Employee Salaries ===");
        for (Employee e : employees) {
            if (e != null) {
                System.out.println(e.getName() + " → " + e.calculateSalary());
            }
        }
        System.out.println("\n=== Department Costs ===");
        System.out.println("IT Dept Costs: " + itDept.calculateDepartmentCosts());
        System.out.println("HR Dept Costs: " + hrDept.calculateDepartmentCosts());

        PayrollSystem payroll = new PayrollSystem();
        for (Employee e : employees) {
            if (e != null) payroll.addEmployee(e);
        }
        System.out.println("\n=== Payroll System ===");
        System.out.println("Total Payroll: " + payroll.calculatePayroll());
        payroll.generatePaySlips();

        sc.close();
    }
}
