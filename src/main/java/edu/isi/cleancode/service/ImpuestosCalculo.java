package edu.isi.cleancode.service;

import edu.isi.cleancode.model.Order;

public class ImpuestosCalculo {

    public static double calculateTaxes(Order order, double subtotal) {
        double impuesto= switch (order.getCountryCode()) {
            case "HN" -> 0.15;
            case "PE" -> 0.18;
            case "CL" -> 0.19;
            case "MX" -> 0.16;
            case "AR" -> 0.21;
            case "CO" -> 0.19;
            default -> 0.15;
        };
        return MathFuncionesAuxiliares.round2(subtotal * impuesto);
    }
}
