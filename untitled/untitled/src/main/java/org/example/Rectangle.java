package org.example;

public class Rectangle extends Shape{
    private int width;
    private int height;

    public Rectangle(int wid,int tall,String colour){
        super(colour);
        width = wid;
        height = tall;

    }

    public int getWidth() {
        return width;
    }
    public int getHeight(){
        return height;
    }

    @Override
    public double getArea() {
        return height*width;
    }

    @Override
    public void draw() {
        System.out.println("printing a " +this.getColor()+" rectangle");

    }
}
