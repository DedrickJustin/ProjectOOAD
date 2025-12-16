package model;

public class OrderDetail {
    private String idOrder;
    private String idProduct;
    private int qty;

    public OrderDetail(String idOrder, String idProduct, int qty) {
        this.idOrder = idOrder;
        this.idProduct = idProduct;
        this.qty = qty;
    }
}
