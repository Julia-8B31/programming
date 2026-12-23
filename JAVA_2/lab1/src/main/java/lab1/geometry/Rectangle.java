package lab1.geometry;

import javafx.scene.canvas.GraphicsContext;

import java.util.Arrays;

public final class Rectangle implements FullShape<Rectangle> {
    private final Vector2D[] vertices;

    public Rectangle(Vector2D[] vertices) {
        if (vertices.length != 4) throw new IllegalArgumentException("4 вершины");
        this.vertices = Arrays.copyOf(vertices, vertices.length);
        validateRectangle();
    }

    public Rectangle(Vector2D center, double width, double height, double angle) {
        Vector2D[] corners = calculateCorners(center, width, height, angle);
        this.vertices = corners;
        validateRectangle();
    }

    public Vector2D[] vertices() { return vertices.clone(); }

    private Vector2D[] calculateCorners(Vector2D center, double width, double height, double angle) {
        Vector2D[] corners = {
                new Vector2D(-width / 2, -height / 2),
                new Vector2D(width / 2, -height / 2),
                new Vector2D(width / 2, height / 2),
                new Vector2D(-width / 2, height / 2)
        };
        for (int i = 0; i < corners.length; i++) {
            corners[i] = corners[i].rotate(angle).add(center);
        }
        return corners;
    }

    private void validateRectangle() {
        Vector2D ab = vertices[0].subtract(vertices[1]);
        Vector2D bc = vertices[1].subtract(vertices[2]);
        Vector2D cd = vertices[2].subtract(vertices[3]);
        Vector2D da = vertices[3].subtract(vertices[0]);
        if (Math.abs(ab.dotProduct(bc)) > 1e-9 || Math.abs(cd.dotProduct(da)) > 1e-9)
            throw new IllegalArgumentException("Не прямоугольник");
    }

    @Override
    public Rectangle translate(Vector2D vector) {
        Vector2D[] newVertices = new Vector2D[vertices.length];
        for (int i = 0; i < vertices.length; i++)
            newVertices[i] = vertices[i].add(vector);
        return new Rectangle(newVertices);
    }

    @Override
    public double perimeter() {
        double a = vertices[0].subtract(vertices[1]).length();
        double b = vertices[1].subtract(vertices[2]).length();
        return 2 * (a + b);
    }

    @Override
    public double area() {
        double a = vertices[0].subtract(vertices[1]).length();
        double b = vertices[1].subtract(vertices[2]).length();
        return a * b;
    }


    public Rectangle scale(double factor) {
        Vector2D center = calculateCenter();
        Vector2D[] newVertices = new Vector2D[vertices.length];
        for (int i = 0; i < vertices.length; i++) {
            newVertices[i] = center.add(vertices[i].subtract(center).multiply(factor));
        }
        return new Rectangle(newVertices);
    }

    private Vector2D calculateCenter() {
        return vertices[0].add(vertices[1]).add(vertices[2]).add(vertices[3]).multiply(0.25);
    }

    @Override
    public void draw(GraphicsContext graphics) {
        PolygonDrawing.stroke(graphics, vertices);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Rectangle rectangle = (Rectangle) o;
        return Arrays.equals(vertices, rectangle.vertices);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(vertices);
    }
}
