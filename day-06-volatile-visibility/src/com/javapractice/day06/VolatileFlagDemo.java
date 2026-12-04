package com.javapractice.day06;

/**
 * Background worker task demonstrating Memory Visibility using 'volatile'.
 * The worker thread reads 'running', while the main thread writes 'running = false'.
 */
class ServerWorker implements Runnable {
	// 'volatile' forces reads/writes directly to Main Memory (RAM), bypassing stale CPU caches
	private volatile boolean running = true;
	
	@Override
	public void run() {
		System.out.println("Worker started. Waiting for stop signal...");
		// Local variable stored on the worker thread's private Call Stack
		long count = 0;
		
		// Tight loop with no synchronized calls (no println inside loop)
		while (running) {
			count++;
		}
		
		System.out.println("Worker stopped gracefully! Loop cycles: " + count);
	}
	
	public void stop() {
		this.running = false;
	}
}

public class VolatileFlagDemo {
	public static void main(String[] args) {
		// One shared ServerWorker object on the Heap; Thread metadata also on Heap
		ServerWorker worker = new ServerWorker();
		Thread workerThread = new Thread(worker, "Server-Worker");
		workerThread.start();
		
		try {
			// Let the worker execute for 1 second before triggering shutdown
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		
		System.out.println("Main thread sending stop signal...");
		// Writes running = false directly to Main Memory (RAM) because of 'volatile'
		worker.stop();
		
		try {
			// Wait for workerThread to observe the flag and terminate cleanly
			workerThread.join();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		
		System.out.println("Main thread exited cleanly.");
	}
}
