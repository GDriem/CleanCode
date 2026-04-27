package edu.isi.cleancode.service;

public class TaxCalculator {
    
    public double calculateTax(String countryCode, double subtotal) {
        switch (countryCode) {
            case "PE": return subtotal * 0.18;
            case "HN": return subtotal * 0.15;
            case "CL": return subtotal * 0.19;
            default: return subtotal * 0.10;
        }
    }

}
