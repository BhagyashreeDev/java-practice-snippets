# Day 08: Thread Pools, `ExecutorService`, `Callable` & `Future`

## Goal
Learn how production Java applications manage and reuse threads safely with `ExecutorService` instead of spawning `new Thread()` manually, and how to return values from background tasks using `Callable` and `Future`.

---

## What We Coded Today
Inside `ThreadPoolDemo.java`:
1. **Fixed Thread Pool (`Executors.newFixedThreadPool(3)`):** Created 3 reusable worker threads and submitted 6 `Runnable` tasks. Tasks 1–3 run immediately while 4–6 wait in an internal queue and reuse the same 3 threads.
2. **`Callable<String>` & `Future<String>`:** Submitted a task that returns `"Total Price: $199.99"` and retrieved the result in `main` using `futureResult.get()`.
3. **`executor.shutdown()`:** Cleanly shut down the pool once all submitted tasks completed.

---

## Core Concepts in Simple Words (For Interviews)

### 1. Why Use a Thread Pool Instead of `new Thread()`?
* Creating an OS thread is expensive (~1 MB of Stack memory + OS kernel work).
* If thousands of requests hit a server simultaneously and each spawns `new Thread()`, the server crashes with `OutOfMemoryError`.
* A Thread Pool keeps a **bounded number of reusable threads** paired with a **Blocking Queue**, preventing crashes and eliminating thread-creation overhead.

---

### 2. Why `int taskId = i;` Inside the `for` Loop?
* Lambdas require any captured outer variable to be **effectively final** (never reassigned).
* Since `i` changes (`i++`), Java forbids capturing `i` directly (otherwise tasks running later could all read the final loop value).
* `int taskId = i;` creates a fresh, unchanging snapshot per iteration so each task captures its own number safely.

---

### 3. `Runnable` vs `Callable<V>` (Top Interview Question)
* **`Runnable` (`void run()`):** Returns nothing and cannot throw checked exceptions.
* **`Callable<V>` (`V call() throws Exception`):** Returns a result of type `V` and can throw checked exceptions.

---

### 4. What is `Future<V>`?
* `Future` is a placeholder / receipt returned immediately by `executor.submit(callable)`.
* Calling **`future.get()`** blocks the caller thread until the background task finishes and returns the value (or wraps any task exception inside `ExecutionException`).

---

### 5. Why Must You Call `executor.shutdown()`?
* Thread pool workers are non-daemon threads that stay alive forever waiting for new tasks in the queue.
* Without `executor.shutdown()`, the JVM **never exits** even after `main()` finishes.
* **`shutdown()` vs `shutdownNow()`:** `shutdown()` finishes already-submitted tasks before stopping; `shutdownNow()` attempts to interrupt active tasks immediately and returns unstarted queued tasks.

---

## Console Output

```text
pool-1-thread-1 started Task-1
pool-1-thread-2 started Task-2
pool-1-thread-3 started Task-3
pool-1-thread-2 finished Task-2
pool-1-thread-1 finished Task-1
pool-1-thread-3 finished Task-3
pool-1-thread-2 started Task-4
pool-1-thread-1 started Task-5
pool-1-thread-3 started Task-6
pool-1-thread-2 finished Task-4
pool-1-thread-1 finished Task-5
pool-1-thread-3 finished Task-6
pool-1-thread-2 calculating final price...
Main received result -> Total Price: $199.99
```

---

## Quick Interview Revision

* **Q: What happens if you forget to call `executor.shutdown()`?**  
  **A:** The worker threads stay alive waiting for more tasks in the queue, so the JVM never terminates.

* **Q: What is the difference between `Runnable` and `Callable`?**  
  **A:** `Runnable.run()` returns `void` and cannot throw checked exceptions, whereas `Callable.call()` returns a generic value `V` and can throw checked exceptions.

* **Q: What does `future.get()` do?**  
  **A:** It blocks the calling thread until the asynchronous computation completes, then returns the result or throws `ExecutionException` if the task failed.
