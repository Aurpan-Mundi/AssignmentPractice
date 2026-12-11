package employeeSalaryManagementSystem;

public class Employee {
	
	// Store employee information using encapsulation and a constructor
	
	// Variables
	
	private int employeeId;
	private String employeeName;
	private EmployeeType employeeType;
	private int employeeWorkingHours;
	private double employeeHourlyRate;
	private int employeeRating;
	
	
	// creating Parameterized Constructor
	
	private Employee(int employeeId, String employeeName, EmployeeType employeeType, int employeeWorkingHours,
					  double employeeHourlyRate, int employeeRating) {
		
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.employeeType = employeeType;
		this.employeeWorkingHours = employeeWorkingHours;
		this.employeeHourlyRate = employeeHourlyRate;
		this.employeeRating = employeeRating;
		
	}
	
	// Methods - getter - 6,  setter - 2, generate Employee Id, clean - employee name
	

}
