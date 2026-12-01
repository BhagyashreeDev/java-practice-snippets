# Day 04: Synchronized Blocks & Fine-Grained Locking (Lock Splitting)

## Goal
Improve concurrency throughput by replacing coarse-grained `synchronized` methods (locking `this`) with scoped `synchronized` blocks and dedicated lock objects (`Lock Splitting`).

---

## What We Coded Today
Inside `SynchronizedBlockDemo.java`:
1. **`MetricsTracker`**: Tracks two independent counters (`userVisits` and `orderPlacements`), each guarded by its own private `Object` lock (`visitLock` and `orderLock`).
2. **`SynchronizedBlockDemo`**: Runs two threads concurrently (`Visit-Recorder` and `Order-Recorder`), each performing 50,000 updates in parallel without blocking each other.

---

## Core Technical Concepts & Interview Q&A

### 1. Synchronized Block vs. Synchronized Method
* **Technical Term:** Critical Section Scope Reduction.
* **Why are we using a synchronized block here?**  
  A `synchronized` method locks the entire method body on `this`. A `synchronized` block locks **only the specific lines** that read or modify shared mutable state, allowing non-critical code (validation, logging, formatting) to run concurrently.
* **What happens if we use `synchronized` methods for unrelated fields?**  
  Both methods lock on `this` (the same monitor). A thread updating `userVisits` needlessly puts a thread updating `orderPlacements` into the `BLOCKED` state, reducing parallelism.

---

### 2. Lock Splitting with Dedicated Lock Objects
* **Technical Term:** Fine-Grained Lock Decoupling (Lock Splitting).
* **Why do we create two separate locks (`visitLock` and `orderLock`)?**  
  `userVisits` and `orderPlacements` are independent state variables. Using separate lock objects lets two CPU cores update both counters at the exact same time with zero lock contention.

---

### 3. Why `private final Object lock = new Object();`?
* **Why `private`?**  
  Encapsulates the lock inside the class. If it were `public`, external code could synchronize on it and cause unexpected contention or deadlocks.
* **Why `final`?**  
  Guarantees the lock reference never changes at runtime. If a non-final lock were reassigned (`visitLock = new Object()`), different threads would lock on different heap objects, breaking thread safety completely.
* **Why `new Object()` instead of a `String` literal?**  
  `java.lang.Object` is lightweight (minimal heap header memory) and guarantees a unique heap identity. Using a `String` literal like `"LOCK"` is dangerous because the **String Constant Pool** can cause unrelated classes to accidentally share the exact same monitor lock.

---

## Console Output

```text
User Visits Recorded:     50000 (Expected: 50000)
Order Placements Recorded: 50000 (Expected: 50000)
Total Execution Time:      7 ms
```

---

## Quick Interview Revision

* **Q: What is Lock Splitting?**  
  **A:** Lock splitting is breaking a single coarse-grained lock (like `this`) into multiple fine-grained locks for independent state variables, reducing lock contention and improving multi-core throughput.

* **Q: Why should lock objects always be `private final`?**  
  **A:** `private` prevents external code from acquiring the lock and causing contention or deadlocks; `final` ensures the lock reference cannot be reassigned while threads are running.

* **Q: Why should you never use a `String` literal as a synchronization lock?**  
  **A:** Due to String interning in the String Constant Pool, different parts of the application using the same literal would unknowingly share the same monitor lock, causing unintended blocking or deadlocks.
