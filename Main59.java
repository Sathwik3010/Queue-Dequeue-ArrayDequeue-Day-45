package com.codegnan.collections;

import java.util.ArrayDeque;
import java.util.Scanner;

public class Main59 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayDeque<Integer> deque1 = new ArrayDeque<>();
		ArrayDeque<Integer> deque2 = new ArrayDeque<>();

		String line1 = sc.nextLine();
		String[] arr1 = line1.split("\\s+");
		for(String val: arr1) {
			deque1.add(Integer.parseInt(val));
		}
		
		String line2 = sc.nextLine();
		String[] arr2 = line2.split("\\s+");
		for(String val: arr2) {
			deque2.add(Integer.parseInt(val));
		}
		
		ArrayDeque<Integer> merger = new ArrayDeque<>();
		
		while(!deque1.isEmpty() && !deque2.isEmpty()) {
			if(deque1.peek() <= deque2.peek()) {
				merger.add(deque1.poll());
			} else {
				merger.add(deque2.poll());
			}
		}
		
		while(!deque1.isEmpty()) {
			merger.add(deque1.poll());
		}
		while(!deque2.isEmpty()) {
			merger.add(deque2.poll());
		}
		
		System.out.println(merger);
		sc.close();
	}

}
