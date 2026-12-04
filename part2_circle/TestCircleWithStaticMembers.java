public class TestCircleWithStaticMembers {
    public static void main(String[] args) {
        System.out.println("До создания объектов:");
        System.out.println("Количество объектов Circle: " + Circle.numberOfObjects);

        Circle c1 = new Circle();

        System.out.println("\nПосле создания c1:");
        System.out.println("c1: радиус (" + c1.radius + ") | количество объектов Circle (" + c1.numberOfObjects + ")");

        Circle c2 = new Circle(5);

        // Изменяем поле экземпляра у первого объекта
        c1.radius = 9;

        System.out.println("\nПосле создания c2 и изменения c1.radius:");
        System.out.println("c1: радиус (" + c1.radius + ") | количество объектов Circle (" + c1.numberOfObjects + ")");
        System.out.println("c2: радиус (" + c2.radius + ") | количество объектов Circle (" + c2.numberOfObjects + ")");

        System.out.println("\nОбращение через имя класса: Circle.numberOfObjects = " + Circle.numberOfObjects);
        System.out.println("Вызов статического метода: Circle.getNumberOfObjects() = " + Circle.getNumberOfObjects());
    }
}
