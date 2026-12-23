package lab1.geometry;

public interface Translatable<T extends Translatable<T>> {
    T translate(Vector2D vector);
}
