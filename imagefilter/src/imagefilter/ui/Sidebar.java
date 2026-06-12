package imagefilter.ui;

import imagefilter.Pipeline;
import imagefilter.TipoFiltro;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class Sidebar extends VBox {
    private final ComboBox<TipoFiltro> comboFiltros = new ComboBox<>();

    public Sidebar(Pipeline pipeline) {
        comboFiltros.getItems().addAll(TipoFiltro.values());
        getStyleClass().add("sidebar");

        Button btnAgregar = new Button("Agregar");
        Button btnAplicar = new Button("Aplicar");
        Button btnReset   = new Button("Reset");

        btnAgregar.setMaxWidth(Double.MAX_VALUE);
        btnAplicar.setMaxWidth(Double.MAX_VALUE);
        btnReset.setMaxWidth(Double.MAX_VALUE);
        comboFiltros.setMaxWidth(Double.MAX_VALUE);

        btnAgregar.setOnAction(e -> agregar(pipeline));
        btnAplicar.setOnAction(e -> pipeline.aplicar());
        btnReset.setOnAction(e -> pipeline.reset());

        getChildren().addAll(comboFiltros, btnAgregar, btnAplicar, btnReset);
    }

    private void agregar(Pipeline pipeline) {
        TipoFiltro tipo = comboFiltros.getValue();
        if (tipo == null) return;

        if (tipo == TipoFiltro.BRILLO) {
            Dialog<Integer> dialog = new Dialog<>();
            dialog.setTitle("Brillo");

            Slider slider = new Slider(-100, 100, 0);
            slider.setShowTickLabels(true);

            dialog.getDialogPane().setContent(slider);
            dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
            dialog.setResultConverter(btn -> btn == ButtonType.OK ? (int) slider.getValue() : null);

            dialog.showAndWait().ifPresent(valor -> pipeline.agregar(tipo, valor));
        } else {
            pipeline.agregar(tipo);
        }
    }
}