package com.codegynan.Day24.entity;

public class Customer implements Comparable {
	private int id;
	private String firstName;
	private String lastName;

	public Customer() {
		
	}

	public Customer(int id, String firstName, String lastName) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	@Override
	public int compareTo(Object o) {
		Customer currentCustomer = this;
		Customer anotherCustomer = (Customer) o;
		
		if(currentCustomer.id > anotherCustomer .id) {
			return 1;
		}else if(currentCustomer.id < anotherCustomer .id) {
			return -1;
		}
		return 0;
	}
	

}
