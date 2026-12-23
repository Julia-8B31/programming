package lab1.geometry;

import javafx.scene.canvas.GraphicsContext;

import java.util.Objects;

public final class Triangle implements FullShape<Triangle>{
    private final Vector2D a;
    private final Vector2D b;
    private final Vector2D c;

    public Triangle(Vector2D a, Vector2D b, Vector2D c) {
        this.a = a;
        this.b = b;
        this.c = c;
        validateTriangle();
    }

    public Vector2D[] vertices() { return new Vector2D[]{a, b, c}; }

    public Triangle(double side1, double side2, double side3, Vector2D center, double rotationAngle) {
        if (!isValidTriangle(side1, side2, side3))
            throw new IllegalArgumentException("Ошибка");
        this.a = center;
        this.b = calculateVertex(center, side1, rotationAngle);
        double angle = rotationAngle + Math.acos((side1 * side1 + side2 * side2 - side3 * side3) / (2 * side1 * side2));
        this.c = calculateVertex(center, side2, angle);
        validateTriangle();
    }

    private static boolean isValidTriangle(double a, double b, double c) {
        return (a + b > c) && (a + c > b) && (b + c > a);
    }

    private void validateTriangle() {
        double ab = a.subtract(b).length();
        double bc = b.subtract(c).length();
        double ca = c.subtract(a).length();
        if (!isValidTriangle(ab, bc, ca))
            throw new IllegalArgumentException("Ошибка");
    }

    private Vector2D calculateVertex(Vector2D center, double length, double angle) {
        return center.add(new Vector2D(length * Math.cos(angle), length * Math.sin(angle)));
    }

    @Override
    public Triangle translate(Vector2D vector) {
        return new Triangle(a.add(vector), b.add(vector), c.add(vector));
    }

    @Override
    public double perimeter() {
        return a.subtract(b).length() + b.subtract(c).length() + c.subtract(a).length();
    }

    @Override
    public double area() {
        Vector2D ab = b.subtract(a);
        Vector2D ac = c.subtract(a);
        return Vector2D.triangleArea(ab, ac);
    }


    public Triangle scale(double factor) {
        Vector2D center = calculateCenter();
        Vector2D newA = scalePoint(a, center, factor);
        Vector2D newB = scalePoint(b, center, factor);
        Vector2D newC = scalePoint(c, center, factor);
        return new Triangle(newA, newB, newC);
    }

    private Vector2D calculateCenter() {
        return new Vector2D(
                (a.getX() + b.getX() + c.getX()) / 3,
                (a.getY() + b.getY() + c.getY()) / 3
        );
    }

    private Vector2D scalePoint(Vector2D p, Vector2D center, double factor) {
        return center.add(p.subtract(center).multiply(factor));
    }

    @Override
    public void draw(GraphicsContext graphics) {
        PolygonDrawing.stroke(graphics, a, b, c);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Triangle triangle = (Triangle) o;
        return Objects.equals(a, triangle.a) &&
                Objects.equals(b, triangle.b) &&
                Objects.equals(c, triangle.c);
    }

    @Override
    public int hashCode() {
        return Objects.hash(a, b, c);
    }
}
