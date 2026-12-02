package com.javapractice.day05;

/**
 * Shared buffer holding one message at a time.
 * Coordinates Producer and Consumer threads using wait() and notifyAll().
 */
class MessageBuffer {
	private String message;
	private boolean hasMessage = false;
	
	// Synchronized so only one thread holds the monitor lock at a time
	public synchronized void produce(String newMessage) throws InterruptedException {
		// Use 'while' (not 'if') so the thread re-checks the condition after waking up
		while (hasMessage) {
			// Releases the lock and pauses until another thread calls notifyAll()
			wait();
		}
		
		this.message = newMessage;
		this.hasMessage = true;
		System.out.println(Thread.currentThread().getName() + " produced: " + newMessage);
		
		// Wakes up all threads waiting on this buffer's monitor lock
		notifyAll();
	}
	
	public synchronized String consume() throws InterruptedException {
		// Wait until a message is placed in the buffer
		while (!hasMessage) {
			wait();
		}
		
		String consumedMessage = this.message;
		this.hasMessage = false;
		System.out.println(Thread.currentThread().getName() + " consumed: " + consumedMessage);
		
		// Wakes up waiting producer threads so they can write the next message
		notifyAll();
		return consumedMessage;
	}
}

public class ProducerConsumerDemo {
	public static void main(String[] args) {
		// Single shared buffer on the JVM Heap (effectively final for lambda capture)
		MessageBuffer buffer = new MessageBuffer();
		
		// Producer thread: produces 5 messages (faster at 500ms)
		Thread producerThread = new Thread(() -> {
			// 'i' is a local variable stored on Producer's private Stack
			for (int i = 1; i <= 5; i++) {
				try {
					buffer.produce("Message-" + i);
					Thread.sleep(500);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}
		}, "Producer");
		
		// Consumer thread: consumes 5 messages (slower at 800ms)
		Thread consumerThread = new Thread(() -> {
			// 'i' is a separate local variable on Consumer's private Stack
			for (int i = 1; i <= 5; i++) {
				try {
					buffer.consume();
					Thread.sleep(800);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}
		}, "Consumer");
		
		// Start both threads concurrently
		producerThread.start();
		consumerThread.start();
		
		// Synchronization barrier: main thread waits until both threads finish
		try {
			producerThread.join();
			consumerThread.join();
		} catch (InterruptedException e) {
			System.err.println("Main thread interrupted.");
		}
		
		System.out.println("All messages produced and consumed successfully.");
	}
}
