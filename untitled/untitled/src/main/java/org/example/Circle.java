package org.example;

public class Circle extends Shape {

    private double radius;

    public Circle(String colour,double rad){
        super(colour);
        radius = rad;

    }

    @Override
    public double getArea() {
        return 3.14*radius*radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a "+ this.getColor() +" circle");
    }
}
