package oop.iub.g14pastryshop.user;


public class Cashier extends User {
    public Cashier(String username) {
        super(username, "CASHIER");
    }

    public Cashier(String username, String role) {
        super(username, role);
    }
}
