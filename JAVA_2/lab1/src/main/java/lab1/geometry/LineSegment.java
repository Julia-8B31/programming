package lab1.geometry;

import javafx.scene.canvas.GraphicsContext;

import java.util.Objects;

public final class LineSegment implements
        Shape<LineSegment>,
        Scalable<LineSegment>,
        HasPerimeter {
    private final Vector2D start;
    private final Vector2D end;

    public LineSegment(Vector2D start, Vector2D end) {
        this.start = start;
        this.end = end;
    }

    public Vector2D start() { return start; }
    public Vector2D end() { return end; }

    @Override
    public LineSegment translate(Vector2D vector) {
        return new LineSegment(start.add(vector), end.add(vector));
    }


    @Override
    public double perimeter() {

        return start.subtract(end).length();
    }

    @Override
    public LineSegment scale(double factor) {
        Vector2D center = start.add(end).multiply(0.5);
        Vector2D newStart = center.add(start.subtract(center).multiply(factor));
        Vector2D newEnd = center.add(end.subtract(center).multiply(factor));
        return new LineSegment(newStart, newEnd);
    }

    @Override
    public void draw(GraphicsContext graphics) {
        graphics.strokeLine(start.getX(), start.getY(), end.getX(), end.getY());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LineSegment that = (LineSegment) o;
        return Objects.equals(start, that.start) && Objects.equals(end, that.end);
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, end);
    }
}
