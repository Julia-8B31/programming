package lab1.geometry;

import javafx.scene.canvas.GraphicsContext;

public final class Circle implements FullShape<Circle> {
    private final Vector2D center;
    private final double radius;

    public Circle(Vector2D center, double radius) {
        this.center = center;
        this.radius = radius;
    }

    public Vector2D center() { return center; }
    public double radius() { return radius; }

    @Override
    public Circle translate(Vector2D vector) {
        return new Circle(center.add(vector), radius);
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }


    public Circle scale(double factor) {
        return new Circle(center, radius * factor);
    }

    @Override
    public void draw(GraphicsContext graphics) {
        graphics.strokeOval(center.getX() - radius, center.getY() - radius, 2 * radius, 2 * radius);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Circle circle = (Circle) o;
        return Double.compare(circle.radius, radius) == 0 &&
                java.util.Objects.equals(center, circle.center);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(center, radius);
    }
}
