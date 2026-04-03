import java.awt.*;
import javax.swing.*;

public class RegisterForm extends JFrame {
    public RegisterForm(UserManager um, FileHandler fh, AuthService auth) {
        setTitle("Register");
        setSize(300, 350);
        setLayout(new GridLayout(6, 1));

        JTextField nameF = new JTextField();
        JTextField ageF = new JTextField();
        JTextField emailF = new JTextField();
        JPasswordField passF = new JPasswordField();
        JButton regBtn = new JButton("Daftar");

        regBtn.addActionListener(e -> {
            try {
                if (auth.register(nameF.getText(), Integer.parseInt(ageF.getText()), emailF.getText(), new String(passF.getPassword()))) {
                    JOptionPane.showMessageDialog(this, "Berhasil!");
                    dispose();
                    new LoginForm(um, fh);
                } else {
                    JOptionPane.showMessageDialog(this, "Gagal!");
                }
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Input Error!"); }
        });

        add(new JLabel("Nama:")); add(nameF);
        add(new JLabel("Umur:")); add(ageF);
        add(new JLabel("Email:")); add(emailF);
        add(new JLabel("Password:")); add(passF);
        add(regBtn);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}