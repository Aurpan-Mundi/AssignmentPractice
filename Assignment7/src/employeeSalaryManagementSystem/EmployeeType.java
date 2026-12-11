package employeeSalaryManagementSystem;

public class EmployeeType {

	
	
	// Creating e-num - for employee type - full time, part time, contract
	
	private enum employeeType{
		
		FULL_TIME(" Full_Time"),
		PART_TIME("Part_Time"),
		CONTRACT("Contract");
		
	}
	
	// variable
	
	EmployeeType employeeType;
	
	// constructor
	
	private EmployeeType(EmployeeType employeeType) {
		this.employeeType = employeeType;
		
	}
	
	private EmployeeType getEmployeeType() {
		return employeeType;
	}
	
	
}
