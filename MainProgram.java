package com.codegynan.Day24.program;

import java.util.TreeSet;
import com.codegynan.Day24.entity.Customer;
import com.codegynan.Day24.entity.Product;
import com.codegynan.Day24.entity.Order;


public class MainProgram {
	public static void main(String[] args) {
		Product product1 = new Product(101,"Maggi",25);
		Product product2 = new Product(102,"Chocolate",50);
		Product product3 = new Product(103,"Pasta",35);
		Product product4 = new Product(104,"Dryfruits",250);
		Product product5 = new Product(105,"Milk",31);
		
		TreeSet<Product> productSet = new TreeSet<Product>() ;
		 productSet.add(product1);
		 productSet.add(product2);
		 productSet.add(product4);
		 productSet.add(product5);
		 productSet.add(product3);
		
		 
		     for (Product product : productSet) {
		    	 int productId= product.getId();
		    	 String productName = product.getName();
		    	 double productPrice= product.getPrice();
		    	 
		    	 System.out.println("Product ID : " + productId);
		    	 System.out.println("Product name : " + productName);
		    	 System.out.println("Product price : " + productPrice);
		     }

	
		Customer customer1 = new Customer(101,"Sita","Reddy");
		Customer customer2 = new Customer(102,"Shashi","suma");
		Customer customer3 = new Customer(103,"Mena","patel");
		Customer customer4 = new Customer(104,"Pragati","reddy");
		Customer customer5 = new Customer(105,"tarun","kumar");
		
		TreeSet<Customer> customerSet = new TreeSet<Customer>() ;
		 customerSet.add(customer1);
		 customerSet.add(customer2);
		 customerSet.add(customer4);
		 customerSet.add(customer5);
		 customerSet.add(customer3);
		
		 
		     for (Customer customer : customerSet) {
		    	 int customerId= customer.getId();
		    	 String firstName = customer.getFirstName();
		    	 String lastName = customer.getLastName();
		    	 
		    	 System.out.println("Customer ID : " + customerId);
		    	 System.out.println("Customer First name : " + firstName);
		    	 System.out.println("Customer name : " + lastName);
		     }
		  
	Order order1 = new Order(101,"12-2-2026","234");
	Order order2 = new Order(102,"2-2-2026","506");
	Order order3 = new Order(103,"22-2-2026","356");
	Order order4 = new Order(104,"1-2-2026","256");
	Order order5 = new Order(105,"10-2-2026","314");

	TreeSet<Order> orderSet = new TreeSet<Order>() ;
	orderSet.add(order1);
	orderSet.add(order2);
	orderSet.add(order4);
	orderSet.add(order5);
	orderSet.add(order3);

 
     for (Order order : orderSet) {
    	 int orderId = order.getId();
    	 String orderDate = order.getOrderDate();
    	 String orderAmount= order.getOrderAmount();
    	 
    	 System.out.println("Order ID : " + orderId);
    	 System.out.println("Order Date : " +  orderDate);
    	 System.out.println("OrderAmount : " +  orderAmount);
     }
	}
}
     
