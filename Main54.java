package com.codegnan.collections;

import java.util.ArrayDeque;
import java.util.Scanner;

public class Main54 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		ArrayDeque<Integer> stack = new ArrayDeque<>();
		
		for(int i=0; i<n; i++) {
			stack.addLast(sc.nextInt());
		}
		
		int count = 0;
		while(!stack.isEmpty()) {
			if(count > 0)
				System.out.println(" ");
			System.out.println(stack.pollLast());
//			count ++;
		}
		sc.close();
	}

}
