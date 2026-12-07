# Day 07: Lock-Free Thread Safety with `AtomicInteger` & CAS

## Goal
Make a shared counter 100% thread-safe **without** using `synchronized` locks, by using `AtomicInteger` and hardware-level **CAS (Compare-And-Swap)**.

---

## What We Coded Today
Inside `AtomicCounterDemo.java`:
1. **`RequestCounter`**: Uses `private final AtomicInteger totalRequests = new AtomicInteger(0)` and `incrementAndGet()` to count API requests safely without blocking threads.
2. **`AtomicCounterDemo`**: Launches 4 concurrent threads sharing one stateless `Runnable`, each calling `recordRequest()` 25,000 times (100,000 total).

---

## Core Concepts in Simple Words (For Interviews)

### 1. Why `AtomicInteger` when we already have `volatile`?
* **`volatile` guarantees ONLY Visibility, NOT Atomicity.**
* `volatile int count; count++;` **still loses updates** because `count++` is 3 separate steps (Read $\rightarrow$ Add 1 $\rightarrow$ Write). Two threads can both read `10` from Main RAM at the same time and overwrite each other with `11`.
* `AtomicInteger` combines `volatile` visibility **with** atomic CPU instructions (CAS) so no update is ever lost.

---

### 2. How Does CAS (Compare-And-Swap) Work?
1. Thread 1 reads `10` and computes `11`.
2. Thread 1 asks the CPU in **one unbreakable hardware step**: *"Is the value in RAM STILL `10`? If yes, swap it to `11`."*
3. If Thread 2 already changed RAM to `11` a nanosecond earlier, the check fails! Thread 1 does **not** overwrite—it loops back, reads `11`, computes `12`, and swaps again.

---

### 3. Pessimistic vs. Optimistic Concurrency (Top Interview Question)
* **`synchronized` (Pessimistic):** Assumes threads will collide, so it locks the door and puts other threads into the `BLOCKED` state.
* **`AtomicInteger` / CAS (Optimistic):** Assumes collisions are rare, skips locking, and simply retries if another thread changed the value first.

---

### 4. Common `AtomicInteger` Trap
* Calling `counter.set(counter.get() + 1)` is **NOT thread-safe**! Splitting `get()` and `set()` into two separate calls re-introduces the race condition. Always use compound atomic methods like `incrementAndGet()`, `addAndGet()`, or `compareAndSet()`.

---

### 5. When to Use `AtomicInteger` vs `synchronized`
* **Use `Atomic*`:** When protecting a **single independent variable** (counters, hit trackers, status flags, unique ID generators).
* **Use `synchronized` / `ReentrantLock`:** When protecting **multiple variables together** in one operation (e.g., deducting from Account A and adding to Account B).

---

## Console Output

```text
Expected Total Requests: 100000
Actual Total Requests:   100000
```

---

## Quick Interview Revision

* **Q: Why is `volatile` not enough for `count++`?**  
  **A:** `volatile` only guarantees memory visibility, not atomicity. `count++` is a 3-step read-modify-write operation, so threads can still overwrite each other.

* **Q: How does `AtomicInteger` achieve thread safety without `synchronized`?**  
  **A:** It stores the value in a `volatile` field and uses hardware-level Compare-And-Swap (CAS) instructions in a fast retry loop, avoiding thread blocking and context-switching overhead.
