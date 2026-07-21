package imagefilter.ui;

import imagefilter.Filtro;
import imagefilter.Pipeline;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class CeldaFiltro extends StackPane {
    private final Filtro filtro;

    public CeldaFiltro(Filtro filtro, Pipeline pipeline) {
        this.filtro = filtro;

        Label label = new Label(filtro.toString());
        Button borrar = new Button("X");

        borrar.setOnAction(_ -> borrar(pipeline));

        label.getStyleClass().add("celda-label");
        borrar.getStyleClass().add("btn-borrar");

        StackPane stack = new StackPane(label, borrar);
        StackPane.setAlignment(borrar, Pos.TOP_RIGHT);
        StackPane.setAlignment(label, Pos.CENTER);

        setMinWidth(100);
        setMaxWidth(100);
        setMinHeight(100);
        setMaxHeight(100);

        getStyleClass().add("celda-filtro");
        stack.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        getChildren().add(stack);
    }

    private void borrar(Pipeline pipeline) {
        HBox parent = (HBox) getParent();
        parent.getChildren().remove(this);
        pipeline.eliminar(filtro);
    }
}