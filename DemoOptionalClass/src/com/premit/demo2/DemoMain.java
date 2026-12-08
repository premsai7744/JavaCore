package com.premit.demo2;

import java.util.Optional;

public class DemoMain {
	public static void main(String[] args) {
		
		Optional<String> optional = Product.getProductName(101);
		Optional<String> optional2 = Product.getProductName(102);
		
		
		String nameOfProduct101 = optional.orElse("No product available based on id 101.");
		System.out.println("nameOfProduct101 : "+nameOfProduct101);
		
		String nameOfProduct102 = optional2.orElse("No product available based on id 102.");
		System.out.println("nameOfProduct102 : "+nameOfProduct102);
		
	}
}
