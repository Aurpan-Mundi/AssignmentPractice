package employeeSalaryManagementSystem;

public class EmployeeApp {

	public static void main(String[] args) {
		
		// Creating Employees objects and inistiating values at creation time using constructor
		Employee employee1 = new Employee(101, " john_smith ",EmployeeType.FULL_TIME, 170, 30, 5);
		Employee employee2  = new Employee(102, "SARAH jones", EmployeeType.PART_TIME, 80, 20, 4);
		Employee employee3  = new Employee(103, " david_lee", EmployeeType.CONTRACT, 150, 40, 3);
		Employee employee4  = new Employee(104, "Emma WILSON ", EmployeeType.FULL_TIME, 160, 35, 4);
		Employee employee5  = new Employee(105, " james brown ", EmployeeType.PART_TIME, 60, 25, 2);
		
		
		Employee [] employees = {employee1, employee2, employee3, employee4, employee5};
		
		SalaryManager salaryManager = new SalaryManager();
		
		System.out.println("====================EMPLOYEE SALARY REPORT=======================================");
		System.out.println();
		System.out.println();
			for(int i =0; i<employees.length; i++) {
				salaryManager.printingInfo(employees[i]);
			}
				
			salaryManager.printingCompanySummary(employees);
		
			

	}

}
