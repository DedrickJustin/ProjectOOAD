package controller;

import model.CartItem;
import model.Product;
import java.util.ArrayList;

public class CartItemHandler {
    private ArrayList<CartItem> cartItems = new ArrayList<>();

    public void createCartItem(String idCustomer, Product product, int count) {
        if (count < 1 || count > product.getStock()) {
            System.out.println("Invalid item count!");
            return;
        }

        cartItems.add(new CartItem(idCustomer, product.getIdProduct(), count));
        System.out.println("Product added to cart");
    }

    public void editCartItem(String idCustomer, Product product, int count) {
        if (count < 1 || count > product.getStock()) {
            System.out.println("Invalid item count!");
            return;
        }

        for (CartItem c : cartItems) {
            if (c.getIdCustomer().equals(idCustomer) && c.getIdProduct().equals(product.getIdProduct())) {
                c.editCount(count);
                System.out.println("Cart updated!");
                return;
            }
        }
    }

    public ArrayList<CartItem> getCartItems(String idCustomer) {
        ArrayList<CartItem> result = new ArrayList<>();
        for (CartItem c : cartItems) {
            if (c.getIdCustomer().equals(idCustomer)) {
                result.add(c);
            }
        }
        return result;
    }

    public void clearCart(String idCustomer) {
        cartItems.removeIf(c -> c.getIdCustomer().equals(idCustomer));
    }
}
