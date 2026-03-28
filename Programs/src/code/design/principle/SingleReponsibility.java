package code.design.principle;

public class SingleReponsibility {
	//A class (or module) should have only one reason to change.
}

class Employee_SRP{
	String id;
	String name;
	EmployeeType Type;
	double salary;
	boolean healthInsurance;
	
	public void doTask() {}
	//public int calculateSalary() {} -- not employee work
}

//Salary calculation not task of employee move it out side employee class
class salaryCalculation {
	public double calculateSalary(Employee_SRP e) {
		//calculate emplyee salary
		return 0;
	} 
}