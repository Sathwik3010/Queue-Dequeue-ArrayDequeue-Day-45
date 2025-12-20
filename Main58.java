package com.codegnan.collections;

import java.util.ArrayDeque;
import java.util.Scanner;

public class Main58 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		ArrayDeque<Integer> deque = new ArrayDeque<>();
		
		for(int i=0;i<n;i++) {
			int val = sc.nextInt();
			if(val%2==0)
				deque.addFirst(val);
			else
				deque.addLast(val);
		}
		
		System.out.println(deque);
		sc.close();
	}

}
