package edu.isi.cleancode;

import edu.isi.cleancode.model.Order;
import edu.isi.cleancode.model.OrderItem;
import edu.isi.cleancode.service.OrderService;
import edu.isi.cleancode.validation.OrderValidator;

import java.util.List;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        List<Order> orders = new ArrayList<>();

        Order order = new Order("ORD-1001", "Ada Lovelace", "HN", false);
        order.addItem(new OrderItem("LAP-001", 1, 2500.00));
        order.addItem(new OrderItem("MOU-002", 2, 80.00));
        orders.add(order);

        Order order1 = new Order("ORD-1001", "Luna Lunera", "CAN", true);
        order1.addItem(new OrderItem("LAP-001", 2, 50.00));
        orders.add(order1);

        OrderValidator validator = new OrderValidator();
        OrderService service = new OrderService();
        for (Order o : orders) {
            if (!validator.isValid(o, orders)) {
                System.out.println("Invalid order\n *************************************************************\n");
                continue;
            }
            String summary = service.generateSummary(o);
            System.out.println(summary+"\n*************************************************************\n");
        }
        
    }
}
