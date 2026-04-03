package Problem5;

class Triangle extends Shape {
    private double A, B, C;

    public Triangle(String color, double A, double B, double C) {
        super(color);
        this.A = A;
        this.B = B;
        this.C = C;
    }

    @Override
    public double getArea() {
        double s = getPerimeter() / 2;
        return Math.sqrt(s * (s - A) * (s - B) * (s - C));
    }

    @Override
    public double getPerimeter() {
        return A + B + C;
    }
}