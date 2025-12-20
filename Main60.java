package com.codegnan.collections;

import java.util.ArrayDeque;
import java.util.Scanner;

public class Main60 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayDeque<Integer> deque = new ArrayDeque<>();
		
		String input = sc.nextLine();
		String[] values = input.split("\\s+");
		
		for(String val: values) {
			deque.add(Integer.parseInt(val));
		}
		
		int max = Integer.MIN_VALUE;
		for(int num : deque) {
			if(num>max)
				max = num;
		}
		System.out.println(max);
		sc.close();
	}

}
