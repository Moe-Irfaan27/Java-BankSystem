package ui;

import model.User;
import service.BankService;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private User user;
    private JLabel balanceLabel;
    private BankService service = new BankService();

    public DashboardFrame(User user) {
        this.user = user;

        setTitle("Dashboard - " + user.getFullName());
        setSize(500,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(8,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JLabel welcome = new JLabel("Welcome, " + user.getFullName());
        balanceLabel = new JLabel("Balance: R" + user.getBalance());

        JButton deposit = new JButton("Deposit");
        JButton withdraw = new JButton("Withdraw");
        JButton loan = new JButton("Apply Loan");
        JButton credit = new JButton("Apply Credit Card");
        JButton logout = new JButton("Logout");

        panel.add(welcome);
        panel.add(balanceLabel);
        panel.add(deposit);
        panel.add(withdraw);
        panel.add(loan);
        panel.add(credit);
        panel.add(logout);

        add(panel);

        deposit.addActionListener(e -> deposit());
        withdraw.addActionListener(e -> withdraw());
        loan.addActionListener(e -> applyLoan());
        credit.addActionListener(e -> applyCredit());
        logout.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        setVisible(true);
    }

    private void deposit() {
        String input = JOptionPane.showInputDialog("Enter amount (ZAR):");
        double amount = Double.parseDouble(input);
        user.setBalance(user.getBalance() + amount);
        service.updateUser(user);
        balanceLabel.setText("Balance: R" + user.getBalance());
    }

    private void withdraw() {
        String input = JOptionPane.showInputDialog("Enter amount (ZAR):");
        double amount = Double.parseDouble(input);

        if (amount <= user.getBalance()) {
            user.setBalance(user.getBalance() - amount);
            service.updateUser(user);
            balanceLabel.setText("Balance: R" + user.getBalance());
        } else {
            JOptionPane.showMessageDialog(this,"Insufficient funds");
        }
    }

    private void applyLoan() {
        String input = JOptionPane.showInputDialog("Loan Amount (ZAR):");
        service.applyLoan(user.getUsername(), Double.parseDouble(input));
        JOptionPane.showMessageDialog(this,"Loan Application Submitted");
    }

    private void applyCredit() {
        String[] options = {"Gold","Platinum","Black"};
        String type = (String) JOptionPane.showInputDialog(
                this,"Select Card Type","Credit Card",
                JOptionPane.PLAIN_MESSAGE,null,options,options[0]);

        service.applyCreditCard(user.getUsername(), type);
        JOptionPane.showMessageDialog(this,"Credit Card Application Submitted");
    }
}