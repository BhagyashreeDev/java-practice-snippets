package com.javapractice.day09;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

// Custom Functional Interface: has exactly ONE abstract method
@FunctionalInterface
interface DiscountRule {
	double applyDiscount(double price);
}

public class FunctionalInterfacesDemo {
	public static void main(String[] args) {

		// 1. Custom Functional Interface using a Lambda
		// Replaces writing an entire class just to implement one method
		DiscountRule festiveDiscount = (price) -> price * 0.90; // 10% off
		System.out.println("Discounted Price: " + festiveDiscount.applyDiscount(1000.0));

		// 2. Predicate<T>: Takes T, returns boolean (Testing / Filtering)
		Predicate<Integer> isAdult = (age) -> age >= 18;
		System.out.println("Is 20 an adult? " + isAdult.test(20));
		System.out.println("Is 15 an adult? " + isAdult.test(15));

		// 3. Function<T, R>: Takes T, returns R (Transforming data)
		Function<String, Integer> nameLength = (name) -> name.length();
		System.out.println("Length of 'Java': " + nameLength.apply("Java"));

		// 4. Consumer<T>: Takes T, returns nothing (Action / Side-effect)
		Consumer<String> logger = (msg) -> System.out.println("[LOG] " + msg);
		logger.accept("User logged in successfully");

		// 5. Supplier<T>: Takes nothing, returns T (Factory / Lazy generation)
		Supplier<Double> randomOtp = () -> Math.random() * 10000;
		System.out.println("Generated OTP: " + randomOtp.get().intValue());
	}
}