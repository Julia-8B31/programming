package lab1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class Lab1 extends Application {
    private final Canvas canvas = new Canvas(760, 480);
    private final Label filename = new Label("Файл не выбран");

    @Override
    public void start(Stage stage) {
        Button openButton = new Button("Открыть файл…");
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Выберите рисунок");
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Файлы фигур", "*.fig"));
        File examples = new File("examples");
        if (examples.isDirectory()) {
            chooser.setInitialDirectory(examples);
        }
        openButton.setOnAction(event -> openDrawing(stage, chooser));
        HBox toolbar = new HBox(12, openButton, filename);
        toolbar.setAlignment(Pos.CENTER_LEFT);
        VBox root = new VBox(12, toolbar, canvas);
        root.setPadding(new Insets(14));
        root.setStyle("-fx-background-color: #e7eef1;");
        draw(List.of());
        stage.setScene(new Scene(root));
        stage.setTitle("Лабораторная № 1 · Фигуры");
        stage.setResizable(false);
        stage.show();
    }

    private void openDrawing(Stage stage, FileChooser chooser) {
        File file = chooser.showOpenDialog(stage);
        if (file == null) {
            return;
        }
        try {
            showDrawing(file.toPath());
        } catch (IOException ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR, ex.getMessage());
            alert.initOwner(stage);
            alert.setHeaderText("Не удалось прочитать рисунок");
            alert.showAndWait();
        }
    }

    private void showDrawing(Path path) throws IOException {
        draw(DrawingFile.read(path));
        filename.setText(path.getFileName().toString());
    }

    private void draw(List<DrawingFile.Figure> figures) {
        GraphicsContext graphics = canvas.getGraphicsContext2D();
        graphics.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        graphics.setFill(Color.web("#fbfaf5"));
        graphics.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        graphics.setLineWidth(2.5);
        for (DrawingFile.Figure figure : figures) {
            figure.draw(graphics);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
