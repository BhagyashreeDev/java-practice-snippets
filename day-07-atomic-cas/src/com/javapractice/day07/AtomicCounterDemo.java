package com.javapractice.day07;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Lock-free thread-safe counter using AtomicInteger.
 * Uses volatile visibility + CPU-level CAS (Compare-And-Swap) instead of synchronized locks.
 */
class RequestCounter {
	// 'final' ensures all threads share this single AtomicInteger object on the Heap
	private final AtomicInteger totalRequests = new AtomicInteger(0);
	
	public void recordRequest() {
		// Atomically increments by 1 without putting other threads into BLOCKED state
		totalRequests.incrementAndGet();
	}
	
	public int getTotalRequests() {
		// Internally reads a volatile int field directly from Main Memory (RAM)
		return totalRequests.get();
	}
}

public class AtomicCounterDemo {
	public static void main(String[] args) {
		// Single shared RequestCounter on the Heap (effectively final for lambda capture)
		RequestCounter counter = new RequestCounter();
		
		// Stateless Runnable shared across all 4 threads (loop variable 'i' lives on each thread's Stack)
		Runnable apiTask = () -> {
			for (int i = 0; i < 25000; i++) {
				counter.recordRequest();
			}
		};
		
		// Object array holding 4 Thread references (starts as 4 null slots on the Heap)
		Thread[] workers = new Thread[4];
		
		// Loop 1: Instantiate and start all 4 threads concurrently
		for (int i = 0; i < workers.length; i++) {
			workers[i] = new Thread(apiTask, "API-Worker-" + (i + 1));
			workers[i].start();
		}
		
		// Loop 2: Wait for all 4 threads to finish (kept separate so threads run in parallel)
		for (Thread worker : workers) {
			try {
				worker.join();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		
		System.out.println("Expected Total Requests: 100000");
		System.out.println("Actual Total Requests:   " + counter.getTotalRequests());
	}
}
