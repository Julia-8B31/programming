package lab1.geometry;

import javafx.scene.canvas.GraphicsContext;

public final class ConvexPolygon implements FullShape<ConvexPolygon> {
    private final Vector2D[] vertices;

    public ConvexPolygon(Vector2D[] vertices) {
        this.vertices = java.util.Arrays.copyOf(vertices, vertices.length);
    }

    public Vector2D[] vertices() { return vertices.clone(); }

    @Override
    public ConvexPolygon translate(Vector2D vector) {
        Vector2D[] newVertices = new Vector2D[vertices.length];
        for (int i = 0; i < vertices.length; i++) {
            newVertices[i] = vertices[i].add(vector);
        }
        return new ConvexPolygon(newVertices);
    }


    @Override
    public double perimeter() {
        double perimeter = 0;
        for (int i = 0; i < vertices.length; i++) {
            Vector2D current = vertices[i];
            Vector2D next = vertices[(i + 1) % vertices.length];
            perimeter += current.subtract(next).length();
        }
        return perimeter;
    }

    @Override
    public double area() {
        double area = 0;
        Vector2D base = vertices[0];
        for (int i = 1; i < vertices.length - 1; i++) {
            Vector2D v1 = vertices[i].subtract(base);
            Vector2D v2 = vertices[i + 1].subtract(base);
            area += Vector2D.triangleArea(v1, v2);
        }
        return area;
    }


    public ConvexPolygon scale(double factor) {
        Vector2D center = calculateCenter();
        Vector2D[] newVertices = new Vector2D[vertices.length];
        for (int i = 0; i < vertices.length; i++) {
            Vector2D offset = vertices[i].subtract(center);
            newVertices[i] = center.add(offset.multiply(factor));
        }
        return new ConvexPolygon(newVertices);
    }

    private Vector2D calculateCenter() {
        double sumX = 0, sumY = 0;
        for (Vector2D v : vertices) {
            sumX += v.getX();
            sumY += v.getY();
        }
        return new Vector2D(sumX / vertices.length, sumY / vertices.length);
    }

    @Override
    public void draw(GraphicsContext graphics) {
        PolygonDrawing.stroke(graphics, vertices);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ConvexPolygon that = (ConvexPolygon) o;
        return java.util.Arrays.equals(vertices, that.vertices);
    }

    @Override
    public int hashCode() {
        return java.util.Arrays.hashCode(vertices);
    }
}

