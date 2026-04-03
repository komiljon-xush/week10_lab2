package Problem5;

public class ShapeDemo {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle("Red", 5.0),
                new Circle("Blue", 3.0),
                new Rectangle("Green", 4.0, 6.0),
                new Rectangle("Yellow", 2.0, 8.0),
                new Triangle("White", 3.0, 4.0, 5.0),
                new Triangle("Black", 5.0, 12.0, 13.0)
        };

        double totalArea = 0;
        for (Shape s : shapes) {
            s.displayInfo();
            totalArea += s.getArea();
        }

        Shape largest = findLargest(shapes);
        System.out.println("\nShape with the largest area:");
        largest.displayInfo();

        System.out.printf("Total combined area: %.2f%n", totalArea);
    }

    public static Shape findLargest(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) return null;
        Shape largest = shapes[0];
        for (int i = 1; i < shapes.length; i++) {
            if (shapes[i].getArea() > largest.getArea()) {
                largest = shapes[i];
            }
        }
        return largest;
    }
}