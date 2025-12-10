package com.codegnan.collections;

import java.util.PriorityQueue;

public class QueueExample {

	public static void main(String[] args) {
		PriorityQueue<Product> pq = new PriorityQueue<>(new PriorityComparator());
		pq.add(new Product(1, "laptop", 56430));
		pq.add(new Product(10, "phone", 74974));
		pq.add(new Product(3, "watch", 55849));
		pq.add(new Product(17, "pen", 94390));
		pq.add(new Product(5, "shoe", 99857));

//		System.out.println(pq);
		for(Product p: pq) {
			System.out.println(p);
		}
	}

}
