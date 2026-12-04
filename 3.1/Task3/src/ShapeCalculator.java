public class ShapeCalculator {
    public static void main(String[] args) {
        Shape[] shapes= {new Circle(5.0, "red"),
                new Rectangle(4.0, 6.0, "blue"),
                new Triangle(3.0, 8.0, "yellow")};

        System.out.println("Shape Calculator\n");

        for (Shape shape : shapes) {
            System.out.println(shape);
        }
    }
}
