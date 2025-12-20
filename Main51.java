package com.codegnan.collections;

import java.util.ArrayDeque;
import java.util.Scanner;

public class Main51 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		ArrayDeque<Integer> deque = new ArrayDeque<>();
		
		for(int i=0;i<n; i++) {
			deque.add(sc.nextInt());
		}
		
		int count = 0;
		for(Integer val : deque) {
			if(count >0)
				System.out.print(" ");
			System.out.print(val);
		}
		sc.close();
	}

}
