package employeeSalaryManagementSystem;

public class SalaryManager {
	// Calculate salaries, bonuses and generate reports.

	/*Basic salary is calculated by multiplying working hours by the hourly rate. 
	 * FULL_TIME employees working more than 160 hours receive 1.5 times their hourly rate for overtime hours only. 
	 * PART_TIME and CONTRACT employees do not receive overtime benefits.
	 * 
	 */
	
	
	
	
	public double calculatingBasicSalary(Employee e) {
		
		double basicSalary;
		int overtimeHours;
		double overtimePay;
		
		if((e.getEmployeeType()== EmployeeType.FULL_TIME) && ( e.getEmployeeWorkingHours() > 160 ) ) {
			overtimeHours = e.getEmployeeWorkingHours() - 160;
			overtimePay = overtimeHours*(e.getEmployeeHourlyRate()*1.5);
			basicSalary = 160*(e.getEmployeeHourlyRate())+overtimePay;
			
		}
		else {
			basicSalary = e.getEmployeeWorkingHours()*e.getEmployeeHourlyRate();
		}
		return basicSalary;
	}
	
	// Performance bonus
	/* if rating =5; 10% bonus
	 * if 4 - 5% bonus
	 * 3 or less - no bonus
	 * 
	 */
	
	
	public double calculatingBonus(Employee e) {
		double bonusAmount;
		
		if(e.getEmployeeRating() == 5) {
			bonusAmount = (10.0/100.0)*calculatingBasicSalary(e);			
		}
		else if(e.getEmployeeRating() == 4) {
			bonusAmount = (5.0/100.0)*calculatingBasicSalary(e);	
			
		}
		else {
			bonusAmount = 0.00;
		}
		
		return bonusAmount;
	}
	
	// Calculate FinalSalary = basicSalary+bonus
	
	public double calculatingFinalSalary(Employee e) {
		
		double finalSalary = calculatingBasicSalary(e)+calculatingBonus(e);
		return finalSalary;
		
	}
	
	
	// Let's display - print out the details for employees
	
	public void printingInfo(Employee e) {
		
		System.out.println("Employee ID : " + e.getEmployeeId() + "\n" +
						    "Employee Name : " + e.processingEmployeesName(e.getEmployeeName()) + "\n" +
							"Employee Type : " + e.getEmployeeType() + "\n" +
							"Working Hours : " + e.getEmployeeWorkingHours() + "\n" );
		System.out.printf("Salary : $ %.2f%n ", calculatingBasicSalary(e) ); 
		System.out.printf("Bonus : $ %.2f%n" , calculatingBonus(e) );
		System.out.printf("Final Salary: $ %.2f%n", calculatingFinalSalary(e));
		System.out.println("--------------------------------------------------------------------------");
		
		}
	
	
	// Printing Company Summary
	
	public void printingCompanySummary(Employee[] employees) {
		
		System.out.println("========== COMPANY SUMMARY =====================");
		System.out.println();
		System.out.println();
		
		// total Number of Employees
		System.out.println("Total Employees : " + employees.length);
		
		// Total count of Full time employees
		int countFullTimeEmployees = 0;
		int countPartTimeEmployees = 0;
		int countContractEmployees = 0;
		int countEmployeesWithBonus = 0;
		int countEmployeesWithoutBonus = 0;
		double totalSalaryExpense = 0;
		double highestPaidSalaryAmount = calculatingFinalSalary(employees[0]);
		String highestPaidSalaryEmployeeName = employees[0].processingEmployeesName(employees[0].getEmployeeName());
	
		
		
		for(int i =0; i<employees.length; i++) {
		if(employees[i].getEmployeeType() == EmployeeType.FULL_TIME) {
			  countFullTimeEmployees ++;
		}
		else if(employees[i].getEmployeeType() == EmployeeType.PART_TIME) {
			countPartTimeEmployees++;
			
		}
		else if(employees[i].getEmployeeType() == EmployeeType.CONTRACT) {
			countContractEmployees++;
				}
		
		// Employees With bonus
		if(calculatingBonus(employees[i]) > 0) {
			countEmployeesWithBonus ++;			
		}
		else {
			countEmployeesWithoutBonus++;
		}
		
		
		totalSalaryExpense+= calculatingFinalSalary(employees[i]);
		
		// Highest Paid Salary
		  
		 if(calculatingFinalSalary(employees[i])>highestPaidSalaryAmount) {
			 highestPaidSalaryAmount = calculatingFinalSalary(employees[i]);
			 highestPaidSalaryEmployeeName = employees[i].getEmployeeName();
			 highestPaidSalaryEmployeeName = employees[i].processingEmployeesName(highestPaidSalaryEmployeeName);
			 
		 }
		
		
		
		}
		// Average Salary - total Salary Expense/number of employees
		double averageSalary = totalSalaryExpense/employees.length;
		
		
		
		System.out.println("Full-Time Employees : " + countFullTimeEmployees + "\n" +
							"Part-Time Employees : " + countPartTimeEmployees + "\n" +
							"Contract Employees : " + countContractEmployees);
		System.out.println();
		System.out.println("Employees With Bonus : "+ countEmployeesWithBonus + "\n" +
						   "Employees Without Bonus : " + countEmployeesWithoutBonus
				);
		System.out.println();
		System.out.println("Total Salary Expense : $ " +  totalSalaryExpense + "\n" +
							"Average Salary : $ " + averageSalary
				);
		System.out.println();
		System.out.println("Highest paid Employee : " + highestPaidSalaryEmployeeName + "\n" +
							"Highest Salary : " + highestPaidSalaryAmount
				);
	}
	
	

}
