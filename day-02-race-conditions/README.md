# Day 02: Thread Safety & Race Conditions

## Goal
Understand what happens when multiple threads access and modify a shared variable at the same time without synchronization, and witness the "Lost Update" race condition in action.

---

## What We Coded Today
Inside `RaceConditionDemo.java`:
1. **`Counter`**: Holds a shared mutable variable `count` and an `increment()` method executing `count++`.
2. **`RaceConditionDemo`**: Instantiates a single `Counter` and runs two concurrent threads (`Worker-1` and `Worker-2`), each attempting to increment the counter 10,000 times.

---

## Core Technical Concepts & Interview Q&A

### 1. Shared Mutable State
* **Technical Term:** Shared Mutable Resource on the JVM Heap.
* **Why are we using it here?**  
  To demonstrate that when multiple threads share the same object in heap memory, unsynchronized writes cause data corruption.
* **What happens if state is immutable or not shared?**  
  If state is immutable (cannot be changed) or unshared (local variables on each thread's private stack), race conditions are mathematically impossible. Concurrency bugs **only** exist when state is both **Shared** AND **Mutable**.

---

### 2. Why is `count++` NOT Thread-Safe?
* **Technical Term:** Non-Atomic Compound Operation (Read-Modify-Write).
* **What does `count++` do at the CPU/Bytecode level?**  
  It is not a single operation. The JVM executes it in 3 distinct steps:
  1. **Read (`GETFIELD`):** Fetch the current value of `count` from memory into the CPU register.
  2. **Modify (`IADD`):** Add 1 to the register value.
  3. **Write (`PUTFIELD`):** Write the updated value back from register into main memory.
* **What happens when two threads interleave? (The Lost Update Problem)**  
  - Thread 1 reads `count = 100`.
  - Thread 2 reads `count = 100` before Thread 1 can finish writing.
  - Both threads compute `100 + 1 = 101`.
  - Thread 1 writes `101`.
  - Thread 2 writes `101`, overwriting Thread 1's work.
  - Result: Two increments occurred, but the counter only increased by 1. One update was permanently lost.

---

### 3. Non-Deterministic Behavior
* **Technical Term:** Non-Deterministic Execution Outcome.
* **Why is the output different every time you run it?**  
  Thread execution order is decided dynamically by the host Operating System Thread Scheduler based on CPU load, cache lines, and core availability.

---

### 4. Real-World Impact (Why this matters)
In a bank or e-commerce application:
* If two users withdraw money or buy the last item in inventory simultaneously, unsynchronized `balance--` or `stock--` operations will cause double-spending or overselling inventory (phantom stock).

---

## Console Output (Two Consecutive Runs)

Run 1:
```text
Expected Count: 20000
Actual Count:   16063
Lost Updates:   3937
```

Run 2:
```text
Expected Count: 20000
Actual Count:   11571
Lost Updates:   8429
```

---

## Quick Interview Revision

* **Q: What is a Race Condition?**  
  **A:** A race condition occurs when two or more threads access shared mutable data concurrently, and the final outcome depends on the non-deterministic timing of thread execution.

* **Q: Is `count++` an atomic operation in Java?**  
  **A:** No. `count++` is a compound operation consisting of three distinct steps: read, modify, and write. It is not atomic and is not thread-safe.

* **Q: What is the Lost Update problem?**  
  **A:** It occurs when two threads read the same initial value concurrently, perform an update, and write back, causing one thread's write to overwrite and destroy the other thread's update.
