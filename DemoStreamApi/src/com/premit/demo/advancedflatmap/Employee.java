package com.premit.demo.advancedflatmap;

import java.util.List;

public class Employee {
	private String employeeName;
	private List<String> empSkills;
	
	public Employee(String employeeName, List<String> empSkills) {
		super();
		this.employeeName = employeeName;
		this.empSkills = empSkills;
	}


	public String getEmployeeName() {
		return employeeName;
	}


	public List<String> getEmpSkills() {
		return empSkills;
	}


	@Override
	public String toString() {
		return "Employee [employeeName=" + employeeName + ", empSkills=" + empSkills + "]";
	}
	
	
	
}
