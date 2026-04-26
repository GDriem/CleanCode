package edu.isi.cleancode.service;

import edu.isi.cleancode.model.Order;
import edu.isi.cleancode.model.OrderItem;

public class OrderService {

    public String generateSummary(Order order) {
        double subtotal = calculateSubtotal(order);
        double shipping = ShippingCalculos.calculateShipping(order, subtotal);
        double taxes = ImpuestosCalculo.calculateTaxes(order, subtotal);
        double total = subtotal + shipping + taxes;

        return "Order " + order.getId() + " for " + order.getCustomerName()
            + " | subtotal=" + MathFuncionesAuxiliares.round2(subtotal)
            + " | shipping=" + MathFuncionesAuxiliares.round2(shipping)
            + " | taxes=" + MathFuncionesAuxiliares.round2(taxes)
            + " | total=" + MathFuncionesAuxiliares.round2(total);
    }

    public double calculateTotal(Order order) {
        double subtotal = calculateSubtotal(order);
        return MathFuncionesAuxiliares.round2(subtotal + ShippingCalculos.calculateShipping(order, subtotal) + ImpuestosCalculo.calculateTaxes(order, subtotal));
    }

    private double calculateSubtotal(Order order) {
        double subtotal = 0;
        for (OrderItem item : order.getItems()) {
            subtotal += item.subtotal();
        }
        return subtotal;
    }

}
