package com.ecommerce.shipping;

public class ShippingCostCalculator implements ShippingVisitor {

    @Override
    public double visit(Chair chair) {
        // Calculation: Flat rate $10 + $0.50 per kg
        return 10.0 + (chair.getWeight() * 0.5);
    }

    @Override
    public double visit(Table table) {
        // Calculation: $2.00 per square foot of surface area
        return table.getSurfaceArea() * 2.0;
    }

    @Override
    public double visit(Sofa sofa) {
        // Calculation: $50.00 base + $1.50 per km of distance
        return 50.0 + (sofa.getDistanceInKm() * 1.5);
    }
}