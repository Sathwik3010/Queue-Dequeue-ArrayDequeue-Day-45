package com.codegnan.collections;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main62 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        String input = sc.nextLine().trim();
        if(!input.isEmpty()) {
        	for(String val: input.split("\\s+")) {
        		deque.add(Integer.parseInt(val));
        	}
        }
        
        ArrayList<Integer> list = new ArrayList<>(deque);

        Collections.sort(list);
        
        ArrayDeque<Integer> sortedDeque = new ArrayDeque<>(list);
        System.out.println(sortedDeque);
		sc.close();
	}

}
