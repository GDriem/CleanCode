package edu.isi.cleancode.validation;

import edu.isi.cleancode.model.Order;
import edu.isi.cleancode.model.OrderItem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OrderValidator {

    private static final Logger log = LoggerFactory.getLogger(OrderValidator.class);

    public boolean isValid(Order order) {
        if (order == null) {
            log.error("Order es null");
            return false;
        }

        if (order.getId() == null || order.getId().isBlank()) {
            log.error("El ID de la orden es obligatorio");
            return false;
        }

        if (order.getCustomerName() == null || order.getCustomerName().isBlank()) {
            log.error("El nombre del cliente es obligatorio");
            return false;
        }

        if (order.getCountryCode() == null || order.getCountryCode().isBlank()) {
            log.error("El codigo de pais es obligatorio");
            return false;
        }

        if (order.getItems().isEmpty()) {
            log.error("La orden no tiene items");
            return false;
        }

        for (OrderItem item : order.getItems()) {
            if (item.getQuantity() <= 0 ) {
                log.error("La cantidad del item debe ser mayor que cero");
                return false;
            }
            if(item.getUnitPrice() <= 0){
                log.error("El precio del item debe ser mayor que cero");
                return false;
            }
        }

        return true;
    }
}
