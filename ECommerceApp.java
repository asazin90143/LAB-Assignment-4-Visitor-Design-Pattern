package com.ecommerce.shipping;

import java.util.ArrayList;
import java.util.List;

public class ECommerceApp {
    public static void main(String[] args) {
        // 1. Create the Object Structure (Our Cart)
        List<Furniture> cart = new ArrayList<>();
        cart.add(new Chair(8.0));    // 8kg chair
        cart.add(new Table(25.0));   // 25 sq ft table
        cart.add(new Sofa(45.0));    // 45km delivery distance

        // 2. Initialize the Visitor
        ShippingVisitor calculator = new ShippingCostCalculator();

        // 3. Perform the calculation
        double totalShipping = 0;
        System.out.println("--- Furniture Shipping Receipt ---");
        
        for (Furniture item : cart) {
            double cost = item.accept(calculator);
            totalShipping += cost;
            
            String type = item.getClass().getSimpleName();
            System.out.printf("Item: %-10s | Shipping Cost: $%.2f%n", type, cost);
        }

        System.out.println("----------------------------------");
        System.out.printf("Total Shipping Fee: $%.2f%n", totalShipping);
    }
}