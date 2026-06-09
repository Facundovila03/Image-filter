package imagefilter.ui;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class CeldaFiltro extends HBox {
    public CeldaFiltro(String nombre){
        super(10);
        Label label = new Label(nombre);
        Button borrar = new Button("X");
        borrar.setOnAction(e -> ((HBox) getParent()).getChildren().remove(this));
        getChildren().addAll(label, borrar);
    }
}