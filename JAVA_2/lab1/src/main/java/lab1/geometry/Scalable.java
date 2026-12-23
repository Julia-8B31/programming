package lab1.geometry;

public interface Scalable<T extends Scalable<T>> extends Translatable<T> {
    T scale(double factor);
}
