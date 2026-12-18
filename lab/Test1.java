public class Test1 {

    public static void main(String[] args) {
        Shape c1 = new Circles(true, "red", 4);
        double area = c1.calculateArea();
        System.out.println(area);
    }
}

class Shape {
    private boolean isFilled;
    private String color;

    public Shape(boolean isFilled, String color) {

        this.isFilled = isFilled;
        this.color = color;
    }

    public double calculateArea() {
        return 1;
    }
}

class Reactange extends Shape {
    private int width;
    private int height;

    public Reactange(boolean isFilled, String color, int width, int height) {
        super(isFilled, color);
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        double area = width * height;
        return area;
    }

}

class Circles extends Shape {

    private int radious;

    public Circles(boolean isFilled, String color, int radious) {
        super(isFilled, color);
        this.radious = radious;
    }

    @Override
    public double calculateArea() {
        double area = Math.PI * radious * radious;
        return area;
    }

}