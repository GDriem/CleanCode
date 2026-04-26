package edu.isi.cleancode.validation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import edu.isi.cleancode.model.Order;
import edu.isi.cleancode.model.OrderItem;

import java.util.ArrayList;
import java.util.List;

class OrderValidatorTest {

    private final OrderValidator validator = new OrderValidator();

    @Test
    void isValid_shouldReturnTrueForValidOrder() {
        Order order = new Order("ORD-10", "Linus Torvalds", "CL", false);
        order.addItem(new OrderItem("USB", 2, 20));

        assertTrue(validator.isValid(order, new ArrayList<>()));
    }

    @Test
    void isValid_shouldReturnFalseWhenNoItems() {
        Order order = new Order("ORD-11", "Margaret Hamilton", "PE", false);

        assertFalse(validator.isValid(order, new ArrayList<>()));
    }

    @Test
    void isValid_duplicadoOrderID_shouldBeFalse() {
        List<Order> ordenExistente = new ArrayList<>();
        
        Order order1 = new Order("ORD-1001", "Ada Lovelace", "HN", false);
        order1.addItem(new OrderItem("LAP-001", 1, 2500.00));
        ordenExistente.add(order1);

        Order order2 = new Order("ORD-1001", "Luna Lunera", "CAN", true);
        order2.addItem(new OrderItem("MOU-002", 1, 150.00));

        assertFalse(validator.isValid(order2, ordenExistente));
    }


}
