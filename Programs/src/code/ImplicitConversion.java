package code;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ImplicitConversion {
	
	public static void main(String[] args)
	{
		List<MyEmployee> emp = new ArrayList<MyEmployee>();
		emp.add(new MyEmployee(2,"ravi",5000.00));
		emp.add(new MyEmployee(1,"ravi",6000.00));
		emp.add(new MyEmployee(3,"ravi",3000.00));
		
		Comparator<MyEmployee> cmp = (e1, e2) -> e2.salary.compareTo(e1.salary);
		Optional<MyEmployee> sortedEmp = emp.stream()
							.sorted(cmp)
							.skip(1)
							.findFirst();
		
		System.out.println("Max => "+sortedEmp);
		Map<String,Long> data= new HashMap();
	}
}

class MyEmployee{
	
	Integer id;
	String name;
	Double salary;
	
	public MyEmployee(Integer id, String name, Double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	@Override
	public String toString() {
		return "["+this.id+","+this.name+","+this.salary+"]";
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}
}

