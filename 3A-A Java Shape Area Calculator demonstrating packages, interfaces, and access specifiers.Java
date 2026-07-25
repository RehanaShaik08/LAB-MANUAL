import shapes.Circle;
import shapes.Rectangle;

public class Main {
    public static void main(String[] args) {

        Circle c = new Circle(5);
        Rectangle r = new Rectangle(4, 6);

        c.calculateArea();
        r.calculateArea();
    }
}
