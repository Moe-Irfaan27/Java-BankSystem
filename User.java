package model;

public class User {

    private String username;
    private String password;
    private String fullName;
    private double balance;

    public User(String username, String password, String fullName, double balance) {
        this.username = username.trim();
        this.password = password.trim();
        this.fullName = fullName.trim();
        this.balance = balance;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getFullName() { return fullName; }
    public double getBalance() { return balance; }

    public void setBalance(double balance) { this.balance = balance; }

    @Override
    public String toString() {
        return username + "," + password + "," + fullName + "," + balance;
    }
}