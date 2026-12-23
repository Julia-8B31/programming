package lab1.geometry;

import javafx.scene.canvas.GraphicsContext;

final class PolygonDrawing {
    private PolygonDrawing() {
    }

    static void stroke(GraphicsContext graphics, Vector2D... vertices) {
        double[] x = new double[vertices.length];
        double[] y = new double[vertices.length];
        for (int i = 0; i < vertices.length; i++) {
            x[i] = vertices[i].getX();
            y[i] = vertices[i].getY();
        }
        graphics.strokePolygon(x, y, vertices.length);
    }
}
