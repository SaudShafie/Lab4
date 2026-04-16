package org.example;

public class Triangle extends Shape{
    private double height;
    private double base;

    public Triangle(double height, double base) {
        this.height = height;
        this.base = base;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    @Override
    public double calculateArea() {
        //Assuming that the triangle
        return 0.5*base*height;
    }

    @Override
    public double calculateCircumference() {

        //Assuming that the triangle have three equal sides
        return (base+base+base);
    }
}
