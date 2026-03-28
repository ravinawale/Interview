package code.design.principle;

public class OpenClosePrinciple {
	// If new type of employee added we need to change class
	// class used at 100 of places will be broken
	// Software entities (classes, modules, functions) should be:
	// Open for extension
	// Closed for modification
}

class Employee_OCP{
	String id;
	String name;
	EmployeeType Type;
	double salary;
	boolean healthInsurance;
	
	public void doTask() {
	}
}

class salaryCalculation_OCP {
	public int calculateSalary(Employee_OCP e) {
		return 0;
	} 
}

class fulltimeEmployeeSalaryCalculation_OCP extends salaryCalculation_OCP {
	public int calculateSalary(Employee_OCP e) {
		return 10000;
	} 
}

class partTimeEmployeeSalaryCalculation_OCP extends salaryCalculation_OCP {
	public int calculateSalary(Employee_OCP e) {
		return 5000;
	} 
}