# Day 01: Thread Creation & Lifecycle Basics

## Goal
Understand how to create a background thread in Java using `Runnable`, how the JVM creates threads internally, and how to coordinate threads using `join()`.

---

## What We Coded Today
Inside `ThreadCreationDemo.java`:
1. **`TaskRunner`**: Implements `Runnable` to define the work (prints thread name and simulates a 2-second background task).
2. **`ThreadCreationDemo`**: The main class that creates the thread, names it `"Worker-Thread-1"`, starts it, and waits for it to complete.

---

## Core Technical Concepts & Interview Q&A

### 1. `implements Runnable` vs `extends Thread`
* **Technical Term:** Functional Interface Implementation & Separation of Concerns.
* **Why are we using it here?**  
  It separates the **task** (what work to do) from the **worker** (the thread executing it).
* **What happens if we DON'T use it?**  
  Java only allows **single class inheritance**. If your class uses `extends Thread`, it can never inherit from any other class (like a base service or utility class).

---

### 2. `workerThread.start()` vs `workerThread.run()`
* **Technical Term:** Native Thread Dispatching.
* **What does `start()` actually do internally?**  
  When you invoke `start()`, Java calls a native C++ method inside the JVM called `start0()`. This native method asks the host Operating System (Windows/Linux) kernel to:
  1. Allocate a real OS-level thread.
  2. Allocate a private **Call Stack** memory frame.
  3. Register the new thread with the **OS Thread Scheduler**.
  4. Move the lifecycle state from `NEW` to `RUNNABLE`.
  5. Execute the `run()` method inside this brand-new thread context.
* **What happens if we call `run()` instead of `start()`?**  
  **No new thread is created.** The code simply runs on the current `main` thread synchronously, freezing it and completely defeating multithreading.

---

### 3. `workerThread.join()`
* **Technical Term:** Thread Synchronization Barrier / Coordinated Joining.
* **Why are we using it here?**  
  It pauses the calling thread (`main`) and puts it into the `WAITING` state until `workerThread` finishes its entire `run()` method.
* **Real-World Impact (What happens if we DON'T use it?):**  
  If the background thread was downloading an image or fetching user profile data from a database, and the `main` thread tried to use that data immediately, it would read **incomplete or `null` data** (a classic concurrency race condition bug).

---

### 4. Thread States Observed
* **`NEW`**: Created in heap memory with `new Thread(...)`. No OS thread or call stack exists yet.
* **`RUNNABLE`**: `.start()` was invoked. The thread is ready or actively executing on a CPU core.
* **`TIMED_WAITING`**: Paused for a fixed time during `Thread.sleep(2000)`.
* **`WAITING`**: The `main` thread paused inside `join()` waiting for the worker to finish.
* **`TERMINATED`**: Finished execution.  
  *Interview note:* A terminated thread **cannot be restarted**. Calling `start()` again throws `IllegalThreadStateException`.

---

## Console Output

```text
Main thread started: main
Worker thread state after creation: NEW
Worker thread state after start(): RUNNABLE
Main thread execution continues concurrently...
Worker-Thread-1: Task execution started.
Worker-Thread-1: Task execution finished.
Worker thread state after completion: TERMINATED
Main thread finished.
```
