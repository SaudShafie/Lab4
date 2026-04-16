package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Circle class:

        Circle circle=new Circle(4);
        System.out.printf("circle Area is: %.2f",circle.calculateArea());
        System.out.printf("\ncircle Circumference is: %.2f",circle.calculateCircumference());
        circle.setRadius(3);
        System.out.println(circle.getRadius());

        //Rectangle class:

        Rectangle rectangle=new Rectangle(2,4);
        System.out.printf("Rectangle Area is: %.2f",rectangle.calculateArea());
        System.out.printf("\nRectangle Perimeter  is: %.2f",rectangle.calculateCircumference());
        rectangle.setHeight(6);
        rectangle.setWidth(7);
        System.out.println("\n"+rectangle.getHeight()+" "+rectangle.getWidth());

        //Triangle

        Triangle triangle=new Triangle(8,7);
        System.out.printf("Triangle Area is: %.2f",triangle.calculateArea());
        System.out.printf("\nTriangle Perimeter  is: %.2f",triangle.calculateCircumference());
        triangle.setHeight(6);
        triangle.setBase(7);
        System.out.println("\n"+triangle.getHeight()+" "+triangle.getBase());



    }
}