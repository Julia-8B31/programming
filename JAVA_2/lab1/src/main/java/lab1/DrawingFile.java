package lab1;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import lab1.geometry.Circle;
import lab1.geometry.ConvexPolygon;
import lab1.geometry.Ellipse;
import lab1.geometry.Group;
import lab1.geometry.LineSegment;
import lab1.geometry.Point;
import lab1.geometry.Rectangle;
import lab1.geometry.Shape;
import lab1.geometry.Triangle;
import lab1.geometry.Vector2D;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

final class DrawingFile {
    record Figure(Color color, Shape<?> shape) {
        void draw(GraphicsContext graphics) {
            graphics.setStroke(color);
            graphics.setFill(color);
            shape.draw(graphics);
        }
    }

    private DrawingFile() {
    }

    static List<Figure> read(Path path) throws IOException {
        List<Figure> figures = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String header = reader.readLine();
            if (!"FIGURES 1".equals(header)) {
                throw new IOException("Ожидается заголовок FIGURES 1.");
            }
            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.strip();
                if (line.isEmpty() || line.startsWith("//")) {
                    continue;
                }
                try {
                    figures.add(parse(line.split("\\s+")));
                } catch (IllegalArgumentException ex) {
                    throw new IOException("Строка " + lineNumber + ". " + ex.getMessage(), ex);
                }
            }
        }
        return List.copyOf(figures);
    }

    static void write(Path path, List<Figure> figures) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Figure figure : figures) {
            encode(figure.shape(), figure.color().toString(), lines);
        }
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            writer.write("FIGURES 1");
            writer.newLine();
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        }
    }

    private static void encode(Shape<?> shape, String color, List<String> lines) {
        if (shape instanceof Group group) {
            for (Shape<?> child : group.getShapes()) {
                encode(child, color, lines);
            }
            return;
        }
        String parameters;
        String type;
        if (shape instanceof Point point) {
            type = "point";
            parameters = coordinates(point.getPosition());
        } else if (shape instanceof LineSegment line) {
            type = "line";
            parameters = coordinates(line.start(), line.end());
        } else if (shape instanceof Circle circle) {
            type = "circle";
            parameters = coordinates(circle.center()) + " " + circle.radius();
        } else if (shape instanceof Ellipse ellipse) {
            type = "ellipse";
            parameters = coordinates(ellipse.center()) + " " + ellipse.horizontalRadius()
                    + " " + ellipse.verticalRadius() + " " + ellipse.rotationAngle();
        } else if (shape instanceof Rectangle rectangle) {
            type = "rectangle";
            parameters = coordinates(rectangle.vertices());
        } else if (shape instanceof Triangle triangle) {
            type = "triangle";
            parameters = coordinates(triangle.vertices());
        } else if (shape instanceof ConvexPolygon polygon) {
            type = "polygon";
            parameters = coordinates(polygon.vertices());
        } else {
            throw new IllegalArgumentException("Тип фигуры нельзя записать в файл.");
        }
        lines.add(type + " " + color + " " + parameters);
    }

    private static String coordinates(Vector2D... vertices) {
        StringJoiner coordinates = new StringJoiner(" ");
        for (Vector2D vertex : vertices) {
            coordinates.add(Double.toString(vertex.getX())).add(Double.toString(vertex.getY()));
        }
        return coordinates.toString();
    }

    private static Figure parse(String[] fields) {
        if (fields.length < 2) {
            throw new IllegalArgumentException("Укажите тип и цвет фигуры.");
        }
        String type = fields[0];
        Color color = Color.web(fields[1]);
        double[] values = new double[fields.length - 2];
        for (int i = 0; i < values.length; i++) {
            values[i] = Double.parseDouble(fields[i + 2]);
            if (!Double.isFinite(values[i])) {
                throw new IllegalArgumentException("Координаты и размеры должны быть конечными.");
            }
        }
        int expected = switch (type) {
            case "point" -> 2;
            case "line" -> 4;
            case "circle" -> 3;
            case "ellipse" -> 5;
            case "rectangle" -> values.length == 8 ? 8 : 5;
            case "triangle" -> 6;
            case "polygon" -> values.length;
            default -> throw new IllegalArgumentException("Неизвестный тип фигуры «" + type + "».");
        };
        if (values.length != expected || (type.equals("polygon") && (expected < 6 || expected % 2 != 0))) {
            throw new IllegalArgumentException("Неверное количество параметров фигуры «" + type + "».");
        }
        Shape<?> shape = switch (type) {
            case "point" -> new Point(point(values, 0));
            case "line" -> new LineSegment(point(values, 0), point(values, 2));
            case "circle" -> new Circle(point(values, 0), positive(values[2]));
            case "ellipse" -> new Ellipse(point(values, 0), positive(values[2]), positive(values[3]), values[4]);
            case "rectangle" -> values.length == 8 ? new Rectangle(vertices(values))
                    : new Rectangle(point(values, 0), positive(values[2]), positive(values[3]), values[4]);
            case "triangle" -> new Triangle(point(values, 0), point(values, 2), point(values, 4));
            case "polygon" -> new ConvexPolygon(vertices(values));
            default -> throw new AssertionError(type);
        };
        return new Figure(color, shape);
    }

    private static Vector2D point(double[] values, int index) {
        return new Vector2D(values[index], values[index + 1]);
    }

    private static Vector2D[] vertices(double[] values) {
        Vector2D[] vertices = new Vector2D[values.length / 2];
        for (int i = 0; i < vertices.length; i++) {
            vertices[i] = point(values, i * 2);
        }
        return vertices;
    }

    private static double positive(double value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Размер фигуры должен быть положительным.");
        }
        return value;
    }
}
