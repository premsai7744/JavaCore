package com.premit.demo.builderdesignpattern.withlombok;

public class DemoMain {
	public static void main(String[] args) {
		Product product1 = new Product.ProductBuilder()
		                  			  .id(101)
		                  			  .name("TV")
		                  			  .price(10000.00)
		                  			  .quantity(1)
		                  			  .build();
		
		System.out.println("product1 : "+product1);
		
		Product product2 = new Product.ProductBuilder()
    			  .id(101)
    			  .name("Laptop")
    			  .build();

		System.out.println("product2 : "+product2);
	}
}
