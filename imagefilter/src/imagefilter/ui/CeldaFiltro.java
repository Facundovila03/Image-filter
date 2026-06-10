package imagefilter.ui;

import imagefilter.Pipeline;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class CeldaFiltro extends HBox {
    private final Label label;
    public CeldaFiltro(String nombre,Pipeline pipeline){
        super(10);
         label = new Label(nombre);
        Button borrar = new Button("X");
        borrar.setOnAction(e -> borrar(pipeline));
        getChildren().addAll(label, borrar);
    }

    private void borrar(Pipeline pipeline){
        HBox parent = (HBox) getParent();
        parent.getChildren().remove(this);
        var contenido = label.getText();
        if (contenido.contains("Brillo")){
            int valor =Integer.parseInt(contenido.split(":")[1].trim());
            pipeline.eliminar("Brillo",valor);
        }
        pipeline.eliminar(contenido);
    }


}