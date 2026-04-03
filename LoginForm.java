import java.awt.*;
import javax.swing.*;

public class LoginForm extends JFrame {
    public LoginForm(UserManager um, FileHandler fh) {
        setTitle("Login");
        setSize(300, 250);
        setLayout(new GridLayout(4, 1));

        JTextField emailField = new JTextField();
        JPasswordField passField = new JPasswordField();
        JButton loginBtn = new JButton("Login");

        loginBtn.addActionListener(e -> {
            User u = um.findUser(emailField.getText(), new String(passField.getPassword()));
            if (u != null) {
                new GameMobil3DUltimate(u).startGame();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Login Gagal!");
            }
        });

        add(new JLabel("Email:")); add(emailField);
        add(new JLabel("Password:")); add(passField);
        add(loginBtn);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}