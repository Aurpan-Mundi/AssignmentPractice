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
	
	public Employee(int employeeId, String employeeName, EmployeeType employeeType, int employeeWorkingHours,
					  double employeeHourlyRate, int employeeRating) {
		
		this.employeeWorkingHours = (employeeWorkingHours>0)? employeeWorkingHours:0 ;
		this.employeeHourlyRate = (employeeHourlyRate>0)? employeeHourlyRate:0;
		this.employeeRating = (employeeRating>0 && employeeRating<=5) ? employeeRating:0;
		
		
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.employeeType = employeeType;
	//	this.employeeWorkingHours = employeeWorkingHours;
	//	this.employeeHourlyRate = employeeHourlyRate;
	//	this.employeeRating = employeeRating;
		
		
		
	}
	
	// Methods - getter - 6,  setter - 2, generate Employee Id, clean - employee name
	
	// Getter Method - 1 - Getting Employee ID
	
	 public int getEmployeeId() {
		return employeeId;
	}	 
	 // Getter Method - 2 - Getting Employee Name
	 public String getEmployeeName() {
		 return employeeName;
	 }	 
	 // Getter Method - 3 - Getting EmployeeType
	 public EmployeeType getEmployeeType() {
		 return employeeType;		 
	 }
	 // Getter Method - 4 - Getting Employee Working Hours
	 public int getEmployeeWorkingHours() {
		 return employeeWorkingHours;
	 }
	 // Getter Method -5 - Getting Employee Hourly Rate
	 public double getEmployeeHourlyRate() {
		 return employeeHourlyRate;
	 }
	 // Getter Method - 6 - Getting Employee Rating
	 public int getEmployeeRating() {
		 return employeeRating;
	 }
	 
	 // ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++ 
	 // Setter Method - 1 - Setting Working Hours
	 public void setWorkingHours(int updatedEmployeeWorkingHours) {
		
		 if(updatedEmployeeWorkingHours>0) {
			 this.employeeWorkingHours = updatedEmployeeWorkingHours;
			 
		 }
		 else {
			 System.out.println("Invalid working hours. Hours must be positive.");
		 }		 
		 
	 }
	 // Setter Method - 2 - setting Hourly rate
	 public void setHourlyRate(double updatedEmployeeHourlyRate) {
		
		 if(updatedEmployeeHourlyRate>0) {
			 this.employeeHourlyRate = updatedEmployeeHourlyRate ;
		 }
		 else {
			 System.out.println("Invalid Hourly Pay Rate. Pay Rate must be positive.");
		 }
	 }
	 
	 
	 //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	 // String  processing and employee search
	 
	 public String processingEmployeesName(String name) {
		 // remove space at the front and end of the name - trim() - method
		 name = name.trim();
		 // replace underscore with space
		 if(name.contains("_")) {
			name =  name.replace("_"," " );
		 }
		 // replacing doublespaces with single space
		name = name.replaceAll("\\s+", " ");
		 // Convert All names to Upper case
		name = name.toUpperCase();
			 
		  return name;
	 }
	 
	 // +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	 // generating Email Address for employees
	 
	 public String emailAddress(String name) {
		 String emailAddress;
		 
		 String fullNameOfEmployee = processingEmployeesName(name);
		 String[] nameParts = fullNameOfEmployee.split(" ");
		 /* namePart[0] = firstName
		  * namePart[1] = lastName
		  * what if there is a middle name ?
		  * name[0] = first name
		  * name[array.length-1] = last name
		  */
		 		 
		String emailFirstHalf  = nameParts[0]+"."+nameParts[(nameParts.length -1)];
		 emailAddress = emailFirstHalf.toLowerCase();		 
		 
		 return emailAddress + "@example.com";
	 }
	 
	 
	 
	 

}
