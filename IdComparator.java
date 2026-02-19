package com.codegynan.Day24.entity;

import java.util.Comparator;

public class IdComparator implements Comparator {
	@Override
	public int compare(Object o1, Object o2) {
		int currentId = 0, anotherId = 0;
		
		if (o1 instanceof Product) {
			Product currentProduct = (Product) o1;
			Product anotherProduct = (Product) o2;
			
			currentId = currentProduct.getId();
			anotherId = anotherProduct.getId();
		} else if (o1 instanceof Customer) {
			Customer currentCustomer = (Customer) o1;
			Customer anotherCustomer = (Customer) o2;
			
			currentId = currentCustomer.getId();
			anotherId = anotherCustomer.getId();
		} else if (o1 instanceof Order) {
			Order currentOrder = (Order) o1;
			Order anotherOrder = (Order) o2;
				
			currentId = currentOrder.getId();
			anotherId = anotherOrder.getId();
		}
		
		if (currentId > anotherId) {
			return 1;
		} else if (currentId < anotherId) {
			return -1;
		}
		
		return 0;
	}
}