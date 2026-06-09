package imagefilter.ui;

import imagefilter.Pipeline;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.util.function.Consumer;

public class Sidebar extends VBox{
    private final ComboBox<String> comboFiltros = new ComboBox<String>();
    private final Slider sliderBrillo = new Slider(-100,100,0);

//    uso patron observer asi cuando algo se actualiza ( agrego un filtro por ej) se envia a app que gestiona el resto
    public Sidebar(Pipeline pipeline){
        comboFiltros.getItems().addAll("Desaturar", "Invertir", "Brillo");
        sliderBrillo.setVisible(false);

        comboFiltros.setOnAction(e ->
                sliderBrillo.setVisible("Brillo".equals(comboFiltros.getValue()))
        );

        Button btnAgregar = new Button("Agregar");
        Button btnAplicar = new Button("Aplicar");
        Button btnReset   = new Button("Reset");

        btnAgregar.setOnAction(e -> agregar(pipeline));

        btnAplicar.setOnAction(e -> pipeline.aplicar());
        btnReset.setOnAction(e -> pipeline.reset());

        getChildren().addAll(comboFiltros, sliderBrillo, btnAgregar, btnAplicar, btnReset);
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
                System.out.println(valor);
                pipeline.agregar("Brillo",valor);
        });
        } else {
            pipeline.agregar(filtro);
        }
    }
}