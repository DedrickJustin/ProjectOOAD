package controller;

import model.*;
import java.util.ArrayList;
import java.util.Date;

public class OrderHandler {
    private ArrayList<OrderHeader> orders = new ArrayList<>();

    public void checkout(Customer customer,
                         ArrayList<CartItem> cart,
                         Promo promo,
                         double total) {

        if (customer.getBalance() < total) {
            System.out.println("Insufficient balance!");
            return;
        }

        if (promo != null) {
            total -= total * (promo.getDiscountPercentage() / 100);
        }

        customer.topUpBalance(-total);

        OrderHeader order = new OrderHeader(
                "ORD" + (orders.size() + 1),
                customer.getIdUser(),
                promo != null ? promo.getIdPromo() : null,
                "PAID",
                new Date(),
                total
        );

        orders.add(order);
        System.out.println("Checkout successful!");
    }

    public ArrayList<OrderHeader> getAllOrders() {
        return orders;
    }
}
