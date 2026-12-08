package com.premit.demo;

import java.util.Optional;

public class DemoOptionalClass {

	public static void main(String[] args) {
		//Creating optional class using of()
		Optional<String> optional1 = Optional.of("Java");
		System.out.println("optional1 : "+optional1);
	
		/*
		//If we pass null valued to of() method will we will get NullPointer exception.
		Optional<String> optional2 = Optional.of(null);
		System.out.println("optional2 : "+optional2);
		*/
		
		//To create optional object without any value.
		Optional<String> optional3 = Optional.empty();
		System.out.println("optional3 : "+optional3);
	
		//To create optional object when the supplied value can be null or non null value
	//	String name = null;
		String name = "Java";
		Optional<String> optional4 = Optional.ofNullable(name);
		System.out.println(optional4);
		
		
		//Optional methods:
		//1.isPresent(): if value is present returns true else returns false.
		Optional<String> optional5 = Optional.of("Java");
		boolean isValuePresent1 = optional5.isPresent();
		System.out.println("isValuePresent1 : "+isValuePresent1);
	
		Optional<String> optional6 = Optional.empty();
		boolean isValuePresent2 = optional6.isPresent();
		System.out.println("isValuePresent2 : "+isValuePresent2);
		
		//2.isEmpty(): if value is not present or not, if value not present then returns true else returns false.
		Optional<String> optional7 = Optional.of("Java");
		boolean isValuePresent3 = optional7.isEmpty();
		System.out.println("isValuePresent3 : "+isValuePresent3);
	
		Optional<String> optional8 = Optional.empty();
		boolean isValuePresent4 = optional8.isEmpty();
		System.out.println("isValuePresent4 : "+isValuePresent4);
			
		/*3.get(): to get value inside optional object, but if you try to get value from empty object
		            you'll get noSuchElement exception*/
		Optional<String> optional9 = Optional.of("Java");
		String valueFromOptional9 = optional9.get();
		System.out.println("valueFromOptional9 : "+valueFromOptional9);
		
		/*
		Optional<String> optional10 = Optional.empty();
		String valueFromOptional10 = optional10.get(); //No such element exeption youll'get bcz optional object has empty value
		System.out.println("valueFromOptional10 : "+valueFromOptional10);
		*/
		
		//4.orElse(): return actual value if value present, if value not present then returns default value.
		Optional<String> optional11 = Optional.empty();
		String valueFromOptional11 = optional11.orElse("default value");
		System.out.println("valueFromOptional11 : "+valueFromOptional11);
		
		Optional<String> optional12 = Optional.of("Java");
		String valueFromOptional12 = optional12.orElse("default value");
		System.out.println("valueFromOptional12 : "+valueFromOptional12);
		
		//5.orElseGet(): return actual value if value present, if value not present then returns default value from supplier.
		Optional<String> optional13 = Optional.empty();
		String valueFromOptional13 = optional13.orElseGet(()->"Default value");
		System.out.println("valueFromOptional13 : "+valueFromOptional13);
		
		Optional<String> optional14 = Optional.of("Java");
		String valueFromOptional14 = optional14.orElseGet(()->"Default value");
		System.out.println("valueFromOptional14 : "+valueFromOptional14);
		
		/*
		6.orElseThrow(): return actual value if value is present, if not throws an exception.
		
		Optional<String> optional15 = Optional.empty();
		String valueFromOptional15 = optional15.orElseThrow(()->new RuntimeException("Value not found"));
		System.out.println("valueFromOptional15 : "+valueFromOptional15);
		*/
		
		Optional<String> optional16 = Optional.of("Java");
		String valueFromOptional16 = optional16.orElseThrow(()->new RuntimeException("value not found"));
		System.out.println("valueFromOptional16 : "+valueFromOptional16);
		
		
		//7.ifPresent(): if value is present then it performs given action, else does nothing.
		Optional<String> optional17 = Optional.of("Java");
		optional17.ifPresent((value)-> System.out.println(value));
		
		Optional<String> optional18 = Optional.empty();
		optional18.ifPresent((value)-> System.out.println(value));
		
		
	}

}
