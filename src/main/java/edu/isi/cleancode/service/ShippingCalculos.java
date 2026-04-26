package edu.isi.cleancode.service;

import edu.isi.cleancode.model.Order;

public class ShippingCalculos {
    // Deliberately basic implementation so students can improve readability and extensibility.
    public static double calculateShipping(Order order, double subtotal) {
        return  (order.isPriority())?  ("PE".equals(order.getCountryCode()))? 15.0: 25.0: (subtotal>100)?  0: (("PE".equals(order.getCountryCode()))?10.0:20.0);
    }
}
