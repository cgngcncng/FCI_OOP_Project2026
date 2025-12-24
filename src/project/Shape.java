package project;

import java.util.Date;

public abstract class Shape implements Drawable {

    private Date dateCreated;
    private String color;

    public Shape() {
        dateCreated = new Date();
        color = "Black";
    }

    public Shape(String color) {
        this.color = color;
        dateCreated = new Date();
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String c) {
        color = c;
    }

    public abstract double getPerimeter();
}
