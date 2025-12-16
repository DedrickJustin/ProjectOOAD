package controller;

import model.Product;
import java.util.ArrayList;

public class ProductHandler {
    private ArrayList<Product> products = new ArrayList<>();

    public Product getProduct(String idProduct) {
        for (Product p : products) {
            if (p.getIdProduct().equals(idProduct)) {
                return p;
            }
        }
        return null;
    }

    public ArrayList<Product> getAllProducts() {
        return products;
    }

    public void editProductStock(String idProduct, int stock) {
        if (stock < 0) {
            System.out.println("Stock cannot be negative!");
            return;
        }

        Product p = getProduct(idProduct);
        if (p != null) {
            p.editStock(stock);
            System.out.println("Stock updated!");
        }
    }

    public void addProduct(Product product) {
        products.add(product);
    }
}
