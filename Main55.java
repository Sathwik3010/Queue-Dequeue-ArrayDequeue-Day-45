package com.codegnan.collections;

import java.util.ArrayDeque;
import java.util.Scanner;

public class Main55 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayDeque<Integer> deque = new ArrayDeque<>();
		String line = sc.nextLine().trim();
		String [] parts = line.split("\\s+");
		for(String s: parts) {
			deque.addLast(Integer.parseInt(s));
		}
		
		boolean isPalindrom = true;
		
		while(deque.size()>1) {
			if(!deque.pollFirst().equals(deque.pollLast())) {
				isPalindrom = false;
				break;
			}
		}
		System.out.println(isPalindrom);
		sc.close();
	}

}
