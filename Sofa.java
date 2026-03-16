package com.ecommerce.shipping;

public class Sofa implements Furniture {
    private double distanceInKm;

    public Sofa(double distanceInKm) {
        this.distanceInKm = distanceInKm;
    }

    public double getDistanceInKm() {
        return distanceInKm;
    }

    @Override
    public double accept(ShippingVisitor visitor) {
        return visitor.visit(this);
    }
}