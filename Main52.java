package com.codegnan.collections;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Scanner;

public class Main52 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayDeque <Integer> deque = new ArrayDeque<>();
		
		String line = sc.nextLine().trim();
		String[] parts = line.split("\\s+");
		
		for(String s : parts) {
			deque.add(Integer.parseInt(s));
		}
		
		Iterator<Integer> it = deque.descendingIterator();
		
		while(it.hasNext()) {
			System.out.print(it.next());
			if(it.hasNext())
				System.out.print(" ");
		}
		sc.close();
	}

}
