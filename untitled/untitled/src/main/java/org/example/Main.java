package org.example;

import java.util.ArrayList;



public class Main {
     static void main() {
        ArrayList<Shape> shapes  = new ArrayList<>();
        shapes.add(new Circle("red",5));
        shapes.add(new Rectangle(20,21,"Blue"));
        for(Shape Shape:shapes){
            Shape.draw();
            System.out.println("Area of shape is : "+Shape.getArea());
        }


    }
}
