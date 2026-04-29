import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Shape> list = new ArrayList<>();
        Random rd = new Random();

        for (int i = 0; i < 5; i++) {
            int type = rd.nextInt(3);

            switch (type) {
                case 0 -> list.add(new Circle(
                        new Point(rd.nextInt(10), rd.nextInt(10)),
                        rd.nextInt(5) + 1
                ));
                case 1 -> list.add(new Rectangle(
                        new Point(rd.nextInt(10), rd.nextInt(10)),
                        rd.nextInt(5) + 1,
                        rd.nextInt(5) + 1
                ));
                case 2 -> list.add(new Triangle(
                        new Point(0, 0),
                        new Point(3, 0),
                        new Point(0, 4)
                ));
            }
        }

        System.out.println("=== DANH SÁCH HÌNH ===");
        for (Shape s : list) {
            System.out.println(s);
        }

        double totalArea = 0, totalPerimeter = 0;

        for (Shape s : list) {
            totalArea += s.area();
            totalPerimeter += s.perimeter();
        }

        System.out.println("Tổng diện tích: " + totalArea);
        System.out.println("Tổng chu vi: " + totalPerimeter);

        Shape maxShape = list.get(0);
        Shape minShape = list.get(0);

        for (Shape s : list) {
            if (s.area() > maxShape.area()) maxShape = s;
            if (s.area() < minShape.area()) minShape = s;
        }

        System.out.println("Hình có diện tích lớn nhất: " + maxShape);
        System.out.println("Hình có diện tích nhỏ nhất: " + minShape);

        System.out.println("=== Sau khi zoom x2 ===");
        for (Shape s : list) {
            s.zoom(2);
            System.out.println(s);
        }

        Point target = new Point(10, 10);

        System.out.println("=== Khoảng cách tới điểm (10,10) ===");
        for (Shape s : list) {
            System.out.println(s + " -> " + s.distanceToPoint(target));
        }

        System.out.println("=== TÂM CÁC HÌNH ===");
        for (Shape s : list) {
            System.out.println(s + " -> tâm: " + s.getCenter());
        }


    }
}