package Factory.Example1;

public class Client {
    public static void main(String[] args) {
        ShapeFactory factory = new ShapeFactory();

        Shape shape1 = factory.getShape("CIRCLE");
        if (shape1 != null) {
            shape1.draw();
        }

        Shape shape2 = factory.getShape("RECTANGLE");
        if (shape2 != null) {
            shape2.draw();
        }
    }
}