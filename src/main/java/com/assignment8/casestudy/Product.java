package com.assignment8.casestudy;

public class Product {
	private String productId;
	private String productName;
	private Category category;
	private double price;
	private int stockQuantity;
	private String seller;
	private double rating;
	public Product(String productId, String productName, Category category, double price, int stockQuantity,
			String seller, double rating) {
		this.productId = productId;
		this.productName = productName;
		this.category=category;
		this.price = price;
		this.stockQuantity = stockQuantity;
		this.seller = seller;
		this.rating = rating;
	}
	public String getProductId() {
		return productId;
	}
	public String getProductName() {
		return productName;
	}
	
	public double getPrice() {
		return price;
	}
	public int getStockQuantity() {
		return stockQuantity;
	}
	public String getSeller() {
		return seller;
	}
	public double getRating() {
		return rating;
	}
	
	public void setStockQuantity(int stockQuantity) {
		this.stockQuantity = stockQuantity;
	}
	public Category getCategory() {
	    return category;
	}

	public void setCategory(Category category) {
	    this.category = category;
	}
	
}
