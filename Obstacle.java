import java.awt.Graphics;

public abstract class Obstacle {
    public int x, y, width, height; 

    public abstract void draw(Graphics g);

    public void move() {
        y += 5; 
        if (y > 600) {
            y = -100;
            x = 150 + (int)(Math.random() * 450); 
        }
    }
}