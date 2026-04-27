package edu.isi.cleancode.service;

import edu.isi.cleancode.model.Order;

public class ShippingCalculator {
    public double calculateShipping(Order order, double subtotal) {
        if (order.isPriority()) {
            return order.getCountryCode().equals("PE") ? 15 : 25;
        }

        if (subtotal > 100) return 0;

        return order.getCountryCode().equals("PE") ? 10 : 20;
    }
}
