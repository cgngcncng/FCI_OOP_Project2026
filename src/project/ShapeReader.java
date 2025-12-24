package project;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class ShapeReader {

    public static ArrayList<Drawable> read(String filename) {

        ArrayList<Drawable> list = new ArrayList<>();

        try (Scanner sc = new Scanner(new File(filename))) {
            int n = sc.nextInt();
            if (n>=2) {
            for (int i = 0; i < n; i++) {

                String type = sc.next().toLowerCase();
                double value = sc.nextDouble();

                if (value <= 0) {
                    System.out.println("Invalid value, skipping: " + type + " " + value);
                    continue;
                }

                switch (type) {
                    case "circle":
                        list.add(new Circle(value));
                        break;

                    case "cube":
                        list.add(new Cube(value));
                        break;
                    default:
                        System.out.println("Unknown shape: " + type);
                }
            }
            }
            else System.out.println("Size mest be grater than 2");

        } catch (Exception e) {
            System.out.println("File error: " + e.getMessage());
        }

        return list;
    }
}

