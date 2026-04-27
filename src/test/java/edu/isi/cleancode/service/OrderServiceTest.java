package edu.isi.cleancode.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import edu.isi.cleancode.model.Order;
import edu.isi.cleancode.model.OrderItem;

class OrderServiceTest {

    private final OrderService service = new OrderService();

    @Test
    void calculateTotal_forPeruPriorityOrder_shouldIncludePriorityShippingAndTax() {
        Order order = new Order("ORD-1", "Grace Hopper", "PE", true);
        order.addItem(new OrderItem("BOOK", 2, 50));

        double total = service.calculateTotal(order);

        assertEquals(133.0, total);
    }

    @Test
    void calculateTotal_forLargeRegularOrder_shouldHaveFreeShipping() {
        Order order = new Order("ORD-2", "Alan Turing", "PE", false);
        order.addItem(new OrderItem("KIT", 1, 200));

        double total = service.calculateTotal(order);

        assertEquals(236.0, total);
    }

    @Test
    void calculateTotal_forHondurasRegularOrder_shouldUse15PercentTax() {
        Order order = new Order("ORD-3", "Katherine Johnson", "HN", false);
        order.addItem(new OrderItem("MOUSE", 1, 100));

        double total = service.calculateTotal(order);

        assertEquals(135.0, total);
    }
    
    //Casos Frontera

    // Envio gratis solo si subtotal > 100
    @Test
    void calculateTotal_whenSubtotalIsExactly100_shouldNotHaveFreeShipping() {
        Order order = new Order("ORD-4", "Test User", "PE", false);
        order.addItem(new OrderItem("ITEM", 1, 100));

        double total = service.calculateTotal(order);

        
        assertEquals(128, total);
    }

    // Pais no contemplado tax = 15%
    @Test
    void calculateTotal_forUnknownCountry_shouldUse15PercentTax() {
        Order order = new Order("ORD-6", "Test User", "US", false);
        order.addItem(new OrderItem("ITEM", 1, 200));

        double total = service.calculateTotal(order);

        
        assertEquals(230, total);
    }

    //Prioridad internacional
    @Test
    void calculateTotal_forInternationalPriorityOrder_shouldIncludePriorityShipping() {
        Order order = new Order("ORD-7", "Test User", "HN", true);
        order.addItem(new OrderItem("ITEM", 1, 100));

        double total = service.calculateTotal(order);
        // subtotal = 100, shipping = 25, tax = 15;
        // total = subtotal + shipping + tax
        assertEquals(140, total);
    }
}
