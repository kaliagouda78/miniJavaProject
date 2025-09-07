package empolyee_management;

public class Manager extends FullTimeEmployee {
    private double managementBonus;
    private Employee subordinate1;
    private Employee subordinate2;
    private Employee subordinate3;

    public Manager(String employeeId, String name, String email, String hiredate,
                   double baseSalary, double benefits, double managementBonus) {
        super(employeeId, name, email, hiredate, baseSalary, benefits);
        this.managementBonus = managementBonus;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + managementBonus;
    }

    public boolean addSubordinate(Employee e) {
        if (subordinate1 == null) {
            subordinate1 = e;
            return true;
        } else if (subordinate2 == null) {
            subordinate2 = e;
            return true;
        } else if (subordinate3 == null) {
            subordinate3 = e;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return super.toString() + " [Manager salary=" + calculateSalary() + "]";
    }

	public String getTeamSize1() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getTeamSize() {
		// TODO Auto-generated method stub
		return null;
	}
}
