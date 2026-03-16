package com.ecommerce.shipping;

/**
 * The Element interface defines the 'accept' method.
 */
public interface Furniture {
    double accept(ShippingVisitor visitor);
}