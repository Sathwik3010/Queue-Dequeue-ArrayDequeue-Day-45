package com.codegnan.collections;

import java.util.Comparator;

public class PriorityComparator implements Comparator<Product>{

	@Override
	public int compare(Product p1, Product p2) {
		return Integer.compare(p1.getId(), p2.getId());
//		return p1.getName().compareTo(p2.getName());
//		return Double.compare(p1.getPrice(), p2.getPrice());
	}

}
