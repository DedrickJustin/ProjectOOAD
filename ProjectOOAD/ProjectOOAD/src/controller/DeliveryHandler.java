package controller;

import model.Delivery;
import java.util.ArrayList;

public class DeliveryHandler {
    private ArrayList<Delivery> deliveries = new ArrayList<>();

    public void assignCourier(String idOrder, String idCourier) {
        deliveries.add(new Delivery(idOrder, idCourier, "Pending"));
        System.out.println("Courier assigned!");
    }

    public void editDeliveryStatus(String idOrder, String status) {
        for (Delivery d : deliveries) {
            if (d.getIdOrder().equals(idOrder)) {
                d.editStatus(status);
                System.out.println("Delivery status updated!");
                return;
            }
        }
    }
}
