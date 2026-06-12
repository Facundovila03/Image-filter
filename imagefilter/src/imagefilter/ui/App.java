package imagefilter.ui;

import imagefilter.Pipeline;
import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.application.Platform;
import javafx.scene.Cursor;

import java.util.Objects;

public class App extends Application {

    @FXML
    private ImageView imageView;
    @FXML
    private HBox pipelineView;
    @FXML
    private ScrollPane pipelineScroll;

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/imagefilter/ui/menu.fxml"));
        loader.setController(this);
        BorderPane root = loader.load();

        Pipeline pipeline = getPipeline(root);

        pipelineScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        pipelineScroll.setOnScroll(e -> {
            pipelineScroll.setHvalue(pipelineScroll.getHvalue() - e.getDeltaY() / 1000);
        });
        imageView.setFitWidth(400);
        imageView.setPreserveRatio(true);

        var opciones = getMenuOpciones(stage, pipeline);
        root.setTop(opciones);

        Sidebar sideBar = new Sidebar(pipeline);
        sideBar.setAlignment(Pos.CENTER);
        root.setRight(sideBar);


        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/imagefilter/ui/styles.css")).toExternalForm());
        stage.setTitle("Image Filter");
        stage.setScene(scene);
        stage.show();
    }

    private Pipeline getPipeline(BorderPane root) {
        Pipeline pipeline = new Pipeline();
        pipeline.setOnAgregar(filtro->{
            pipelineView.getChildren().add(new CeldaFiltro(filtro,pipeline));
        });

        pipeline.setOnAplicar(res -> Platform.runLater(() -> {
            Image imagen = convertirAImagen(res, pipeline.getWidth(), pipeline.getHeight());
            imageView.setImage(imagen);
        }));
        pipeline.setOnReset(()->{
            pipelineView.getChildren().clear();
        });
        pipeline.setOnInicio(() -> Platform.runLater(() -> {
            root.setDisable(true);
            root.setCursor(Cursor.WAIT);
        }));
        pipeline.setOnFin(() -> Platform.runLater(() -> {
            root.setDisable(false);
            root.setCursor(Cursor.DEFAULT);
        }));
        pipeline.setOnResetImagen(pix -> Platform.runLater(() -> {
            Image imagen = convertirAImagen(pix, pipeline.getWidth(), pipeline.getHeight());
            imageView.setImage(imagen);
        }));
        return pipeline;
    }

    private MenuOpciones getMenuOpciones(Stage stage, Pipeline pipeline) {
        var opciones = new MenuOpciones(stage, imageView,pipeline, imagen -> {
            PixelReader pr = imagen.getPixelReader();
            int width = (int) imagen.getWidth();
            int height = (int) imagen.getHeight();
            int[] pixeles = new int[width * height];
            if (pr != null) {
                pr.getPixels(0, 0, width, height,
                        WritablePixelFormat.getIntArgbInstance(), pixeles, 0, width);
            }
            pipeline.setImagen(pixeles, width, height);
        });
        opciones.setUseSystemMenuBar(true);
        return opciones;
    }

    private Image convertirAImagen(int[] pixeles, int width, int height) {
        WritableImage imagen = new WritableImage(width, height);
        PixelWriter pw = imagen.getPixelWriter();
        pw.setPixels(0, 0, width, height,
                WritablePixelFormat.getIntArgbInstance(), pixeles, 0, width);
        return imagen;
    }

    public static void main(String[] args) {
        launch(args);
    }
}