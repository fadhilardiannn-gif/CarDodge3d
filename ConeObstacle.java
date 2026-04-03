import java.awt.Color;
import java.awt.Graphics;

public class ConeObstacle extends Obstacle {
    public ConeObstacle(int x, int y) {
        this.x = x; this.y = y; this.width = 30; this.height = 30;
    }
    @Override
    public void draw(Graphics g) {
        g.setColor(Color.ORANGE);
        g.fillPolygon(new int[]{x, x+15, x+30}, new int[]{y+30, y, y+30}, 3);
    }
}