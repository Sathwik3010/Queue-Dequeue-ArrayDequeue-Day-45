package com.codegnan.collections;

import java.util.ArrayDeque;
import java.util.Scanner;

public class Main56 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayDeque<Integer> deque = new ArrayDeque<>();
		
		String input = sc.nextLine();
		String[] values = input.split(" ");
		
		for(String val: values) {
			deque.add(Integer.parseInt(val));
		}
		
		int sum=0;
		for(int num: deque) {
			sum+=num;
		}
		
		System.out.println(sum);
		sc.close();
	}

}
