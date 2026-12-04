import java.util.Random;

public class TotalArea {
    public static void main(String[] args) {
        Circle[] circleArray = createCircleArray();
        printCircleArray(circleArray);
        System.out.printf("Общая площадь всех кругов: ", sum(circleArray));
    }

    public static Circle[] createCircleArray() {
        Circle[] circleArray = new Circle[5];
        Random rnd = new Random();
        for (int i = 0; i < circleArray.length; i++) {
            circleArray[i] = new Circle(Math.random() * 100);
        }
        return circleArray;
    }

    public static void printCircleArray(Circle[] circleArray) {
        System.out.println("Массив кругов:");
        for (int i = 0; i < circleArray.length; i++) {
            System.out.printf("Круг %d: радиус = %.2f, площадь = %.2f%n",
                    i + 1, circleArray[i].radius, circleArray[i].getArea());
        }
    }

    public static double sum(Circle[] circleArray) {
        double total = 0;
        for (int i = 0; i < circleArray.length; i++) {
            total += circleArray[i].getArea();
        }
        return total;
    }
}
