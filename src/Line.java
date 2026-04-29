public class Line implements Shape {
    private Point A, B;

    public Line(Point A, Point B) {
        this.A = A;
        this.B = B;
    }

    public double length() {
        return A.distance(B);
    }

    @Override
    public double area() {
        return 0;
    }

    @Override
    public double perimeter() {
        return length();
    }

    @Override
    public double distance(Shape other) {
        return 0; // nâng cao
    }

    @Override
    public void move(double dx, double dy) {
        A.move(dx, dy);
        B.move(dx, dy);
    }

    @Override
    public void rotate(double angle) {
        A.rotate(angle);
        B.rotate(angle);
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

    @Override
    public void zoom(double factor) {
        A.zoom(factor);
        B.zoom(factor);
    }

    @Override
    public double distanceToPoint(Point p) {
        double x1 = A.getX(), y1 = A.getY();
        double x2 = B.getX(), y2 = B.getY();
        double x0 = p.getX(), y0 = p.getY();

        double dx = x2 - x1;
        double dy = y2 - y1;

        // Trường hợp A == B
        if (dx == 0 && dy == 0) {
            return A.distance(p);
        }

        // t là hệ số chiếu
        double t = ((x0 - x1) * dx + (y0 - y1) * dy) / (dx * dx + dy * dy);

        if (t < 0) {
            return A.distance(p); // gần A
        } else if (t > 1) {
            return B.distance(p); // gần B
        }

        // Hình chiếu nằm trên đoạn
        double projX = x1 + t * dx;
        double projY = y1 + t * dy;

        return Math.sqrt(Math.pow(x0 - projX, 2) + Math.pow(y0 - projY, 2));
    }

    @Override
    public String toString() {
        return "Line: " + A + " -> " + B;
    }
    @Override
    public Point getCenter() {
        return new Point(
                (A.getX() + B.getX()) / 2,
                (A.getY() + B.getY()) / 2
        );
    }
}