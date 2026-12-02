# Day 05: Inter-Thread Communication (`wait()`, `notifyAll()`) & Producer-Consumer

## Goal
Learn how threads talk to each other and take turns safely using `wait()` and `notifyAll()`, without wasting CPU or overwriting unread data.

---

## What We Coded Today
Inside `ProducerConsumerDemo.java`:
1. **`MessageBuffer`**: A shared box that holds one message at a time.
   - `produce()` waits if the box is already full, writes a new message, and wakes up the Consumer.
   - `consume()` waits if the box is empty, reads the message, and wakes up the Producer.
2. **`ProducerConsumerDemo`**: Starts a fast Producer (500 ms) and a slower Consumer (800 ms) and proves they take turns strictly without losing any message.

---

## Core Concepts in Simple Words (For Interviews)

### 1. Why are `wait()` and `notifyAll()` inside `Object`, not `Thread`?
* **Technical Term:** Object Monitor Ownership.
* **Simple Explanation:** Locks belong to shared objects (like `MessageBuffer`), not to threads. Since a thread waits on a shared object's lock, `wait()` and `notifyAll()` must exist on `java.lang.Object`.

### 2. Why MUST `wait()` be inside a `synchronized` block or method?
* **Technical Term:** Guarded Suspension & Preventing Lost Wake-ups.
* **What happens if you don't use `synchronized`?**  
  Java immediately throws **`IllegalMonitorStateException`**.
* **Why does Java require it?**  
  Holding the lock guarantees no other thread can change `hasMessage` or send a `notifyAll()` signal in the tiny gap right before the thread goes to sleep (which would cause the thread to miss the signal and wait forever).

### 3. `wait()` vs `Thread.sleep()` (Top Interview Question)
* **`wait()`:** Belongs to `Object`. It **releases the lock** so the other thread can enter and do its work, then waits for `notify()` / `notifyAll()`.
* **`Thread.sleep()`:** Belongs to `Thread`. It **keeps holding the lock** while sleeping. If we used `sleep()` here instead of `wait()`, the Consumer could never enter `consume()`, causing a deadlock.

### 4. Why `while (hasMessage)` instead of `if (hasMessage)`?
* **Technical Term:** Protecting Against Spurious Wakeups.
* **Simple Explanation:** Sometimes an OS wakes up a waiting thread early by accident (**spurious wakeup**), or another thread grabs the data first. Using `while` forces the thread to re-check `hasMessage` before moving forward, instead of blindly assuming the buffer is ready.

### 5. Why `notifyAll()` instead of `notify()`?
* `notify()` wakes up only one random waiting thread. If multiple Producers and Consumers are waiting, it might wake up the wrong kind of thread and stall the program. `notifyAll()` wakes up everyone safely so whichever thread passes its `while` check can continue.

### 6. Stack vs Heap & Effectively Final in This Program
* `buffer` is one shared object on the **Heap**; since `main()` never reassigns it, it is **effectively final** and safe for both lambdas to use.
* The loop variable `i` lives on each thread's own private **Stack**, so the two `i` variables never clash.

---

## Console Output

```text
Producer produced: Message-1
Consumer consumed: Message-1
Producer produced: Message-2
Consumer consumed: Message-2
Producer produced: Message-3
Consumer consumed: Message-3
Producer produced: Message-4
Consumer consumed: Message-4
Producer produced: Message-5
Consumer consumed: Message-5
All messages produced and consumed successfully.
```

---

## Quick Interview Revision

* **Q: What happens if you call `wait()` outside a `synchronized` block?**  
  **A:** The JVM throws `IllegalMonitorStateException` because the current thread does not own the object's monitor lock.

* **Q: What is the key difference between `wait()` and `sleep()`?**  
  **A:** `wait()` releases the monitor lock so other threads can acquire it; `sleep()` pauses the thread while keeping the monitor lock held.

* **Q: Why should `wait()` always be called inside a `while` loop instead of an `if` block?**  
  **A:** To guard against spurious wakeups and ensure the condition is re-verified after the thread re-acquires the lock.
