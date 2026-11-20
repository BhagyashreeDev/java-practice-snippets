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
- **Day 04:** *(Coming up)* Synchronized Blocks vs Methods & Fine-Grained Object Level Locking.

---

## How to Run
Import the project into Eclipse (or any IDE) and run the `.java` files directly as a Java Application.
