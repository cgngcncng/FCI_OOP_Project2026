package project;

import java.util.ArrayList;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        ArrayList<Drawable> shapes = ShapeReader.read("input.txt");
        
        SumWriter.write("sumAreas.txt", shapes);

        JFrame frame = new JFrame("Shapes Window");
        frame.setSize(900, 400);
       
        JPanel container = new JPanel();
        container.setLayout(null); 

        int x = 20;
        for (Drawable d : shapes) {
            ShapePanel p = new ShapePanel(d);
            p.setBounds(x, 80, 200, 200);
            container.add(p);
            x += 220; 
        }

       
        container.setPreferredSize(new java.awt.Dimension(x, 300));

       
        JScrollPane scroll = new JScrollPane(container);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);

        frame.add(scroll);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
