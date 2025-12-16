package model;

public class CartItem {
    private String idCustomer;
    private String idProduct;
    private int count;

    public CartItem(String idCustomer, String idProduct, int count) {
        this.setIdCustomer(idCustomer);
        this.setIdProduct(idProduct);
        this.count = count;
    }

    public void editCount(int count) {
        this.count = count;
    }

	public String getIdProduct() {
		return idProduct;
	}

	public void setIdProduct(String idProduct) {
		this.idProduct = idProduct;
	}

	public String getIdCustomer() {
		return idCustomer;
	}

	public void setIdCustomer(String idCustomer) {
		this.idCustomer = idCustomer;
	}

	public int getCount() {
		// TODO Auto-generated method stub
		return 0;
	}
}
