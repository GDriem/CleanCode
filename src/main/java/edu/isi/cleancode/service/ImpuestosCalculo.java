package edu.isi.cleancode.service;

import edu.isi.cleancode.model.Order;

public class ImpuestosCalculo {

    public static double calculateTaxes(Order order, double subtotal) {
        if ("HN".equals(order.getCountryCode())) {
            return MathFuncionesAuxiliares.round2(subtotal * 0.15);
        }
        if ("PE".equals(order.getCountryCode())) {
            return MathFuncionesAuxiliares.round2(subtotal * 0.18);
        }
        if ("CL".equals(order.getCountryCode())) {
            return MathFuncionesAuxiliares.round2(subtotal * 0.19);
        }
        return MathFuncionesAuxiliares.round2(subtotal * 0.15);
    }
}
