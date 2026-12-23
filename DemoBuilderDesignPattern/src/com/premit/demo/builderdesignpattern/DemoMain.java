package com.premit.demo.builderdesignpattern;

public class DemoMain {
	public static void main(String[] args) {
		Product product1 = new Product.Builder()
		           					 .id(101)
		           					 .name("Keyboard")
		           					 .price(500.00d)
		           					 .quantity(1)
		           					 .build();
	
		System.out.println("product1:"+product1);
		
		Product product2 = new Product.Builder()
				                      .id(101)
				                      .name("Mouse")
				                      .build();
		
		System.out.println("product2:"+product2);
		
	}
}
