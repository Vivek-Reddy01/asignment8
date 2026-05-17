package com.assignment8.casestudy;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainApp {
	public static void main(String[] args) {

		ArrayList<Product> products = new ArrayList<>();
		ArrayList<Customer> customers = new ArrayList<>();
		ArrayList<Order> orders = new ArrayList<>();
	    SampleData.generateData(products, customers, orders);
	    EcommerceAnalytics service =
	            new EcommerceAnalytics(orders, products, customers);

	    Scanner sc = new Scanner(System.in);
	    while (true) {
	        System.out.println("\n===== AMAZON ANALYTICS MENU =====");
	        System.out.println("1. Executive Summary");
	        System.out.println("2. Revenue Analysis");
	        System.out.println("3. Top Customers");
	        System.out.println("4. Fraud Detection");
	        System.out.println("5. Inventory Alerts");
	        System.out.println("6. Payment Analysis");
	        System.out.println("7. Exit");

	        int choice = sc.nextInt();

	        switch (choice) {

	            case 1:
	                System.out.println("\nEXECUTIVE SUMMARY");
	                System.out.println("Orders Today: " + service.totalOrdersToday());
	                System.out.println("Revenue: ₹" + service.totalRevenue());
	                System.out.println("Avg Order: ₹" + service.averageOrderValue());
	                break;

	            case 2:
	                System.out.println("\nCATEGORY REVENUE");
	                service.categoryRevenue()
	                        .forEach((k, v) -> System.out.println(k + ": ₹" + v));

	                System.out.println("\nPrime Revenue:");
	                service.primeRevenueContribution()
	                        .forEach((k, v) ->
	                                System.out.println((k ? "Prime" : "Non-Prime") + ": ₹" + v));
	                break;

	            case 3:
	                System.out.println("\nTOP CUSTOMERS");
	                service.topCustomers()
	                        .forEach((k, v) ->
	                                System.out.println(k + ": ₹" + v));
	                break;

	            case 4:
	                System.out.println("\nFRAUD DETECTION");

	                List<String> fraud = service.multiCityFraud();

	                if (fraud.isEmpty())
	                    System.out.println("No fraud detected");
	                else
	                    fraud.forEach(c -> System.out.println("Customer: " + c));

	                break;

	            case 5:
	                System.out.println("\nLOW STOCK + HIGH SALES");

	                service.lowStockHighSelling()
	                        .forEach(p ->
	                                System.out.println(
	                                        p.getProductName() + " stock: " + p.getStockQuantity()
	                                ));
	                break;

	            case 6:
	                System.out.println("\nPAYMENT PREFERENCES");

	                service.paymentPreference()
	                        .forEach((k, v) ->
	                                System.out.println(k + ": " + v + "%"));
	                break;

	            case 7:
	                System.out.println("Exiting...");
	                return;

	            default:
	                System.out.println("Invalid choice");
	        }
	    }
	}

}