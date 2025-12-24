package project;

import java.io.PrintWriter;
import java.util.ArrayList;

public class SumWriter {

    public static void write(String filename, ArrayList<Drawable> list) {

        double sum = 0;
        for (Drawable d : list) {
            sum += d.getArea();
        }

        try (PrintWriter pw = new PrintWriter(filename)) {
            pw.println("Sum of Areas = " + sum);
        } catch (Exception e) {
            System.out.println("Write Error: " + e.getMessage());
        }
    }
}
