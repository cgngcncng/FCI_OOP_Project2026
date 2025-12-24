package project;

import javax.swing.*;
import java.awt.*;

public class ShapePanel extends JPanel {

    private Drawable shape;

    public ShapePanel(Drawable s) {
        shape = s;
        setBackground(Color.WHITE);
    }
   

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        shape.draw(g);
    }
}
