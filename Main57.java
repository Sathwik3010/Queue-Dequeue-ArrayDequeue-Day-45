package com.codegnan.collections;

import java.util.ArrayDeque;
import java.util.Scanner;

public class Main57 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int size = sc.nextInt();
		ArrayDeque<Integer> deque = new ArrayDeque<>();
		
		for(int i=0; i<size; i++) {
			deque.add(sc.nextInt());
		}
		
		int n = sc.nextInt();
		for(int i=0; i<n; i++) {
			if(!deque.isEmpty()) {
				deque.poll();
			}
		}
		
		System.out.println(deque);
		sc.close();
	}

}
