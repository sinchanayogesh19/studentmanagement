package javaprj.studentmanagement;

public class Employee {
	private long empId;
	private String empName;
	private double empSalary;
	private long empContact;
	private String empEmail;
	
	public Employee(long empId, String empName, double empSalary, long empContact, String empEmail) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empSalary = empSalary;
		this.empContact = empContact;
		this.empEmail = empEmail;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empSalary=" + empSalary + ", empContact="
				+ empContact + ", empEmail=" + empEmail + "]";
	}

}
