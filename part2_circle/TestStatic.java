public class TestStatic {
    public static void main(String[] args) {
        F f = new F();
        System.out.println("Задание 1:");
        System.out.println("1. Допустимо: f.i");
        System.out.println("2. Допустимо: f.s");
        System.out.println("3. Допустимо: f.imethod()");
        System.out.println("4. Допустимо: f.smethod()");
        System.out.println("5. Недопустимо: F.i");
        System.out.println("6. Допустимо: F.s");
        System.out.println("7. Недопустимо: F.imethod()");
        System.out.println("8. Допустимо: F.smethod()");

        System.out.println("\nЗадание 2:");
        System.out.println("public static void main(String[] args) { ... }");
        System.out.println("public static int getCount() { return count; }");
        System.out.println("// Правильный вариант для статического метода:");
        System.out.println("// Нужно либо сделать count статическим, либо убрать static у метода.");
        System.out.println("// Если оставить count экземпляром, то метод НЕ может быть статическим.");
        System.out.println("// Поэтому корректно: либо");
        System.out.println("// static int count; // тогда метод остается static");
        System.out.println("// либо");
        System.out.println("// public int getCount() { return count; } // без static");
    }

    public static class C {
        public static void main(String[] args) {
            // Вариант 1: сделать метод статическим
            method1();

            // Вариант 2: создать экземпляр
            // C obj = new C();
            // obj.method1();
        }

        public static void method1() {
            method2();
        }

        public static void method2() {
            System.out.println("What is area");
        }
    }
}
