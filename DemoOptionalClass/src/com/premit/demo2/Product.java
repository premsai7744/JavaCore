package com.premit.demo2;

import java.util.Optional;

public class Product {
	
	public static Optional<String> getProductName(int productId){
		if(productId == 101) {
			return Optional.of("IPhone");
		} else {
			return Optional.empty();
		}
	}
	
}
