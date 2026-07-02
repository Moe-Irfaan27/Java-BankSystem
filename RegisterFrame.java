package ui;

import service.BankService;
import model.User;

import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {

    public RegisterFrame() {

        setTitle("Register");
        setSize(400,300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5,2,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JTextField username = new JTextField();
        JTextField fullname = new JTextField();
        JPasswordField password = new JPasswordField();

        panel.add(new JLabel("Username:"));
        panel.add(username);

        panel.add(new JLabel("Full Name:"));
        panel.add(fullname);

        panel.add(new JLabel("Password:"));
        panel.add(password);

        JButton register = new JButton("Register");
        panel.add(register);

        add(panel);

        register.addActionListener(e -> {

            BankService service = new BankService();

            User user = new User(
                    username.getText(),
                    new String(password.getPassword()),
                    fullname.getText(),
                    0.0
            );

            if (service.register(user)) {
                JOptionPane.showMessageDialog(this,"Registered Successfully!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,"Username already exists!");
            }
        });

        setVisible(true);
    }
}