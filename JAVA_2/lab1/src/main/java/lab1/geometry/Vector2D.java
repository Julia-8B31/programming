package lab1.geometry;

public final class Vector2D {
    private final double x;
    private final double y;

    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }


    public double getX() { return x; }
    public double getY() { return y; }

    public double length() {
        return Math.sqrt(x * x + y * y);
    }

    public Vector2D multiply(double num) {
        return new Vector2D(x * num, y * num);
    }

    public Vector2D add(Vector2D other) {
        return new Vector2D(x + other.x, y + other.y);
    }

    public Vector2D subtract(Vector2D other) {
        return new Vector2D(x - other.x, y - other.y);
    }

    public Vector2D rotate(double angle) {
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);
        return new Vector2D(
                x * cos - y * sin,
                x * sin + y * cos
        );
    }

    public double dotProduct(Vector2D other) {
        return x * other.x + y * other.y;
    }

    public double angleBetween(Vector2D other) {
        double dot = dotProduct(other);
        double lengths = length() * other.length();
        return lengths == 0 ? 0 : Math.acos(dot / lengths);
    }

    public static double triangleArea(Vector2D v1, Vector2D v2) {
        return 0.5 * Math.abs(v1.x * v2.y - v2.x * v1.y);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vector2D vector2D = (Vector2D) o;
        return Double.compare(vector2D.x, x) == 0 &&
                Double.compare(vector2D.y, y) == 0;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(x, y);
    }
}
