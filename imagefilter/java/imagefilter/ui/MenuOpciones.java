package imagefilter.ui;

import imagefilter.Pipeline;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.control.Alert;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.function.Consumer;

public class MenuOpciones extends MenuBar {
    private final Stage stage;
    private final ImageView img;
    private final FileChooser fileChooser = new FileChooser();
    private File archivoActual = null;
    private Consumer<Image> onAbrir = null;
    private final Pipeline pipeline;

    public MenuOpciones(Stage stage, ImageView img, Pipeline pipeline, Consumer<Image> onAbrir){
        this.stage = stage;
        this.img = img;
        this.onAbrir =onAbrir;
        this.pipeline=pipeline;
        fileChooser.setTitle("Seleccionar imagen");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Imagenes", "*.png", "*.jpg", "*.jpeg", "*.gif")
        );

        MenuItem itemAbrir       = new MenuItem("Abrir");
        MenuItem itemGuardar     = new MenuItem("Guardar");
        MenuItem itemGuardarComo = new MenuItem("Guardar como");
        MenuItem itemSalir       = new MenuItem("Salir");

        itemAbrir.setOnAction(_ ->abrirArchivo());
        itemGuardarComo.setOnAction(_->guardarComo());
        itemGuardar.setOnAction(_->guardar());
        itemSalir.setOnAction(_-> stage.close());

        Menu menuArchivo = new Menu("Archivo");
        menuArchivo.getItems().addAll(itemAbrir, itemGuardar, itemGuardarComo, itemSalir);
        this.getMenus().add(menuArchivo);
    }

    private void abrirArchivo(){
        File archivo = fileChooser.showOpenDialog(stage);
        if (archivo == null) return;
        archivoActual = archivo;
        img.setImage(new Image(archivo.toURI().toString()));
        onAbrir.accept(img.getImage());
    }

    private void guardar(){
        if (archivoActual==null)return;
        guardarImagen(archivoActual);
    }

    private void guardarComo(){
        FileChooser destino = new FileChooser();
        destino.setTitle("Guardar imagen");
        destino.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("PNG","*.png", "*.jpg", "*.jpeg", "*.gif")
        );
        File archivo = destino.showSaveDialog(stage);
        if (archivo ==null)return;
        archivoActual = archivo;
        guardarImagen(archivoActual);
    }

    private void guardarImagen(File archivo){
        Image imagen = img.getImage();
        if (imagen == null) return;

        BufferedImage buffer = SwingFXUtils.fromFXImage(imagen, null);
        try {
            ImageIO.write(buffer, "png", archivo);
            pipeline.confirmarGuardado();
        } catch (IOException e) {
            mostrarError(e);
        }
    }

    private void mostrarError(Exception e) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error al guardar");
        alert.setHeaderText("No se pudo guardar la imagen");
        alert.setContentText(e.getMessage());
        alert.showAndWait();
    }

}