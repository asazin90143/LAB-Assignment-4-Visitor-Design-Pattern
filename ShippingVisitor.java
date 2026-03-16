package com.ecommerce.shipping;

/**
 * The Visitor interface declares visiting methods for 
 * each concrete element class.
 */
public interface ShippingVisitor {
    double visit(Chair chair);
    double visit(Table table);
    double visit(Sofa sofa);
}