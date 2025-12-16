package controller;

import model.User;
import java.util.ArrayList;

public class UserHandler {
    private ArrayList<User> users = new ArrayList<>();

    public User getUser(String email, String password) {
        for (User u : users) {
            if (u.getEmail().equals(email) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    public void editProfile(User user, String fullName, String email,
                            String password, String phone, String address) {
        if (fullName.isEmpty() || email.isEmpty() || phone.isEmpty() || address.isEmpty()) {
            System.out.println("All fields must be filled!");
            return;
        }

        if (!email.endsWith("@gmail.com")) {
            System.out.println("Email must end with @gmail.com");
            return;
        }

        if (phone.length() < 10 || phone.length() > 13) {
            System.out.println("Phone must be 10–13 digits");
            return;
        }

        user.editProfile(fullName, email, password, phone, address);
        System.out.println("Profile updated!");
    }

    public void addUser(User user) {
        users.add(user);
    }
}
