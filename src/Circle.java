public class Circle implements Shape {
    private Point center;
    private double radius;

    public Circle(Point center, double radius) {
        this.center = center;
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public double distance(Shape other) {
        if (other instanceof Circle c) {
            return center.distance(c.center);
        }
        return 0;
    }
    @Override
    public Point getCenter() {
        return center;
    }

    public void setCenter(Point center) {
        this.center = center;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public void move(double dx, double dy) {
        center.move(dx, dy);
    }

    @Override
    public void rotate(double angle) {
        center.rotate(angle);
    }

    @Override
    public void zoom(double factor) {
        radius *= factor;
    }

    @Override
    public String toString() {
        return "Circle(center=" + center + ", r=" + radius + ")";
    }
    @Override
    public double distanceToPoint(Point p) {
        return Math.max(0, center.distance(p) - radius);
    }



}