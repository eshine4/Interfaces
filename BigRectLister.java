import java.awt.Rectangle;
import java.util.ArrayList;

public class BigRectLister {
    public static void main(String[] args) {
        ArrayList<Rectangle> rectangles = new ArrayList<>();

        rectangles.add(new Rectangle(0,0,1,1));   // p = 4
        rectangles.add(new Rectangle(0,0,1,2));   // p = 6
        rectangles.add(new Rectangle(0,0,2,2));   // p = 8
        rectangles.add(new Rectangle(0,0,3,1));   // p = 8
        rectangles.add(new Rectangle(0,0,2,3));   // p = 10
        rectangles.add(new Rectangle(0,0,5,1));   // p = 12
        rectangles.add(new Rectangle(0,0,3,3));   // p = 12
        rectangles.add(new Rectangle(0,0,1,6));   // p = 14
        rectangles.add(new Rectangle(0,0,7,2));   // p = 18
        rectangles.add(new Rectangle(0,0,4,4));   // p = 16

        BigRectangleFilter filter = new BigRectangleFilter();

        System.out.println("All rectangles (width, height) and perimeters:");
        for (Rectangle r : rectangles) {
            double perimeter = 2 * (r.getWidth() + r.getHeight());
            System.out.printf("Rectangle[w=%.0f,h=%.0f] perimeter=%.0f%n",
                    r.getWidth(), r.getHeight(), perimeter);
        }

        System.out.println("\nRectangles with perimeter > 10:");
        for (Rectangle r : rectangles) {
            if (filter.accept(r)) {
                double perimeter = 2 * (r.getWidth() + r.getHeight());
                System.out.printf("Rectangle[w=%.0f,h=%.0f] perimeter=%.0f%n",
                        r.getWidth(), r.getHeight(), perimeter);
            }
        }
    }
}
