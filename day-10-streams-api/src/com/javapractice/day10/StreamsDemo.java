package com.javapractice.day10;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Simple domain class representing a product in an e-commerce app
class Product {
	private final String name;
	private final double price;
	private final boolean inStock;

	public Product(String name, double price, boolean inStock) {
		this.name = name;
		this.price = price;
		this.inStock = inStock;
	}

	public String getName() {
		return name;
	}

	public double getPrice() {
		return price;
	}

	public boolean isInStock() {
		return inStock;
	}
}

public class StreamsDemo {
	public static void main(String[] args) {

		List<Product> products = Arrays.asList(
			new Product("Laptop", 75000, true),
			new Product("Mouse", 800, true),
			new Product("Monitor", 15000, false),
			new Product("Keyboard", 2500, true)
		);

		// Goal: Get uppercase names of IN-STOCK products costing more than 1000
		List<String> availableNames = products.stream()
			// 1. filter() takes a Predicate<Product> -> keeps only matching items
			.filter(p -> p.isInStock() && p.getPrice() > 1000)
			// 2. map() takes a Function<Product, String> -> transforms Product into String
			.map(p -> p.getName().toUpperCase())
			// 3. sorted() -> sorts alphabetically (natural order)
			.sorted()
			// 4. collect() -> Terminal operation: triggers execution and builds the List
			.collect(Collectors.toList());

		System.out.println("Available Premium Products: " + availableNames);

		// Note: The original 'products' list is UNCHANGED (Streams never mutate the source!)
		System.out.println("Original list size: " + products.size());
	}
}