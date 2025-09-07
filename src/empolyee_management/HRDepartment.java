package empolyee_management;

public class HRDepartment extends Department {
    private double recruitmentBudget;
    private double trainingBudget;

    public HRDepartment(String departmentId, String name, double recruitmentBudget, double trainingBudget) {
        super(departmentId, name);
        this.recruitmentBudget = recruitmentBudget;
        this.trainingBudget = trainingBudget;
    }

    @Override
    public double calculateDepartmentCosts() {
        return super.calculateDepartmentCosts() + recruitmentBudget + trainingBudget;
    }
}
