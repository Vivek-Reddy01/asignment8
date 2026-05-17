package com.assignment8.casestudy;

import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

public class EcommerceAnalytics {

    List<Order> orders;
    List<Product> products;
    List<Customer> customers;

    public EcommerceAnalytics(List<Order> orders, List<Product> products, List<Customer> customers) {
        this.orders = orders;
        this.products = products;
        this.customers = customers;
    }

    public long totalOrdersToday() {
        return orders.stream()
                .filter(o -> o.getOrderDate().toLocalDate().equals(LocalDate.now()))
                .count();
    }

    public double totalRevenue() {
        return orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .mapToDouble(Order::getOrderAmount)
                .sum();
    }

    public List<Order> pendingOrders() {
        return orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.PLACED)
                .toList();
    }

    public List<Order> highValueOrders() {
        return orders.stream()
                .filter(o -> o.getOrderAmount() > 10000)
                .toList();
    }

    public long cancelledOrdersCount() {
        return orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.CANCELLED)
                .count();
    }

    public double averageOrderValue() {
        return orders.stream()
                .mapToDouble(Order::getOrderAmount)
                .average()
                .orElse(0);
    }

    // ✅ LEVEL 2

    public LinkedHashMap<String, Double> topCustomers() {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getCustomerId,
                        Collectors.summingDouble(Order::getOrderAmount)))
                .entrySet().stream()
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .limit(10)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new));
    }

    public Map<Boolean, Double> primeRevenueContribution() {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        Order::isPrime,
                        Collectors.summingDouble(Order::getOrderAmount)
                ));
    }

    public List<String> returnFraudCustomers() {
        return orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.RETURNED)
                .collect(Collectors.groupingBy(
                        Order::getCustomerId,
                        Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() > 3)
                .map(Map.Entry::getKey)
                .toList();
    }

    public Map<String, Long> cityWiseOrders() {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getDeliveryCity,
                        Collectors.counting()
                ));
    }

    public Map<String, Long> customerLifetimeValue() {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getCustomerId,
                        Collectors.counting()
                ));
    }

    public List<String> inactiveCustomers() {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getCustomerId,
                        Collectors.mapping(
                                Order::getOrderDate,
                                Collectors.maxBy(LocalDateTime::compareTo)
                        )
                ))
                .entrySet().stream()
                .filter(e -> e.getValue().get()
                        .isBefore(LocalDateTime.now().minusDays(30)))
                .map(Map.Entry::getKey)
                .toList();
    }


    public Map<String, Integer> bestSellingProducts() {
        return orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .collect(Collectors.groupingBy(
                        Order::getProductId,
                        Collectors.summingInt(Order::getQuantity)
                ));
    }

    public Map<Category, Double> categoryRevenue() {

        Map<String, Category> productMap =
                products.stream()
                        .collect(Collectors.toMap(
                                Product::getProductId,
                                Product::getCategory));

        return orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .collect(Collectors.groupingBy(
                        o -> productMap.get(o.getProductId()),
                        Collectors.summingDouble(Order::getOrderAmount)
                ));
    }

    public List<Product> lowStockHighSelling() {

        Map<String, Integer> sales = orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .collect(Collectors.groupingBy(
                        Order::getProductId,
                        Collectors.summingInt(Order::getQuantity)
                ));

        return products.stream()
                .filter(p -> p.getStockQuantity() < 10 &&
                        sales.getOrDefault(p.getProductId(), 0) > 50)
                .toList();
    }

    public List<String> highReturnProducts() {

        Map<String, Long> total = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getProductId,
                        Collectors.counting()));

        Map<String, Long> returned = orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.RETURNED)
                .collect(Collectors.groupingBy(
                        Order::getProductId,
                        Collectors.counting()));

        return total.entrySet().stream()
                .filter(e -> {
                    long ret = returned.getOrDefault(e.getKey(), 0L);
                    return (double) ret / e.getValue() > 0.15;
                })
                .map(Map.Entry::getKey)
                .toList();
    }

    public Map<String, Double> avgDeliveryTime() {

        return orders.stream()
                .filter(o -> o.getDeliveryDate() != null)
                .collect(Collectors.groupingBy(
                        Order::getDeliveryCity,
                        Collectors.averagingDouble(o ->
                                Duration.between(
                                        o.getOrderDate(),
                                        o.getDeliveryDate())
                                        .toHours() / 24.0
                        )
                ));
    }

    public Map<PaymentMode, Double> paymentPreference() {

        double total = orders.stream()
                .mapToDouble(Order::getOrderAmount)
                .sum();

        return orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getPaymentMode,
                        Collectors.collectingAndThen(
                                Collectors.summingDouble(Order::getOrderAmount),
                                amt -> (amt / total) * 100
                        )
                ));
    }

    public List<String> multiCityFraud() {

        return orders.stream()
                .collect(Collectors.groupingBy(Order::getCustomerId))
                .entrySet().stream()
                .filter(e -> {
                    Map<LocalDate, Set<String>> map =
                            e.getValue().stream()
                                    .collect(Collectors.groupingBy(
                                            o -> o.getOrderDate().toLocalDate(),
                                            Collectors.mapping(
                                                    Order::getDeliveryCity,
                                                    Collectors.toSet()
                                            )
                                    ));
                    return map.values().stream()
                            .anyMatch(set -> set.size() > 1);
                })
                .map(Map.Entry::getKey)
                .toList();
    }

    public List<Product> pricingIssues() {

        Map<String, Integer> sales = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getProductId,
                        Collectors.summingInt(Order::getQuantity)
                ));

        return products.stream()
                .filter(p -> p.getRating() < 3.5 &&
                        sales.getOrDefault(p.getProductId(), 0) > 100)
                .toList();
    }

    public List<Product> highStockLowSales() {

        Map<String, Integer> recentSales = orders.stream()
                .filter(o -> o.getOrderDate()
                        .isAfter(LocalDateTime.now().minusDays(30)))
                .collect(Collectors.groupingBy(
                        Order::getProductId,
                        Collectors.summingInt(Order::getQuantity)
                ));

        return products.stream()
                .filter(p -> p.getStockQuantity() > 100 &&
                        recentSales.getOrDefault(p.getProductId(), 0) < 10)
                .toList();
    }

    public List<String> primeConversion() {

        return orders.stream()
                .filter(o -> !o.isPrime() &&
                        o.getOrderDate().isAfter(LocalDateTime.now().minusDays(30)))
                .collect(Collectors.groupingBy(
                        Order::getCustomerId,
                        Collectors.counting()
                ))
                .entrySet().stream()
                .filter(e -> e.getValue() > 5)
                .map(Map.Entry::getKey)
                .toList();
    }

    public LinkedHashMap<String, Double> topSellers() {

        Map<String, String> productSeller =
                products.stream()
                        .collect(Collectors.toMap(
                                Product::getProductId,
                                Product::getSeller));

        return orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .collect(Collectors.groupingBy(
                        o -> productSeller.get(o.getProductId()),
                        Collectors.summingDouble(Order::getOrderAmount)))
                .entrySet().stream()
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new));
    }

    public double monthlyGrowth() {

        double current = orders.stream()
                .filter(o -> o.getOrderDate().getMonth()
                        == LocalDate.now().getMonth())
                .mapToDouble(Order::getOrderAmount)
                .sum();

        double prev = orders.stream()
                .filter(o -> o.getOrderDate().getMonth()
                        == LocalDate.now().minusMonths(1).getMonth())
                .mapToDouble(Order::getOrderAmount)
                .sum();

        if (prev == 0) return 0;

        return ((current - prev) / prev) * 100;
    }
}