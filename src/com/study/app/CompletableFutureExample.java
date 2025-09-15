package com.study.app;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureExample {
	public static void main(String[] args) throws Exception {
		CompletableFuture<Integer> task1 = CompletableFuture.supplyAsync(() -> {
			sleep(1000);
			return 10;
		});

		CompletableFuture<Integer> task2 = CompletableFuture.supplyAsync(() -> {
			sleep(500);
			return 20;
		});

		CompletableFuture<Integer> result = task1.thenCombine(task2, Integer::sum);
		System.out.println("Result: " + result.get());
	}

	/*
	 * supplyAsync → runs tasks on a separate thread.
	 * 
	 * thenCombine → combines result of both tasks.
	 * 
	 * result.get() → waits until both finish and returns sum
	 */
	
	private static void sleep(int ms) {
		try {
			Thread.sleep(ms);
		} catch (InterruptedException e) {
		}
	}
}
