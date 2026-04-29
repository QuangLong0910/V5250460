public interface Shape {
    double area();        // diện tích
    double perimeter();   // chu vi
    double distance(Shape other); // khoảng cách (tuỳ implement)

    void move(double dx, double dy); // tịnh tiến
    void rotate(double angle);       // xoay (độ)
    void zoom(double factor);        // phóng to/thu nhỏ
    double distanceToPoint(Point p);
    Point getCenter();
}