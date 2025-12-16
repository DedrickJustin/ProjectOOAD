package model;

public class Product {
    private String idProduct;
    private String name;
    private double price;
    private int stock;
    private String category;

    public Product(String idProduct, String name, double price, int stock, String category) {
        this.setIdProduct(idProduct);
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    public int getStock() { return stock; }

    public void editStock(int stock) {
        this.stock = stock;
    }

	public String getIdProduct() {
		return idProduct;
	}

	public void setIdProduct(String idProduct) {
		this.idProduct = idProduct;
	}

	public String getName() {
		// TODO Auto-generated method stub
		return null;
	}

	public int getPrice() {
		// TODO Auto-generated method stub
		return 0;
	}
}
