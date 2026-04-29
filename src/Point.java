public class Point implements Shape {
    private double x, y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public double area() {
        return 0;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    @Override
    public double perimeter() {
        return 0;
    }

    @Override
    public double distance(Shape other) {
        if (other instanceof Point p) {
            return Math.sqrt(Math.pow(x - p.x, 2) + Math.pow(y - p.y, 2));
        }
        return 0;
    }

    @Override
    public void move(double dx, double dy) {
        x += dx;
        y += dy;
    }

    @Override
    public void rotate(double angle) {
        double rad = Math.toRadians(angle);
        double newX = x * Math.cos(rad) - y * Math.sin(rad);
        double newY = x * Math.sin(rad) + y * Math.cos(rad);
        x = newX;
        y = newY;
    }

    @Override
    public void zoom(double factor) {
        x *= factor;
        y *= factor;
    }

    @Override
    public double distanceToPoint(Point p) {
        return Math.sqrt(
                Math.pow(this.x - p.x, 2) +
                        Math.pow(this.y - p.y, 2)
        );
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
    @Override
    public Point getCenter() {
        return this;
    }


}