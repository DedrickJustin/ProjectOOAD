package model;

public class Delivery {
    private String idOrder;
    private String idCourier;
    private String status;

    public Delivery(String idOrder, String idCourier, String status) {
        this.setIdOrder(idOrder);
        this.idCourier = idCourier;
        this.status = status;
    }

    public void editStatus(String status) {
        this.status = status;
    }

	public String getIdOrder() {
		return idOrder;
	}

	public void setIdOrder(String idOrder) {
		this.idOrder = idOrder;
	}
}
