package com.codegnan.collections;

import java.util.ArrayDeque;
import java.util.Scanner;

public class Main53 {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        int n = sc.nextInt();
	        ArrayDeque<Integer> queue = new ArrayDeque<>();

	        // Enqueue elements
	        for (int i = 0; i < n; i++) {
	            queue.addLast(sc.nextInt());
	        }

	        // Dequeue and print elements (FIFO)
	        int count = 0;
	        while (!queue.isEmpty()) {
	            if (count > 0) System.out.print(" ");
	            System.out.print(queue.pollFirst());
	            count++;
	        }
	}

}
