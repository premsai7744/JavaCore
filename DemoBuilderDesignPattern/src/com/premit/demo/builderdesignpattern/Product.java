package com.premit.demo.builderdesignpattern;

public class Product {
	private int id;
	private String name;
	private double price;
	private int quantity;
	
	private Product(Builder builder) {
		this.id = builder.id;
		this.name = builder.name;
		this.price = builder.price;
		this.quantity  = builder.quantity;
	}
	
	public static class Builder{
		private int id;
		private String name;
		private double price;
		private int quantity;
		
		public Builder id(int id) {
			this.id = id;
			return this;
		}
		
		public Builder name(String name) {
			this.name = name;
			return this;
		}
		
		public Builder price(double price) {
			this.price = price;
			return this;
		}
		
		public Builder quantity(int quantity) {
			this.quantity = quantity;
			return this;
		}
		
		public Product build() {
			Product product = new Product(this);
			return product;
		}
		
	}

	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", price=" + price + ", quantity=" + quantity + "]";
	}
	
	
	
}
	