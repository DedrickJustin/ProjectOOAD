package view;

import controller.*;
import model.*;

import java.util.ArrayList;
import java.util.Scanner;

public class MainView {

    static Scanner sc = new Scanner(System.in);

    static UserHandler userHandler = new UserHandler();
    static ProductHandler productHandler = new ProductHandler();
    static CartItemHandler cartHandler = new CartItemHandler();
    static PromoHandler promoHandler = new PromoHandler();
    static OrderHandler orderHandler = new OrderHandler();
    static DeliveryHandler deliveryHandler = new DeliveryHandler();

    public static void main(String[] args) {

        seedData();

        while (true) {
            System.out.println("=== JoymarKet ===");
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Password: ");
            String password = sc.nextLine();

            User user = userHandler.getUser(email, password);
            if (user == null) {
                System.out.println("Invalid credentials!\n");
                continue;
            }

            switch (user.getRole()) {
                case "CUSTOMER":
                    customerMenu((Customer) user);
                    break;
                case "ADMIN":
                    adminMenu();
                    break;
                case "COURIER":
                    courierMenu();
                    break;
            }
        }
    }

    // ================= CUSTOMER MENU =================
    static void customerMenu(Customer customer) {
        while (true) {
            System.out.println("\n=== CUSTOMER MENU ===");
            System.out.println("1. Top Up Balance");
            System.out.println("2. View Products");
            System.out.println("3. Add to Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Logout");
            System.out.print("Choose: ");
            int ch = sc.nextInt(); sc.nextLine();

            if (ch == 1) {
                System.out.print("Amount: ");
                double amt = sc.nextDouble(); sc.nextLine();
                if (amt >= 10000) {
                    customer.topUpBalance(amt);
                }
            }

            else if (ch == 2) {
                for (Product p : productHandler.getAllProducts()) {
                    System.out.println(
                        p.getIdProduct() + " | " +
                        p.getName() + " | Stock: " +
                        p.getStock()
                    );
                }
            }

            else if (ch == 3) {
                System.out.print("Product ID: ");
                String pid = sc.nextLine();
                Product p = productHandler.getProduct(pid);

                System.out.print("Qty: ");
                int qty = sc.nextInt(); sc.nextLine();

                if (p != null) {
                    cartHandler.createCartItem(
                        customer.getIdUser(),
                        p,
                        qty
                    );
                }
            }

            else if (ch == 4) {
                ArrayList<CartItem> cart =
                    cartHandler.getCartItems(customer.getIdUser());

                double total = 0;
                for (CartItem c : cart) {
                    Product p = productHandler.getProduct(c.getIdProduct());
                    total += p.getPrice() * c.getCount();
                }

                System.out.print("Promo Code (optional): ");
                String code = sc.nextLine();
                Promo promo = code.isEmpty() ? null : promoHandler.getPromo(code);

                orderHandler.checkout(customer, cart, promo, total);
                cartHandler.clearCart(customer.getIdUser());
            }

            else {
                break;
            }
        }
    }

    // ================= ADMIN MENU =================
    static void adminMenu() {
        while (true) {
            System.out.println("\n=== ADMIN MENU ===");
            System.out.println("1. Edit Product Stock");
            System.out.println("2. Assign Courier");
            System.out.println("3. Logout");
            System.out.print("Choose: ");
            int ch = sc.nextInt(); sc.nextLine();

            if (ch == 1) {
                System.out.print("Product ID: ");
                String pid = sc.nextLine();
                System.out.print("New Stock: ");
                int stock = sc.nextInt(); sc.nextLine();

                productHandler.editProductStock(pid, stock);
            }

            else if (ch == 2) {
                System.out.print("Order ID: ");
                String oid = sc.nextLine();
                System.out.print("Courier ID: ");
                String cid = sc.nextLine();

                deliveryHandler.assignCourier(oid, cid);
            }

            else {
                break;
            }
        }
    }

    // ================= COURIER MENU =================
    static void courierMenu() {
        while (true) {
            System.out.println("\n=== COURIER MENU ===");
            System.out.println("1. Update Delivery Status");
            System.out.println("2. Logout");
            System.out.print("Choose: ");
            int ch = sc.nextInt(); sc.nextLine();

            if (ch == 1) {
                System.out.print("Order ID: ");
                String oid = sc.nextLine();
                System.out.print("Status: ");
                String status = sc.nextLine();

                deliveryHandler.editDeliveryStatus(oid, status);
            } else {
                break;
            }
        }
    }

    // ================= DUMMY DATA =================
    static void seedData() {
        Customer c = new Customer("USR1", "Alice", "alice@gmail.com",
                "123456", "08123456789", "Jakarta", 0);

        Admin a = new Admin("USR2", "Bob", "admin@gmail.com",
                "123456", "08123456780", "Office", "081111111");

        Courier r = new Courier("USR3", "Courier", "courier@gmail.com",
                "123456", "0811111111", "Depo", "Motor", "B1234XYZ");

        userHandler.addUser(c);
        userHandler.addUser(a);
        userHandler.addUser(r);

        productHandler.addProduct(
            new Product("PRD1", "Chicken", 50000, 10, "Meat")
        );

        promoHandler.addPromo(
            new Promo("PRM1", "DISCOUNT10", "Promo 10%", 10)
        );
    }
}
