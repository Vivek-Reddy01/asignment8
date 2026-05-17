package com.assignment8.casestudy;

import java.time.*;
import java.util.*;

public class SampleData {

	public static void generateData(List<Product> products,
            List<Customer> customers,
            List<Order> orders) {

Random r = new Random();

for (int i = 1; i <= 20; i++) {
products.add(new Product("P" + i,"Product" + i,Category.values()[r.nextInt(5)],
1000 + r.nextInt(50000),r.nextInt(200),"Seller" + r.nextInt(5),2 + r.nextDouble() * 3));
}

for (int i = 1; i <= 15; i++) {
customers.add(new Customer("C" + i,"Customer" + i,"c" + i + "@mail.com","99999" + i,"City" +
r.nextInt(5),r.nextBoolean(),LocalDate.now().minusDays(r.nextInt(300))));
}

for (int i = 1; i <= 50; i++) {
orders.add(new Order("O" + i,"C" + (1 + r.nextInt(100)),"P" + (1 + r.nextInt(30)),
1 + r.nextInt(5),1000 + r.nextInt(50000),LocalDateTime.now().minusDays(r.nextInt(20)),OrderStatus.values()[r.nextInt(5)],PaymentMode.values()[r.nextInt(4)],
"City" + r.nextInt(5),r.nextBoolean(),LocalDateTime.now().plusDays(r.nextInt(5))));
}

System.out.println(" Data Loaded Successfully");
}
}