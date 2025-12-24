package project;

import java.awt.*;

import javax.swing.JComponent;

public class Cube extends ThreeDShape {

    private double side;

    public Cube(double side) {
        if (side <= 0) throw new IllegalArgumentException("Side must be positive");
        this.side = side;
    }

    @Override
    public double getArea() {
        return 6 * side * side;
    }

    @Override
    public double getPerimeter() {
        return 12 * side;
    }

    @Override
    public double getVolume() {
        return side * side * side;
    }

    @Override
    public void draw(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setStroke(new BasicStroke(4));
        g2.setColor(Color.BLACK);

        int s = 80;     
        int x = 40;
        int y = 40;
        int shift = 25; 
        
        g2.drawRect(x, y, s, s);

        
        g2.drawRect(x + shift, y - shift, s, s);

        
        g2.drawLine(x, y,               x + shift, y - shift);
        g2.drawLine(x + s, y,           x + s + shift, y - shift);
        g2.drawLine(x, y + s,           x + shift, y + s - shift);
        g2.drawLine(x + s, y + s,       x + s + shift, y + s - shift);
    }



  
}

