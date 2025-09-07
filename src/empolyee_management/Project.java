package empolyee_management;

public class Project {
    private String projectId;
    private String name;
    private String deadline;
    private Employee assignedEmployee1;
    private Employee assignedEmployee2;
    private Employee assignedEmployee3;

    public Project(String projectId, String name, String deadline) {
        this.projectId = projectId;
        this.name = name;
        this.deadline = deadline;
    }

    public boolean assignEmployee(Employee e) {
        if (assignedEmployee1 == null) {
            assignedEmployee1 = e;
            return true;
        } else if (assignedEmployee2 == null) {
            assignedEmployee2 = e;
            return true;
        } else if (assignedEmployee3 == null) {
            assignedEmployee3 = e;
            return true;
        }
        return false;
    }

	public String getProjectId() {
		return projectId;
	}

	public void setProjectId(String projectId) {
		this.projectId = projectId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDeadline() {
		return deadline;
	}

	public void setDeadline(String deadline) {
		this.deadline = deadline;
	}

	public Employee getAssignedEmployee1() {
		return assignedEmployee1;
	}

	public void setAssignedEmployee1(Employee assignedEmployee1) {
		this.assignedEmployee1 = assignedEmployee1;
	}

	public Employee getAssignedEmployee2() {
		return assignedEmployee2;
	}

	public void setAssignedEmployee2(Employee assignedEmployee2) {
		this.assignedEmployee2 = assignedEmployee2;
	}

	public Employee getAssignedEmployee3() {
		return assignedEmployee3;
	}

	public void setAssignedEmployee3(Employee assignedEmployee3) {
		this.assignedEmployee3 = assignedEmployee3;
	}

	public String getTeamSize() {
		
		return null;
	}

	public String getName1() {
		// TODO Auto-generated method stub
		return null;
	}
    
}
