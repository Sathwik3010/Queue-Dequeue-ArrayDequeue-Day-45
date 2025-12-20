package com.codegnan.collections;

import java.util.ArrayDeque;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class Main61 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		ArrayDeque<Integer> deque = new ArrayDeque<>();
		
		String input = sc.nextLine().trim();
		String[] values = input.split("\\s+");
		
		for(String val: values) {
			deque.add(Integer.parseInt(val));
		}
		
		LinkedHashSet<Integer> set = new LinkedHashSet<>(deque);
		
		ArrayDeque<Integer> result = new ArrayDeque<>(set);
		
		System.out.println(result);
		sc.close();
	}

}
