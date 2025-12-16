package model;

import java.util.Date;

public class OrderHeader {
    private String idOrder;
    private String idCustomer;
    private String idPromo;
    private String status;
    private Date orderedAt;
    private double totalAmount;

    public OrderHeader(String idOrder, String idCustomer, String idPromo,
                       String status, Date orderedAt, double totalAmount) {
        this.idOrder = idOrder;
        this.idCustomer = idCustomer;
        this.idPromo = idPromo;
        this.status = status;
        this.orderedAt = orderedAt;
        this.totalAmount = totalAmount;
    }
}
