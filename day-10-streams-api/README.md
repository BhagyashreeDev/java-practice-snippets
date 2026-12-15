# Day 10: Java Streams API (`filter`, `map`, `collect`)

## Goal
Process collections declaratively using the Java Streams API, connecting `Predicate` (`filter`) and `Function` (`map`) from Day 09.

---

## Core Concepts & Interview Q&A

* **Intermediate vs. Terminal Operations:**  
  Intermediate operations (`filter`, `map`, `sorted`) are **lazy** and return a new `Stream`. Terminal operations (`collect`, `forEach`, `count`) trigger execution and close the stream.
* **Immutability:**  
  Streams never modify the underlying source collection (`products` stays intact).
* **Single-Use:**  
  A `Stream` cannot be reused after a terminal operation; doing so throws `IllegalStateException`.

---

## Console Output

```text
Available Premium Products: [KEYBOARD, LAPTOP]
Original list size: 4
```