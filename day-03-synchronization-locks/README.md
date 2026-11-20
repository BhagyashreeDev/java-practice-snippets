# Day 03: Synchronization & Intrinsic Locks (Mutex)

## Goal
Solve the race condition from Day 02 by applying the `synchronized` keyword, understanding how the JVM's Intrinsic Monitor Lock guarantees Mutual Exclusion (Mutex), and learning the difference between `BLOCKED` and `WAITING` thread states.

---

## What We Coded Today
Inside `SynchronizedCounterDemo.java`:
1. **`SynchronizedCounter`**: Contains the shared `count` variable with a `synchronized` increment method and a `synchronized` getter.
2. **`SynchronizedCounterDemo`**: Runs the exact same 20,000-increment stress test from Day 02 across two concurrent threads, verifying that all lost updates are eliminated.

---

## Core Technical Concepts & Interview Q&A

### 1. What is Mutual Exclusion (Mutex)?
* **Technical Term:** Mutual Exclusion via Intrinsic Monitor Lock.
* **Why are we using it here?**  
  To prevent multiple threads from executing the critical section (`count++`) at the same time. Only one thread can hold the lock at any given moment.
* **What happens internally in the JVM?**  
  Every Java object has an internal header called the **Mark Word** that houses a **Monitor Lock**.
  - When a thread enters a `synchronized` method, the JVM executes a bytecode instruction called **`monitorenter`**, acquiring the lock.
  - When the thread exits (even if an exception is thrown), the JVM executes **`monitorexit`**, releasing the lock.
  - If another thread arrives while the lock is held, it is placed into the **`BLOCKED`** state until the lock is released.

---

### 2. Why Synchronize `getCount()` as well?
* **Technical Term:** Memory Visibility Guarantee & The Happens-Before Relationship.
* **Why can't we leave the getter unsynchronized?**  
  Modern CPUs have private L1/L2 caches per core. If a reading thread does not acquire the monitor, it might read a stale, cached value from its CPU register instead of the updated value flushed to main memory. Synchronizing the getter enforces cache coherence.

---

### 3. Difference Between `WAITING` and `BLOCKED` States
* **`WAITING`**: The `main` thread waiting inside `join()` for worker threads to finish.
* **`BLOCKED`**: `Sync-Worker-2` attempting to enter `increment()` while `Sync-Worker-1` currently holds the intrinsic lock. The OS and JVM pause `Sync-Worker-2` until the monitor is freed.

---

### 4. Trade-off of `synchronized`
* **Technical Term:** Lock Contention & Context Switching Overhead.
* **Why not make everything synchronized?**  
  When threads block waiting for a lock, the operating system must perform **Context Switches** (saving CPU registers and scheduling another thread). Under heavy concurrent traffic, excessive synchronization causes thread starvation and degrades throughput.

---

## Console Output (Deterministic Execution)

```text
Expected Count: 20000
Actual Count:   20000
Lost Updates:   0
```
*(Notice: Unlike Day 02, running this multiple times always produces exactly 20,000 with 0 lost updates).*

---

## Quick Interview Revision

* **Q: How does `synchronized` achieve thread safety?**  
  **A:** It enforces Mutual Exclusion using the object's intrinsic monitor lock. Only the thread holding the lock can execute the critical section; all other threads are placed in the `BLOCKED` state.

* **Q: What bytecode instructions are generated for synchronization?**  
  **A:** `monitorenter` upon entering the synchronized block/method, and `monitorexit` upon leaving it (including exceptional exits).

* **Q: What is the difference between `WAITING` and `BLOCKED`?**  
  **A:** A thread is `WAITING` when explicitly told to wait for a notification or another thread (like `join()` or `wait()`). A thread is `BLOCKED` when it is actively trying to acquire a synchronized monitor lock that is currently held by another thread.
