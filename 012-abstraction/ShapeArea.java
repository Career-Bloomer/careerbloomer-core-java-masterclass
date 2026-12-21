public class ShapeArea {
    static abstract class Shape {
        abstract int area();
    }

    static class Rectangle extends Shape {
        @Override
        int area() { return 4 * 6; }
    }

    static class Square extends Shape {
        @Override
        int area() { return 5 * 5; }
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Rectangle(), new Square()};
        for (Shape shape : shapes) {
            System.out.println(shape.area());
        }
    }
}
