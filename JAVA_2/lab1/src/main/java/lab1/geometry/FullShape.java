package lab1.geometry;

public interface FullShape<T extends FullShape<T>> extends
        Shape<T>,
        Scalable<T>,
        HasArea,
        HasPerimeter {
}
