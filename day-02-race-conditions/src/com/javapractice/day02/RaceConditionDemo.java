package com.javapractice.day02;

/**
 * Shared mutable resource.
 * Allocated on the JVM Heap memory, accessible by all executing threads.
 */
class Counter {
	// Shared state variable
	private int count = 0;
	
	public void increment() {
		// Non-atomic compound operation:
		// 1. Read (GETFIELD)
		// 2. Modify (IADD)
		// 3. Write (PUTFIELD)
		count++;
	}
	
	public int getCount() {
		return count;
	}
}

public class RaceConditionDemo {
	public static void main(String[] args) {
		// Single shared reference allocated on the JVM Heap
		Counter counter = new Counter();
		
		// Lambda defining the concurrent task: 10,000 increments per executing thread
		Runnable task = () -> {
			for (int i = 0; i < 10000; i++) {
				counter.increment();
			}
		};
		
		// Instantiate two separate threads sharing the exact same task and heap reference
		Thread thread1 = new Thread(task, "Worker-1");
		Thread thread2 = new Thread(task, "Worker-2");
		
		// Dispatch both threads concurrently to OS scheduler
		thread1.start();
		thread2.start();
		
		// Synchronization barrier: Block main thread until both workers terminate
		try {
			thread1.join();
			thread2.join();
		} catch (InterruptedException e) {
			System.err.println("Main thread interrupted.");
		}
		
		// Inspect final outcome: Demonstrates non-deterministic race condition
		System.out.println("Expected Count: 20000");
		System.out.println("Actual Count:   " + counter.getCount());
		System.out.println("Lost Updates:   " + (20000 - counter.getCount()));
	}
}
