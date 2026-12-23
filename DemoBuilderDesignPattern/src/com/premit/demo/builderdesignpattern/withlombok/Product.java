package com.premit.demo.builderdesignpattern.withlombok;

import lombok.Builder;
import lombok.ToString;

@Builder
@ToString
public class Product {
	private int id;
	private String name;
	private double price;
	private int quantity;
}
	