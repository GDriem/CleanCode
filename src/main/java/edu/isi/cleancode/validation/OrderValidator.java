package edu.isi.cleancode.validation;

import edu.isi.cleancode.model.Order;
import edu.isi.cleancode.model.OrderItem;

public class OrderValidator {

    public boolean isValid(Order order) {
        if (order == null) {
            System.err.println("La orden debe existir y no estar vacía");
            return false;
        }

        if (order.getId() == null || order.getId().isBlank()) {
            System.err.println("El ID de la orden no debe ser vacío");
            return false;
        }

        if (order.getCustomerName() == null || order.getCustomerName().isBlank()) {
            System.err.println("El nombre del cliente en la orden "+order.getId()+" no debe estar vacío");
            return false;
        }

        if (order.getCountryCode() == null || order.getCountryCode().isBlank()) {
            System.err.println("El código del país en la orden "+order.getId()+" no debe ser vacío");
            return false;
        }

        if (order.getItems().isEmpty()) {
            System.err.println("La ordenen "+order.getId()+" no contiene artículos");
            return false;
        }

        for (OrderItem item : order.getItems()) {
            if (item.getQuantity() <= 0 || item.getUnitPrice() <= 0) {
                if (item.getQuantity() <= 0){
                    System.err.println("El artículo: "+item.getSku()+", de la orden: "+order.getId() +", debe tener una cantidad mayor a cero" );
                    return false;
                }else{
                    System.err.println("El artículo: "+item.getSku()+", de la orden: "+order.getId() +", debe tener un precio mayor a cero" );
                    return false;
                }
            }
            
        }

        return true;
    }
}
