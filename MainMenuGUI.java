import java.awt.*;
import javax.swing.*;

public class MainMenuGUI extends JFrame {
    public MainMenuGUI() {
        UserManager um = new UserManager();
        FileHandler fh = new FileHandler("users.dat");
        um.setDaftarUser(fh.loadUsers());
        AuthService auth = new AuthService(um, fh);

        setTitle("Game Menu");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 1));

        JButton btnL = new JButton("LOGIN");
        JButton btnR = new JButton("REGISTER");

        btnL.addActionListener(e -> new LoginForm(um, fh));
        btnR.addActionListener(e -> new RegisterForm(um, fh, auth));

        add(new JLabel("CAR DODGE 3D", JLabel.CENTER));
        add(btnL); add(btnR);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainMenuGUI::new);
    }
}