public class Rectangle implements Shape {
    private double width, height;
    private Point topLeft;

    public Rectangle(Point topLeft, double width, double height) {
        this.topLeft = topLeft;
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }

    @Override
    public double distance(Shape other) {
        return 0; // đơn giản hoá
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public Point getTopLeft() {
        return topLeft;
    }

    public void setTopLeft(Point topLeft) {
        this.topLeft = topLeft;
    }

    @Override
    public void move(double dx, double dy) {
        topLeft.move(dx, dy);
    }

    @Override
    public void rotate(double angle) {
        topLeft.rotate(angle);
    }

    @Override
    public void zoom(double factor) {
        width *= factor;
        height *= factor;
    }

    @Override
    public String toString() {
        return "Rectangle(" + topLeft + ", w=" + width + ", h=" + height + ")";
    }

    @Override
    public double distanceToPoint(Point p) {
        return topLeft.distance(p);
    }
    @Override
    public Point getCenter() {
        return new Point(
                topLeft.getX() + width / 2,
                topLeft.getY() - height / 2
        );
    }

}
