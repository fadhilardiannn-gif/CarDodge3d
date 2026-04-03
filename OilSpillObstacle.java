import java.awt.*;

public class OilSpillObstacle extends Obstacle {
    public OilSpillObstacle(int x, int y) { this.x = x; this.y = y; this.width = 50; this.height = 20; }
    @Override public void draw(Graphics g) { g.setColor(Color.black); g.fillOval(x, y, width, height); }
    @Override public void move() { x -= 5; if(x<0) x=800; }
}