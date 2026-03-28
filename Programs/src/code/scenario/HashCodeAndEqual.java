package code.scenario;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class HashCodeAndEqual {
	public static void main(String[] args) {
		List<EmployeeLocal> employees = 
				Arrays.asList(new EmployeeLocal(1,"ravi",6000),
							  new EmployeeLocal(2,"aarush",6000),
						      new EmployeeLocal(1,"ravi",6000),
						      new EmployeeLocal(2,"aarush",6000));
				
		//Comparator<EmployeeLocal> cmp = Comparator.comparing(EmployeeLocal::getSalary);
		Map<EmployeeLocal,Double> emp = employees.stream()
				 .collect(Collectors.toMap(e -> e, e -> e.salary,(e1,e2)-> e2,LinkedHashMap::new));
		//System.out.println(employees);
		System.out.println(emp);
	}
}

class EmployeeLocal{
	
	int id;
	String name;
	double salary;
	
	public EmployeeLocal(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(id, name, salary);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		EmployeeLocal other = (EmployeeLocal) obj;
		return id == other.id && Objects.equals(name, other.name)
				&& Double.doubleToLongBits(salary) == Double.doubleToLongBits(other.salary);
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "EmployeeLocal [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
}