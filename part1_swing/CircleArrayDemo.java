package part1_swing;

public class CircleArrayDemo {

    static class Circle {
        double radius;
        static int numberOfObjects = 0;

        Circle() { radius = 1.0; numberOfObjects++; }
        Circle(double newRadius) { radius = newRadius; numberOfObjects++; }
        double getArea() { return radius * radius * Math.PI; }
    }

    public static void main(String[] args) {
        Circle[] circleArray = new Circle[10];

        for (int i = 0; i < circleArray.length; i++) {
            circleArray[i] = new Circle(Math.random() * 100);
        }

        System.out.println("Массив из 10 кругов со случайными радиусами:");
        for (int i = 0; i < circleArray.length; i++) {
            System.out.printf("Круг %d: радиус = %.2f, площадь = %.2f%n",
                    i + 1, circleArray[i].radius, circleArray[i].getArea());
        }

        double total = 0;
        for (int i = 0; i < circleArray.length; i++) {
            total += circleArray[i].getArea();
        }
        System.out.printf("Суммарная площадь всех кругов: %.2f%n", total);

        System.out.println("Создано объектов Circle: " + Circle.numberOfObjects);
    }
}
