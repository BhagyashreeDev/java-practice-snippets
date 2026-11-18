package com.javapractice.day01;

public class ThreadCreationDemo {
	public static void main(String[] args) {
		// Log the entry point thread name (managed by JVM as "main")
		System.out.println("Main thread started: " + Thread.currentThread().getName());
		
		// 1. Program to an interface (Dependency Inversion / Polymorphism)
		Runnable task = new TaskRunner();
		
		// 2. Allocate the Thread object in the JVM Heap and assign an explicit identifier
		Thread workerThread = new Thread(task, "Worker-Thread-1");
		
		// 3. Inspect thread state (Will output 'NEW' because OS thread is not yet spawned)
		System.out.println("Worker thread state after creation: " + workerThread.getState());
		
		// 4. Native invocation: Allocate OS thread stack, register with OS scheduler, transition to RUNNABLE
		workerThread.start();
		
		// 5. Inspect state immediately after start (Will output RUNNABLE or TIMED_WAITING)
		System.out.println("Worker thread state after start(): " + workerThread.getState());
		
		// 6. Demonstrate asynchronous non-blocking behavior (main thread continues immediately)
		System.out.println("Main thread execution continues concurrently...");
		
		try {
			// 7. Synchronization Barrier: Block main thread call stack until workerThread completes
			workerThread.join();
		} catch (InterruptedException e) {
			// Checked exception handling if the waiting main thread receives an interrupt signal
			System.err.println("Main thread interrupted while waiting.");
		}
		
		// 8. Lifecycle conclusion: Thread has exited run() and transitioned to TERMINATED
		System.out.println("Worker thread state after completion: " + workerThread.getState());
		System.out.println("Main thread finished.");
	}
}

/**
 * TaskRunner: Represents the unit of work (Task) to be executed asynchronously.
 * Implements Runnable to decouple task logic from Thread lifecycle management.
 */
class TaskRunner implements Runnable {
	@Override
	public void run() {
		// Capture the name of whichever thread is assigned to execute this stack frame
		String currentThreadName = Thread.currentThread().getName();
		System.out.println(currentThreadName + ": Task execution started.");
		
		try {
			// Simulate 2 seconds of blocking I/O or heavy computation
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// Preserve interrupt status so upstream callers/monitors are aware of cancellation
			Thread.currentThread().interrupt();
			System.err.println(currentThreadName + ": Thread was interrupted.");
		}
		
		System.out.println(currentThreadName + ": Task execution finished.");
	}
}
