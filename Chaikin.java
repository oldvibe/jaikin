import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class Chaikin {

    public static List<Point> chaikinStep(List<Point> pts) {
        List<Point> out = new ArrayList<>();
        if (pts.size() < 2) {
            return new ArrayList<>(pts);
        }
        out.add(pts.get(0));
        for (int i = 0; i < pts.size() - 1; i++) {
            Point p0 = pts.get(i);
            Point p1 = pts.get(i + 1);

            Point q = new Point(
                (int) Math.round(0.75 * p0.x + 0.25 * p1.x),
                (int) Math.round(0.75 * p0.y + 0.25 * p1.y)
            );
            Point r = new Point(
                (int) Math.round(0.25 * p0.x + 0.75 * p1.x),
                (int) Math.round(0.25 * p0.y + 0.75 * p1.y)
            );

            out.add(q);
            out.add(r);
        }
        out.add(pts.get(pts.size()-1));
        return out;
    }

    public static List<Point> deepCopy(List<Point> src) {
        List<Point> copy = new ArrayList<>();
        for (Point p : src) {
            copy.add(new Point(p));
        }
        return copy;
    }
}
