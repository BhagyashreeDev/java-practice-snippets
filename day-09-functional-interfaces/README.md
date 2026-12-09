# Day 09: Functional Interfaces & Lambdas

## Goal
Understand what a Functional Interface is, how lambda expressions replace bulky anonymous classes, and master the 4 built-in interfaces in `java.util.function`.

---

## What We Coded Today
Inside `FunctionalInterfacesDemo.java`:
1. **`DiscountRule`:** A custom `@FunctionalInterface` with one abstract method implemented using a lambda.
2. **`Predicate<T>`:** Checks a condition (`age >= 18`) and returns `boolean`.
3. **`Function<T, R>`:** Transforms input (`String` name) into output (`Integer` length).
4. **`Consumer<T>`:** Performs an action (printing a log) and returns nothing (`void`).
5. **`Supplier<T>`:** Generates a value (random OTP) without taking any input.

---

## Core Concepts & Interview Q&A

### 1. What is a Functional Interface?
* An interface with **exactly one abstract method** (SAM: Single Abstract Method).
* It can still contain `default` and `static` methods.
* Marked with `@FunctionalInterface` so the compiler blocks anyone from accidentally adding a second abstract method.

### 2. The 4 Core Built-In Functional Interfaces
| Interface | Method | Input | Output | Common Use |
|---|---|---|---|---|
| `Predicate<T>` | `test(T)` | `T` | `boolean` | Filtering / validation |
| `Function<T, R>` | `apply(T)` | `T` | `R` | Transforming / mapping |
| `Consumer<T>` | `accept(T)` | `T` | `void` | Logging / saving / printing |
| `Supplier<T>` | `get()` | None | `T` | Lazy creation / factories |

---

## Console Output

```text
Discounted Price: 900.0
Is 20 an adult? true
Is 15 an adult? false
Length of 'Java': 4
[LOG] User logged in successfully
Generated OTP: 4821
```
*(OTP number will vary on each run.)*