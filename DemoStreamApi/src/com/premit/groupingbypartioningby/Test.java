package com.premit.groupingbypartioningby;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test {
	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(
			    new Employee(101, "Ram", 25000, "IT"),
			    new Employee(102, "Sai", 45000, "HR"),
			    new Employee(103, "Krishna", 35000, "IT"),
			    new Employee(104, "Arjun", 55000, "Finance"),
			    new Employee(105, "Ravi", 30000, "HR"),
			    new Employee(106, "John", 60000, "Finance")
			);
		
		//1.Group employees according to their department.
		Map<String, List<Employee>> empsByDept = employees.stream()
		.collect(Collectors.groupingBy(Employee::getDepartment));
		System.out.println("empsByDept : "+empsByDept);
		
		//2.Get IT employees 
		List<Employee> listOfITEmps = empsByDept.get("IT");
		System.out.println("listOfITEmps : "+listOfITEmps);

		/*3.Group employees by salary category
		Requirement:
		- Salary less than 40,000 → Low
		-Salary greater than or equal to 40,000 → High
		*/
		Map<String, List<Employee>> empsBySal = employees.stream()
		.collect(Collectors.groupingBy((emp)-> emp.getEmployeeSalary() < 40000 ? "Low" : "High"));
		System.out.println("empsBySal : "+empsBySal);
		
		/*4.Count employees in each department
		    -How many employees are working in each department?
		*/
		Map<String,Long> noOfEmpsInEachDept   = employees.stream()
		.collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
		System.out.println("noOfEmpsInEachDept : "+noOfEmpsInEachDept);
	}
}
