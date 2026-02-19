package org.example;

public abstract class Shape implements Drawable {
    protected String color;

    public Shape(String colour){
        color = colour;
    }
    public String getColor(){
        return this.color;
    }
    public abstract double getArea();
}

