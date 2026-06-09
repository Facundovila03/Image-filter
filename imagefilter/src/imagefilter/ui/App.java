package imagefilter.ui;

import imagefilter.Pipeline;
import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class App extends Application {

    @FXML
    private MenuItem itemAbrir;
    @FXML
    private ImageView imageView;
    @FXML
    private HBox pipelineView;

    @Override
    public void start(Stage stage) throws Exception {

        Pipeline pipeline = new Pipeline();
        pipeline.setOnAgregar(filtro->{
            pipelineView.getChildren().add(new CeldaFiltro(filtro,pipeline));
        });


        FXMLLoader loader =
                new FXMLLoader(getClass().getResource("/imagefilter/ui/menu.fxml"));

        loader.setController(this);

        BorderPane root = loader.load();
        imageView.setFitWidth(400);
        imageView.setPreserveRatio(true);

        var opciones = new MenuOpciones(stage,imageView);
        opciones.setUseSystemMenuBar(true);
        root.setTop(opciones);

        Sidebar sideBar = new Sidebar(pipeline);
        sideBar.setAlignment(Pos.CENTER);
        root.setRight(sideBar);


        Scene scene = new Scene(root, 800, 600);
        stage.setTitle("Image Filter");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}