# Java Practice Snippets

A daily hands-on Java practice log moving from core multithreading to Spring Boot.

Every day has its own folder with clean code written line-by-line and a crisp revision sheet explaining the technical concepts, real-world examples, and internal JVM workings for interview preparation.

---

## Daily Progress

- **[Day 01: Thread Creation & Lifecycle Basics](./day-01-thread-creation)**  
  `Runnable` vs `Thread`, internal workings of `start()`, `join()` synchronization barrier, and lifecycle states (`NEW`, `RUNNABLE`, `TERMINATED`).
- **[Day 02: Thread Safety & Race Conditions](./day-02-race-conditions)**  
  Shared mutable state, why `count++` fails at the bytecode level (Read-Modify-Write), the Lost Update problem, and non-deterministic execution.
- **[Day 03: Synchronization & Intrinsic Locks (Mutex)](./day-03-synchronization-locks)**  
  Solving race conditions with `synchronized`, intrinsic monitor locks (`monitorenter`/`monitorexit`), memory visibility, and `BLOCKED` vs `WAITING` states.
- **[Day 04: Synchronized Blocks & Fine-Grained Locking](./day-04-synchronized-blocks)**  
  Critical section scoping, lock splitting with `private final Object` monitors, avoiding String literal locks, and eliminating unnecessary contention.
- **[Day 05: Inter-Thread Communication (`wait`, `notifyAll`)](./day-05-thread-communication)**  
  Producer-Consumer coordination, `wait()` vs `sleep()`, why `wait()` belongs to `Object`, guarding against spurious wakeups with `while`, and `IllegalMonitorStateException`.
- **[Day 06: The `volatile` Keyword & Memory Visibility](./day-06-volatile-visibility)**  
  CPU caching vs main memory (RAM), graceful shutdown flags, why `volatile` fixes visibility but not `count++` atomicity, and `Thread` Heap object vs private Stack.
- **[Day 07: Lock-Free Concurrency with `AtomicInteger` & CAS](./day-07-atomic-cas)**  
  Why `volatile` fails on `count++`, hardware Compare-And-Swap (CAS), optimistic vs pessimistic locking, and avoiding `get()` + `set()` race traps.
- **[Day 08: Thread Pools, `ExecutorService`, `Callable` & `Future`](./day-08-executor-service)**  
  Thread reuse with `newFixedThreadPool`, why `new Thread()` doesn't scale, `Runnable` vs `Callable`, `Future.get()`, and `shutdown()` vs `shutdownNow()`.
- **[Day 09: Functional Interfaces & Lambdas](./day-09-functional-interfaces)**  
  `@FunctionalInterface`, lambda syntax, and the 4 core `java.util.function` interfaces (`Predicate`, `Function`, `Consumer`, `Supplier`).
- **[Day 10: Java Streams API](./day-10-streams-api)**  
  `filter`, `map`, `sorted`, `collect`, lazy intermediate vs terminal operations, and stream immutability.
- **Day 11:** *(Coming up)* `Optional` & Avoiding `NullPointerException`.

---

## How to Run
Import the project into Eclipse (or any IDE) and run the `.java` files directly as a Java Application.
