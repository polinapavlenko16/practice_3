package part2_circle;

import java.util.Date;

public class TestDate {
    public static void main(String[] args) {
        Date[] dates = new Date[10];

        System.out.println("Первый элемент массива: " + dates[0]);

        // System.out.println(dates[0].toString());

        dates[0] = new Date();
        System.out.println("После создания объекта: " + dates[0].toString());
    }
}
