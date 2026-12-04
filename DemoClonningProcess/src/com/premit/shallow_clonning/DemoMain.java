package com.premit.shallow_clonning;

public class DemoMain {
	public static void main(String[] args) {
		
		try {
			Address address = new Address("HYD","TG",500072);
			
			Employee employee = new Employee("101", "Shiva", address);
			
			Employee clonedEmployee = (Employee)employee.getEmployeeCloned();
		
			System.out.println("==Original-Employee-Object==");
			System.out.println("employee : "+employee);
			System.out.println("employee-hashCode:"+employee.hashCode());
			System.out.println("employee.getAddress : "+employee.getAddress());
			System.out.println("address-hashCode:"+employee.getAddress().hashCode());

			System.out.println();
			
			System.out.println("==Cloned-Employee-Object==");
			System.out.println("clonedEmployee : "+clonedEmployee);
			System.out.println("clonedEmployee-hashCode:"+clonedEmployee.hashCode());
			System.out.println("clonedEmployee.getAddress : "+clonedEmployee.getAddress());
			System.out.println("address-hashCode:"+clonedEmployee.getAddress().hashCode());
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
