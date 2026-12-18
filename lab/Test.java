// package lab;

import java.util.Date;

class GeomertricObject {
    private String color;
    private Date dateCreated;

    public GeomertricObject() {
        color = "red";
        dateCreated = new Date();
    }

    public GeomertricObject(String color) {
        this.color = color;
        dateCreated = new Date();
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void displayInfo() {
        System.out.println("Color " + color);
        System.out.println("CreateAt " + dateCreated);
    }

}

class Circle extends GeomertricObject {
    int radius;

    Circle() {
        super();
        radius = 3;
    }

    Circle(String color, int radius) {
        super(color);
        this.radius = radius;
    }

    double getArea() {
        double area = Math.PI * radius * radius;
        return area;
    }

    double getCircumferance() {
        double circumeference = 2 * Math.PI * radius;
        return circumeference;
    }

    double getDiameter() {
        double dimaeter = 2 * radius;
        return dimaeter;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("and this s from the Circle class");
    }

}

class Rectangle extends GeomertricObject {

    int width;
    int height;

    public Rectangle() {
        super();
        width = 10;
        height = 4;
    }

    public Rectangle(String color, int width, int height) {
        super(color);
        this.width = width;
        this.height = height;
    }

    public int getArea() {
        int area = width * height;
        return area;
    }

    public int getParameter() {
        int paramets = (2 * width) + (2 * height);
        return paramets;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("this is from the Rectangle class");
    }
}

public class Test {

    public static void main(String[] args) {

        System.out.println("****************************");
        GeomertricObject geomertricObject = new GeomertricObject();
        geomertricObject.displayInfo();
        geomertricObject.getColor();
        geomertricObject.setColor("green");
        geomertricObject.displayInfo();
        System.out.println("****************************");

        System.out.println();

        System.out.println("****************************");
        Circle circle1 = new Circle();
        double areaOfcircle1 = circle1.getArea();
        System.out.println(areaOfcircle1);
        circle1.displayInfo();
        System.out.println("****************************");

        System.out.println();

        System.out.println("****************************");
        Rectangle rectangle1 = new Rectangle("blue", 4, 6);
        rectangle1.displayInfo();
        int areaOfreacngle1 = rectangle1.getArea();
        System.out.println(areaOfreacngle1);
        System.out.println("*******************************");

    }
}