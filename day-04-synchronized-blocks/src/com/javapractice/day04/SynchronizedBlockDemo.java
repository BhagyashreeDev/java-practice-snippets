package com.javapractice.day04;

/**
 * MetricsTracker demonstrates Fine-Grained Locking (Lock Splitting).
 * Instead of locking the entire object on 'this', we use dedicated lock objects
 * so independent operations (visits vs orders) can execute concurrently.
 */
class MetricsTracker {
	private int userVisits = 0;
	private int orderPlacements = 0;
	
	// Dedicated private final lock objects (minimal memory footprint on Heap)
	private final Object visitLock = new Object();
	private final Object orderLock = new Object();
	
	public void recordVisit() {
		// Only threads updating userVisits compete for visitLock
		synchronized (visitLock) {
			userVisits++;
		}
	}
	
	public void recordOrder() {
		// Only threads updating orderPlacements compete for orderLock
		synchronized (orderLock) {
			orderPlacements++;
		}
	}
	
	public int getUserVisits() {
		synchronized (visitLock) {
			return userVisits;
		}
	}
	
	public int getOrderPlacements() {
		synchronized (orderLock) {
			return orderPlacements;
		}
	}
}

public class SynchronizedBlockDemo {
	public static void main(String[] args) {
		// Single shared tracker on the Heap
		MetricsTracker tracker = new MetricsTracker();
		
		// Thread 1: Continuously records user visits (acquires visitLock)
		Thread visitThread = new Thread(() -> {
			for (int i = 0; i < 50000; i++) {
				tracker.recordVisit();
			}
		}, "Visit-Recorder");
		
		// Thread 2: Continuously records order placements (acquires orderLock)
		// Executes concurrently with Thread 1 without lock contention!
		Thread orderThread = new Thread(() -> {
			for (int i = 0; i < 50000; i++) {
				tracker.recordOrder();
			}
		}, "Order-Recorder");
		
		long startTime = System.currentTimeMillis();
		
		// Step 1: Dispatch both independent threads concurrently
		visitThread.start();
		orderThread.start();
		
		// Step 2: Synchronization barrier - wait for both worker threads to finish
		try {
			visitThread.join();
			orderThread.join();
		} catch (InterruptedException e) {
			System.err.println("Main thread interrupted.");
		}
		
		long endTime = System.currentTimeMillis();
		
		// Step 3: Verify deterministic totals without lock contention
		System.out.println("User Visits Recorded:     " + tracker.getUserVisits() + " (Expected: 50000)");
		System.out.println("Order Placements Recorded: " + tracker.getOrderPlacements() + " (Expected: 50000)");
		System.out.println("Total Execution Time:      " + (endTime - startTime) + " ms");
	}
}
