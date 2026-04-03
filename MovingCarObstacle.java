import java.awt.Color;
import java.awt.Graphics;

public class MovingCarObstacle extends Obstacle {
    public MovingCarObstacle(int x, int y) {
        this.x = x; this.y = y; this.width = 40; this.height = 70;
    }
    @Override
    public void draw(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(x, y, width, height);
    }
    @Override
    public void move() {
        y += 7; 
        if (y > 600) {
            y = -150;
            x = 150 + (int)(Math.random() * 450);
        }
    }
}