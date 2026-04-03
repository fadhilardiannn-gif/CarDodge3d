import java.awt.Color;
import java.awt.Graphics;

public class BarrierObstacle extends Obstacle {
    public BarrierObstacle(int x, int y) {
        this.x = x; this.y = y; this.width = 60; this.height = 40;
    }
    @Override
    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(x, y, width, height);
    }
}