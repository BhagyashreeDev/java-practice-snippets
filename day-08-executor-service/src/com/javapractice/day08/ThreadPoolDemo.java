package com.javapractice.day08;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Demonstrates reusing a fixed pool of threads using ExecutorService
 * instead of manually spawning new Thread objects for every task.
 */
public class ThreadPoolDemo {
	public static void main(String[] args) {
		// Create a pool of ONLY 3 reusable worker threads + an internal task queue
		ExecutorService executor = Executors.newFixedThreadPool(3);
		
		// Submit 6 Runnable tasks (3 start immediately, 3 wait in queue for a free thread)
		for (int i = 1; i <= 6; i++) {
			// Effectively final snapshot so each lambda captures its own task number
			int taskId = i;
			
			executor.submit(() -> {
				String threadName = Thread.currentThread().getName();
				System.out.println(threadName + " started Task-" + taskId);
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
				System.out.println(threadName + " finished Task-" + taskId);
			});
		}
		
		// Callable<String> returns a result and can throw checked exceptions (unlike Runnable)
		Callable<String> priceCheckTask = () -> {
			System.out.println(Thread.currentThread().getName() + " calculating final price...");
			Thread.sleep(1000);
			return "Total Price: $199.99";
		};
		
		// Submit Callable and get a Future receipt immediately
		Future<String> futureResult = executor.submit(priceCheckTask);
		try {
			// .get() blocks the main thread until the background thread returns the result
			String result = futureResult.get();
			System.out.println("Main received result -> " + result);
		} catch (InterruptedException | ExecutionException e) {
			Thread.currentThread().interrupt();
			System.err.println("Task failed: " + e.getMessage());
		}
		
		// Stop accepting new tasks and shut down once queued tasks finish
		executor.shutdown();
	}
}
