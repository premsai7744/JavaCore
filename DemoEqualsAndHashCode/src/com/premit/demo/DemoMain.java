package com.premit.demo;

public class DemoMain {
	public static void main(String[] args) {
	
		System.out.println("==product1==");
		Product p1 = new Product();
		p1.setProductName("Iphone");
		System.out.println(p1.getProductName());
		System.out.println(p1.hashCode());
		
		System.out.println("==product2==");
		Product p2 = new Product();
		p2.setProductName("Iphone");
		System.out.println(p2.getProductName());
		System.out.println(p2.hashCode());
		
		//Comparing two objects p1 and p2 using equals(Object) from java.lang.Object class
		boolean result = p1.equals(p2);
		System.out.println("p1 equals p2 : "+result); //false because equals() by default compares object references
		//To compare content of object we need to override equals() method
		
		
	}
}
