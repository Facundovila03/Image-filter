package imagefilter.ui;

import imagefilter.Pipeline;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.util.function.Consumer;

public class Sidebar extends VBox{
    private final ComboBox<String> comboFiltros = new ComboBox<String>();

    public Sidebar(Pipeline pipeline){
        comboFiltros.getItems().addAll("Desaturar", "Invertir", "Brillo","Realce","Difuminado","Bordes");
        getStyleClass().add("sidebar");

        Button btnAgregar = new Button("Agregar");
        Button btnAplicar = new Button("Aplicar");
        Button btnReset   = new Button("Reset");

//        ? cosas de estilos
        btnAgregar.setMaxWidth(Double.MAX_VALUE);
        btnAplicar.setMaxWidth(Double.MAX_VALUE);
        btnReset.setMaxWidth(Double.MAX_VALUE);
        comboFiltros.setMaxWidth(Double.MAX_VALUE);

        btnAgregar.setOnAction(e -> agregar(pipeline));

        btnAplicar.setOnAction(e -> pipeline.aplicar());
        btnReset.setOnAction(e -> pipeline.reset());

        getChildren().addAll(comboFiltros, btnAgregar, btnAplicar, btnReset);
    }

    private void agregar(Pipeline pipeline){
        String filtro = comboFiltros.getValue();
        if (filtro == null) return;

        if ("Brillo".equals(filtro)) {
            Dialog<Integer> dialog = new Dialog<>();
            dialog.setTitle("Brillo");

            Slider slider = new Slider(-100, 100, 0);
            slider.setShowTickLabels(true);

            dialog.getDialogPane().setContent(slider);
            dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

            dialog.setResultConverter(btn -> {
                if (btn == ButtonType.OK) return (int) slider.getValue();
                return null;
            });

            dialog.showAndWait().ifPresent(valor ->{
                pipeline.agregar("Brillo",valor);
        });
        } else {
            pipeline.agregar(filtro);
        }
    }
}