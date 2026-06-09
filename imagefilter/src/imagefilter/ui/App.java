package imagefilter.ui;

import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritablePixelFormat;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.nio.IntBuffer;
import java.util.Arrays;

public class App extends Application {

    @FXML
    private MenuItem itemAbrir;

    @FXML
    private ImageView imageView;

    @FXML
    private HBox pipeline;

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("/imagefilter/ui/menu.fxml"));

        loader.setController(this);

        BorderPane root = loader.load();
//        ImageView imageView = new ImageView();
        imageView.setFitWidth(400);
        imageView.setPreserveRatio(true);

        var opciones = new MenuOpciones(stage,imageView);
        opciones.setUseSystemMenuBar(true);
        root.setTop(opciones);
        Scene scene = new Scene(root, 800, 600);

        stage.setTitle("Image Filter");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}