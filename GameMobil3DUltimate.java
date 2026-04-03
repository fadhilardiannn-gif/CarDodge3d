import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class GameMobil3DUltimate extends JPanel implements ActionListener, KeyListener {
    private final Timer waktu = new Timer(16, this);
    private int mobilX = 370; 
    private final int mobilY = 450, mobillebarre = 40, mobiltinggie = 70;
    private final ArrayList<Obstacle> obstacles = new ArrayList<>();
    private final User user;
    private int skoranjay = 0;

    public GameMobil3DUltimate(User user) {
        this.user = user;
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.DARK_GRAY);
        setFocusable(true);
        addKeyListener(this);

        obstacles.add(new ConeObstacle(400, 0));
        obstacles.add(new BarrierObstacle(200, -200));
        obstacles.add(new MovingCarObstacle(600, -400));
    }

    public void startGame() {
        JFrame frame = new JFrame("Car Dodge 3D - " + user.getNama());
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.add(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        waktu.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.GRAY);
        g.fillRect(150, 0, 500, 600);
        
        g.setColor(Color.BLUE);
        g.fillRect(mobilX, mobilY, mobillebarre, mobiltinggie);

        for (Obstacle o : obstacles) o.draw(g);
        
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Player: " + user.getNama() + " | Skor: " + skoranjay, 20, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for (Obstacle o : obstacles) {
            o.move();
            if (new Rectangle(mobilX, mobilY, mobillebarre, mobiltinggie)
                .intersects(new Rectangle(o.x, o.y, o.width, o.height))) {
                waktu.stop();
                JOptionPane.showMessageDialog(this, "GAME OVER! Skor: " + skoranjay);
                ((JFrame) SwingUtilities.getWindowAncestor(this)).dispose();
            }
        }
        skoranjay++;
        repaint();
    }

    @Override public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT && mobilX > 150) mobilX -= 15;
        if (e.getKeyCode() == KeyEvent.VK_RIGHT && mobilX < 650 - mobillebarre) mobilX += 15;
    }
    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}