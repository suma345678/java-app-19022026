package com.codegynan.Day24.entity;

public class Order  implements Comparable{
	private int id;
	private String orderDate;
	private String orderAmount;
	
	public Order() {
		
	}

	public Order(int id, String orderDate, String orderAmount) {
		super();
		this.id = id;
		this.orderDate = orderDate;
		this.orderAmount = orderAmount;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}

	public String getOrderAmount() {
		return orderAmount;
	}

	public void setOrderAmount(String orderAmount) {
		this.orderAmount = orderAmount;
	}
	@Override
	public int compareTo(Object o) {
		Order currentOrder = this;
		Order anotherOrder = (Order) o;
		
		if(currentOrder.id > anotherOrder.id) {
			return 1;
		}else if(currentOrder.id < anotherOrder.id) {
			return -1;
		}
		return 0;
	}
}

