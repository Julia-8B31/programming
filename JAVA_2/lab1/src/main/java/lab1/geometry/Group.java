package lab1.geometry;

import javafx.scene.canvas.GraphicsContext;

import java.util.ArrayList;
import java.util.List;

public class Group implements FullShape<Group> {
    private final List<Shape<?>> shapes = new ArrayList<>();

    public void add(Shape<?> shape) {
        shapes.add(shape);
    }

    public void remove(Shape<?> shape) {
        shapes.remove(shape);
    }

    public Shape<?> get(int index) {
        return shapes.get(index);
    }

    public void remove(int index) {
        shapes.remove(index);
    }

    public List<Shape<?>> getShapes() {
        return new ArrayList<>(shapes);
    }

    @Override
    public void draw(GraphicsContext graphics) {
        for (Shape<?> shape : shapes) {
            shape.draw(graphics);
        }
    }


    @Override
    public Group translate(Vector2D vector) {
        Group newGroup = new Group();
        for (Shape<?> shape : shapes) {
            newGroup.add(shape.translate(vector));
        }
        return newGroup;
    }

    @Override
    public Group scale(double factor) {
        Group newGroup = new Group();
        for (Shape<?> shape : shapes) {
            if (shape instanceof Scalable<?> scalable) {
                newGroup.add((Shape<?>) scalable.scale(factor));
            } else {
                newGroup.add(shape);
            }
        }
        return newGroup;
    }

    @Override
    public double area() {
        double totalArea = 0;
        for (Shape<?> shape : shapes) {
            if (shape instanceof HasArea figure) {
                totalArea += figure.area();
            }
        }
        return totalArea;
    }

    @Override
    public double perimeter() {
        double totalPerimeter = 0;
        for (Shape<?> shape : shapes) {
            if (shape instanceof HasPerimeter figure) {
                totalPerimeter += figure.perimeter();
            }
        }
        return totalPerimeter;
    }
}
