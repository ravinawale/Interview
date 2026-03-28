package code;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class SortEmployeeHashMapByValue {

	public static void main(String[] args) {

		Map<Integer,MyEmployee1> map = new HashMap<Integer,MyEmployee1>();
		map.put(2,new MyEmployee1(2,"ravi",5000.00,"D1"));
		map.put(1,new MyEmployee1(1,"ravi",6000.00,"D2"));
		map.put(3,new MyEmployee1(3,"ravi",3000.00,"D1"));
		map.put(4,new MyEmployee1(4,"ravi",7000.00,"D2"));
		
		List<MyEmployee1> lst = Arrays.asList(new MyEmployee1(2,"ravi",5000.00,"D1"),
								 new MyEmployee1(1,"ravi",6000.00,"D2"),
								 new MyEmployee1(3,"ravi",3000.00,"D1"));
				
		Comparator<MyEmployee1> cmp = (e1, e2) -> e2.salary.compareTo(e1.salary);
		//System.out.println("Get Department wise highest salary "+getHighSalaryByDept(map));
		/*System.out.println(map.entrySet().stream()
					  .filter(e -> e.getValue().dept.equals("D1"))
					  .sorted(Map.Entry.comparingByValue(cmp))
					  .findFirst());
					  
		System.out.println(lst.stream()
					  		  .collect(Collectors.groupingBy(MyEmployee1::getDept,
					  				   Collectors.filtering(e -> e.getSalary() > 3000,Collectors.toSet())
									  )));
		/*LinkedHashMap<Integer,Employee> sortedBySalary  
					  = map.entrySet().stream()
					  .sorted(Map.Entry.comparingByValue(cmp))
					  .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue,(e1,e2)-> e1 ,LinkedHashMap::new));
		
					  //.findFirst()
					  //.get().getValue();
					  //.collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue,(e1,e2)-> e1 ,LinkedHashMap::new));
		
		// Sorting by Key
		LinkedHashMap<Integer,Employee> sortedByKey = map.entrySet().stream()
			      .sorted(Map.Entry.comparingByKey())
				  .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue,(e1,e2)-> e1 ,LinkedHashMap::new));
		
		// Sorting by value 
		LinkedHashMap<Integer,Employee> sortedByValue = map.entrySet().stream()
				  .sorted(Map.Entry.comparingByValue(cmp))
				  .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue,(e1,e2)-> e1 ,LinkedHashMap::new));*/
				  
		
		//System.out.println("After : "+sortedBySalary);
		//System.out.println("Sorted : "+sorted);
	}
	
	/*public static Map<String, Set<MyEmployee1>> getHighSalaryByDept(Map<Integer,MyEmployee1> input) {
		Comparator<MyEmployee1> cmp = (e1,e2) -> e2.salary.compareTo(e1.salary);
		
		return input.entrySet().stream()
				  .map(entry -> entry.getValue())
		  		  .collect(Collectors.groupingBy(MyEmployee1::getDept,
		  				  						 Collectors.mapping(MyEmployee1::getSalary),
		  				  						 Collectors.toSet())
						  						);
		  				    //Collectors.filtering(e -> max(e.getSalary()
		}*/
	public static MyEmployee1 getHighSalaryByDept(List<MyEmployee1> list) {
		Comparator<MyEmployee1> cmp = (e1,e2) -> e2.salary.compareTo(e1.salary);
		
		return list.stream()
			.filter(emp -> emp.getDept().equals("D1"))
		    .sorted(cmp)
		    .findFirst().get();
		    //.collect(Collectors.toMap(e -> e.getKey(), e -> e.getValue(), (e1,e2) -> e2 , LinkedHashMap::new));
	}
}

class MyEmployee1{
	Integer id;
	String name;
	Double salary;
	String dept;
	
	public MyEmployee1(Integer id, String name, Double salary,String dept) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.dept=dept;
	}
	
	@Override
	public String toString() {
		return "["+this.id+","+this.name+","+this.salary+","+this.dept+"]";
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

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}
}
