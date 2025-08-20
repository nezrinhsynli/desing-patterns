package solid;

public class OpenClosed {
}

//Bad example
class Shape {
    String type;
}


class AreaCalculator {

    public double calculateArea1(Shape shape) {
        if (shape.type.equals("Circle")) {
            return 3.14 * 5 * 5;
        } else if (shape.type.equals("Rectangle")) {
            return 10 * 5;
        } else if (shape.type.equals("Triangle")) {
            return 4 * 5;
        } else {
            return 0;
        }
    }
}

//Good Example
interface Shape1 {
    double area();
}


class Circle implements Shape1 {
    private double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle implements Shape1 {
    private double with;
    private double height;

    public Rectangle(double with, double height) {
        this.with = with;
        this.height = height;
    }

    public double getWith() {
        return with;
    }

    public void setWith(double with) {
        this.with = with;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public double area() {
        return with * height;
    }
}

class AreaCalculate1{
    private double calculateArea(Shape1 shape1){
        return shape1.area();
    }
}

