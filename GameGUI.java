import java.awt.*;
import javax.swing.*;

public class GameGUI extends JFrame{
    
    public GameGUI(User user){
        setTitle("GAME DASHBOARD");
        setSize(400,300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3,1 ));
        JLabel welcome = new JLabel("Selamat Datang, " + user.getNama(), JLabel.CENTER);
        JLabel umur = new JLabel("Umur:, " + user.getUmur(), JLabel.CENTER);
        JButton btnExit = new JButton("KELUAR");

        btnExit.addActionListener(e -> System.exit(0));

        panel.add(welcome);
        panel.add(umur);
        panel.add(btnExit);

        add(panel);
        setVisible(true);
    }
    
}
