package empolyee_management;

public class ITDepartment extends Department {
    private double techStackBudget;
    private double certificationBudget;

    public ITDepartment(String departmentId, String name, double techStackBudget, double certificationBudget) {
        super(departmentId, name);
        this.techStackBudget = techStackBudget;
        this.certificationBudget = certificationBudget;
    }

    @Override
    public double calculateDepartmentCosts() {
        return super.calculateDepartmentCosts() + techStackBudget + certificationBudget;
    }
}
