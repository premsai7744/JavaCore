package com.premit.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DemoMain4 {
	public static void main(String[] args) {
		/*
		 Stream : 
		 =>It is used to process elements from Collection in a functional style.(method chaining.)
	     =>Without streams we need to write multiple loops and conditions.
	     ex:
	        Requirement:
	        =>Collect employees whose sal<50000, and collect all emp names and collect them in alphabet order and display them.
		 */
		
		//without stream api:
		System.out.println("==using without Stream Api==");
		List<Employee> empList = Arrays.asList(new Employee(101, "Raj", 40000),new Employee(102, "Akhanda", 60000),
				                               new Employee(103,"Shri",45000));
		List<Employee> empListSalLessThan50000 = new ArrayList<Employee>();
		for(Employee emp : empList) {
			if(emp.getSalary()<50000) {
				empListSalLessThan50000.add(emp);
			}
		}
		
		List<String> empNamesList = new ArrayList<String>();
		for(Employee emp : empListSalLessThan50000) {
			empNamesList.add(emp.getName());
		}
		
		empNamesList.sort((e1,e2)->{
			return e1.compareTo(e2);
		});
		
		empNamesList.forEach(System.out::println);
		
		//With Stream Api : we can write code in functional style(method chaining),
		//                  No need to write multiple loops and conditions manually.
		System.out.println("==using Stream Api==");
		empList.stream()
			   .filter(emp->emp.getSalary()<50000)
			   .map(emp->emp.getName())
			   .sorted()
			   .forEach(System.out::println);
	}
}
