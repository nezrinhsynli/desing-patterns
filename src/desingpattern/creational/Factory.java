package desingpattern.creational;

public class Factory {
}

interface Shape {
    void draw();
}

class Circle implements Shape {

    @Override
    public void draw() {
        System.out.println("Circle");
    }
}

class Square implements Shape {

    @Override
    public void draw() {
        System.out.println("Square");
    }
}

class ShapeFactory {
    public Shape getShape(String shapeType) {
        if (shapeType.equals("Circle")) {
            return new Circle();
        }
        if (shapeType.equals("Square")) {
            return new Square();
        }
        return null;
    }
}

class Main {
    public static void main(String[] args) {
        ShapeFactory shapeFactory = new ShapeFactory();
        shapeFactory.getShape("Circle").draw();
        shapeFactory.getShape("Square").draw();
    }
}
