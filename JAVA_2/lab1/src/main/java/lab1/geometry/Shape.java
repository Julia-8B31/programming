package lab1.geometry;

public interface Shape<T extends Shape<T>> extends Drawable, Translatable<T> {
}
