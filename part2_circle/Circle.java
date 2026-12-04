class Circle {
    double radius;

    static int numberOfObjects = 0;

    final static double PI = 3.14159265358979323846;

    Circle() {
        radius = 1.0;
        numberOfObjects++;
    }

    Circle(double newRadius) {
        radius = newRadius;
        numberOfObjects++;
    }

    static int getNumberOfObjects() {
        return numberOfObjects;
    }

    double getArea() {
        return radius * radius * Math.PI;
    }
}
