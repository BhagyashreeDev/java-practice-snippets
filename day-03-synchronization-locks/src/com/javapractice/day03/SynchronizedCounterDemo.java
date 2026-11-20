package com.javapractice.day03;

/**
 * Thread-safe counter demonstrating Mutual Exclusion (Mutex).
 * Synchronized methods acquire the intrinsic monitor lock of 'this' instance.
 */
class SynchronizedCounter {
	// Shared state variable residing in JVM Heap
	private int count = 0;
	
	// Atomically execute: only one thread holds the monitor lock at any given time
	public synchronized void increment() {
		count++;
	}
	
	// Ensures memory visibility and establishes a happens-before relationship
	public synchronized int getCount() {
		return count;
	}
}

public class SynchronizedCounterDemo {
	public static void main(String[] args) {
		// Single shared thread-safe instance allocated on the Heap
		SynchronizedCounter counter = new SynchronizedCounter();
		
		// Concurrent task: each thread attempts 10,000 synchronized increments
		Runnable task = () -> {
			for (int i = 0; i < 10000; i++) {
				counter.increment();
			}
		};
		
		// Instantiate two concurrent worker threads sharing the monitor object
		Thread thread1 = new Thread(task, "Sync-Worker-1");
		Thread thread2 = new Thread(task, "Sync-Worker-2");
		
		// Step 1: Dispatch both threads to the OS scheduler
		thread1.start();
		thread2.start();
		
		// Step 2: Synchronization barrier: wait for both threads to finish
		try {
			thread1.join();
			thread2.join();
		} catch (InterruptedException e) {
			System.err.println("Main thread was interrupted.");
		}
		
		// Step 3: Inspect results: Mutual Exclusion guarantees zero lost updates
		System.out.println("Expected Count: 20000");
		System.out.println("Actual Count:   " + counter.getCount());
		System.out.println("Lost Updates:   " + (20000 - counter.getCount()));
	}
}
