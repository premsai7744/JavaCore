package com.premit.shallow_clonning;

public class Employee implements Cloneable{
	private String empId;
	private String empName;
	private Address address;
	
	public Employee(String empId,String empName,Address address) {
		this.empId = empId;
		this.empName = empName;
		this.address = address;
	}

	public Object getEmployeeCloned() throws CloneNotSupportedException {
		Object o = super.clone();
		return o;
	}
	
	
	
	public final String getEmpId() {
		return empId;
	}

	public final String getEmpName() {
		return empName;
	}

	public final Address getAddress() {
		return address;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", address=" + address + "]";
	}
	
}
