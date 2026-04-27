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
        order.addItem(new OrderItem("MOUSE", 1, 150));

        double total = service.calculateTotal(order);

        assertEquals(172.5, total);
    }

    @Test
    void calculateTotal_forMontoExactoEnLimite_shouldHaveShipping() {
        Order order = new Order("ORD-4", "Juana Polonia", "HN", false);
        order.addItem(new OrderItem("KITE", 1, 100));

        double total = service.calculateTotal(order);

        assertEquals(135.0, total);
    }
    @Test
    void calculateTotal_forMontoExactoEnLimiteCaso2_shouldHaveShipping() {
        Order order = new Order("ORD-5", "Magdalena Gomez", "HN", false);
        order.addItem(new OrderItem("Cellphone", 2, 50));

        double total = service.calculateTotal(order);

        assertEquals(135.0, total);
    }
    

    @Test
    void calculateTotal_paisNoRegistradoMontoMenor_Shipping20yTax15() {
        Order order = new Order("ORD-6", "Pablo Panfilo", "CAN", false);
        order.addItem(new OrderItem("Headphones", 1, 50)); 

        double total = service.calculateTotal(order);

        assertEquals(77.5, total);
    }

    @Test
    void calculateTotal_paisNoRegistradoMontoMayor_ShippingFreeyTax15() {
        Order order = new Order("ORD-7", "Juan Neruda", "CAN", false);
        order.addItem(new OrderItem("Notepad", 3, 50)); 

        double total = service.calculateTotal(order);

        assertEquals(172.5, total);
    }

    
    @Test
    void calculateTotal_forPrioridadInternacional_ShippinhShouldBe25Tax15() {
        Order order = new Order("ORD-8", "Ana Perez", "ITA", true);
        order.addItem(new OrderItem("Oven", 1, 250));

        double total = service.calculateTotal(order);

        assertEquals(312.50, total);
    }

    //reto extra de paises sorpresa
    @Test
    void calculateTotal_forPaisSorpresaMexico_ShippinhShouldBeFreeTax16() {
        Order order = new Order("ORD-9", "Speedy Gonzalez", "MX", false);
        order.addItem(new OrderItem("Teddy Bear", 1,220));

        double total = service.calculateTotal(order);

        assertEquals(255.2, total);
    }
    @Test
    void calculateTotal_forPaisSorpresaArgentina_ShippinhShouldBe20Tax21() {
        Order order = new Order("ORD-10", "Box Bunny", "AR", false);
        order.addItem(new OrderItem("Shoe Laces", 4,23));

        double total = service.calculateTotal(order);

        assertEquals(131.32, total);
    }
    @Test
    void calculateTotal_forPaisSorpresaColombia_ShippinhShouldBeFreeTax19() {
        Order order = new Order("ORD-11", "Pato Lucas", "CO", false);
        order.addItem(new OrderItem("Pool", 1,400));

        double total = service.calculateTotal(order);

        assertEquals(476, total);
    }
}
