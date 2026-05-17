package com.assignment8.casestudy;

import java.time.LocalDateTime;

public class Order {
	private String orderId;
	private String customerId;
	private String productId;
	private int quantity;
	private double orderAmount;
	private LocalDateTime orderDate;
	private OrderStatus status;
	private PaymentMode paymentMode;
	private String deliveryCity;
	private boolean isPrime;
	private LocalDateTime deliveryDate;
	
	public Order(String orderId, String customerId, String productId,
            int quantity, double orderAmount,
            LocalDateTime orderDate,
            OrderStatus status,
            PaymentMode paymentMode,
            String deliveryCity,
            boolean isPrime,
            LocalDateTime deliveryDate) {

   this.setOrderId(orderId);
   this.customerId = customerId;
   this.productId = productId;
   this.quantity = quantity;
   this.orderAmount = orderAmount;
   this.orderDate = orderDate;
   this.status = status;
   this.paymentMode = paymentMode;
   this.deliveryCity = deliveryCity;
   this.isPrime = isPrime;
   this.deliveryDate = deliveryDate;
}


	public String getCustomerId() {
		return customerId;
	}

	public String getProductId() {
		return productId;
	}

	public int getQuantity() {
		return quantity;
	}

	public double getOrderAmount() {
		return orderAmount;
	}

	public LocalDateTime getOrderDate() {
		return orderDate;
	}

	public String getDeliveryCity() {
		return deliveryCity;
	}

	public boolean isPrime() {
		return isPrime;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public void setProductId(String productId) {
		this.productId = productId;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public void setOrderAmount(double orderAmount) {
		this.orderAmount = orderAmount;
	}

	public void setOrderDate(LocalDateTime orderDate) {
		this.orderDate = orderDate;
	}

	public void setDeliveryCity(String deliveryCity) {
		this.deliveryCity = deliveryCity;
	}

	public void setPrime(boolean isPrime) {
		this.isPrime = isPrime;
	}

	public LocalDateTime getDeliveryDate() {
		return deliveryDate;
	}

	public void setDeliveryDate(LocalDateTime deliveryDate) {
		this.deliveryDate = deliveryDate;
	}
	public OrderStatus getStatus() {
	    return status;
	}

	public void setStatus(OrderStatus status) {
	    this.status = status;
	}
	public PaymentMode getPaymentMode() {
	    return paymentMode;
	}

	public void setPaymentMode(PaymentMode paymentMode) {
	    this.paymentMode = paymentMode;
	}


	public String getOrderId() {
		return orderId;
	}


	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	

}
