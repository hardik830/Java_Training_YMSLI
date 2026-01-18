public class CircleTest {
    public static void main(String[] args) {
        Circle c1 = new Circle(5.0);
        System.out.println("Radius: " + c1.getRadius());
        System.out.println("Area: " + c1.getArea());
        System.out.println("Circumference: " + c1.getCircumference());

        Circle c2 = new Circle(10.0);
        System.out.println("Radius: " + c2.getRadius());
        System.out.println("Area: " + c2.getArea());
        System.out.println("Circumference: " + c2.getCircumference());

        // Test setter
        c1.setRadius(7.5);
        System.out.println("Updated Radius: " + c1.getRadius());
        System.out.println("Updated Area: " + c1.getArea());
        System.out.println("Updated Circumference: " + c1.getCircumference());
    }
}