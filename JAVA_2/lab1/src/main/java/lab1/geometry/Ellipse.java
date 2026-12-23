package lab1.geometry;

import javafx.scene.canvas.GraphicsContext;

import java.util.Objects;

public final class Ellipse implements FullShape<Ellipse>  {
    private final Vector2D center;
    private final double majorAxis;
    private final double minorAxis;
    private final double rotationAngle;


    public Ellipse(Vector2D focus1, Vector2D focus2, double distanceSum) {
        this.center = focus1.add(focus2).multiply(0.5);
        Vector2D axis = focus2.subtract(focus1);
        double halfDistance = axis.length() / 2;
        this.majorAxis = distanceSum / 2;
        if (majorAxis <= halfDistance) {
            throw new IllegalArgumentException("Сумма расстояний должна быть больше расстояния между фокусами.");
        }
        this.minorAxis = Math.sqrt(majorAxis * majorAxis - halfDistance * halfDistance);
        this.rotationAngle = Math.atan2(axis.getY(), axis.getX());
    }

    public Ellipse(Vector2D center, double majorAxis, double minorAxis, double rotationAngle) {
        this.center = center;
        this.majorAxis = majorAxis;
        this.minorAxis = minorAxis;
        this.rotationAngle = rotationAngle;
    }

    public Vector2D center() { return center; }
    public double horizontalRadius() { return majorAxis; }
    public double verticalRadius() { return minorAxis; }
    public double rotationAngle() { return rotationAngle; }

    @Override
    public Ellipse translate(Vector2D vector) {
        return new Ellipse(center.add(vector), majorAxis, minorAxis, rotationAngle);
    }

    @Override
    public double area() {
        return Math.PI * majorAxis * minorAxis;
    }

    public double perimeter() {
        double a = majorAxis;
        double b = minorAxis;
        double h = Math.pow((a - b) / (a + b), 2);
        return Math.PI * (a + b) * (1 + (3 * h) / (10 + Math.sqrt(4 - 3 * h)));
    }


    public Ellipse scale(double factor) {
        return new Ellipse(center, majorAxis * factor, minorAxis * factor, rotationAngle);
    }

    @Override
    public void draw(GraphicsContext graphics) {
        graphics.save();
        graphics.translate(center.getX(), center.getY());
        graphics.rotate(Math.toDegrees(rotationAngle));
        graphics.strokeOval(-majorAxis, -minorAxis, 2 * majorAxis, 2 * minorAxis);
        graphics.restore();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ellipse ellipse = (Ellipse) o;
        return Double.compare(ellipse.majorAxis, majorAxis) == 0 &&
                Double.compare(ellipse.minorAxis, minorAxis) == 0 &&
                Double.compare(ellipse.rotationAngle, rotationAngle) == 0 &&
                Objects.equals(center, ellipse.center);
    }

    @Override
    public int hashCode() {
        return Objects.hash(center, majorAxis, minorAxis, rotationAngle);
    }
}
