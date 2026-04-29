public class Triangle implements Shape {
    private Point A, B, C;

    public Triangle(Point A, Point B, Point C) {
        this.A = A;
        this.B = B;
        this.C = C;
    }

    // Hàm tính độ dài 2 điểm
    private double side(Point p1, Point p2) {
        return p1.distance(p2);
    }

    @Override
    public double perimeter() {
        double ab = side(A, B);
        double bc = side(B, C);
        double ca = side(C, A);
        return ab + bc + ca;
    }

    @Override
    public double area() {
        // Công thức Heron
        double ab = side(A, B);
        double bc = side(B, C);
        double ca = side(C, A);
        double p = (ab + bc + ca) / 2;

        return Math.sqrt(p * (p - ab) * (p - bc) * (p - ca));
    }

    @Override
    public double distance(Shape other) {
        return 0; // có thể mở rộng sau
    }

    @Override
    public void move(double dx, double dy) {
        A.move(dx, dy);
        B.move(dx, dy);
        C.move(dx, dy);
    }

    public Point getA() {
        return A;
    }

    public void setA(Point a) {
        A = a;
    }

    public Point getB() {
        return B;
    }

    public void setB(Point b) {
        B = b;
    }

    public Point getC() {
        return C;
    }

    public void setC(Point c) {
        C = c;
    }

    @Override
    public void rotate(double angle) {
        A.rotate(angle);
        B.rotate(angle);
        C.rotate(angle);
    }

    @Override
    public void zoom(double factor) {
        A.zoom(factor);
        B.zoom(factor);
        C.zoom(factor);
    }

    @Override
    public String toString() {
        return "Triangle: " + A + ", " + B + ", " + C;
    }

    @Override
    public double distanceToPoint(Point p) {
        return Math.min(
                A.distance(p),
                Math.min(B.distance(p), C.distance(p))
        );
    }
    @Override
    public Point getCenter() {
        return new Point(
                (A.getX() + B.getX() + C.getX()) / 3,
                (A.getY() + B.getY() + C.getY()) / 3
        );
    }
}