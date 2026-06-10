package imagefilter;

import clojure.java.api.Clojure;
import clojure.lang.*;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Pipeline {
    private List<String> pipeline = null;
    private Consumer<String> onAgregar;
    private Consumer<int[]> onAplicar;
    private Runnable onReset;

    private int[] pixeles;
    private int width;
    private int height;


    public Pipeline(){
        pipeline = new ArrayList<>();
    }

    public void setImagen(int[] pixeles, int width, int height) {
        this.pixeles = pixeles;
        this.width = width;
        this.height = height;
    }

    public void setOnAgregar(Consumer<String> onAgregar){
        this.onAgregar = onAgregar;
    }

    public void setOnAplicar(Consumer<int[]> onAplicar) { this.onAplicar = onAplicar; }

    public void agregar(String filtro){
        pipeline.add(filtro);
        onAgregar.accept(filtro);
    }

    public void agregar(String filtro, int valor){
        String nombre = filtro+": "+valor;
        pipeline.add(nombre);
        onAgregar.accept(nombre);
    }

    public void eliminar(String filtro){
        pipeline.remove(filtro);
//        me comunico con clojure
    }
    public void eliminar(String filtro, int valor){
        pipeline.remove(filtro +": "+ valor);
    }

    public void reset(){
        pipeline.clear();
        onReset.run();
    }

    public void aplicar(){
        if (pixeles == null) return;
        if(pipeline.isEmpty()) return;

        IFn require = Clojure.var("clojure.core", "require");
        require.invoke(Clojure.read("imagefilter.pipeline"));

        Object[] boxed = new Object[pixeles.length];
        for (int i = 0; i < pixeles.length; i++) {
            boxed[i] = pixeles[i];
        }
        Object pixelsClj = PersistentVector.create(boxed);

        Object[] filtrosArray = new Object[pipeline.size()];
        for (int i = 0; i < pipeline.size(); i++) {
            String nombre = pipeline.get(i).split(":")[0].trim().toLowerCase();

            if (nombre.equals("brillo")) {
                int valor = Integer.parseInt(pipeline.get(i).split(":")[1].trim());
                filtrosArray[i] = RT.map(
                        Keyword.intern("id"), Keyword.intern("brillo"),
                        Keyword.intern("value"),(long) valor
                );
            } else {
                filtrosArray[i] = RT.map(Keyword.intern("id"), Keyword.intern(nombre));
            }
        }
        Object pipelineClj = PersistentVector.create(filtrosArray);
        IFn applyPipeline = Clojure.var("imagefilter.pipeline", "apply-pipeline");
        Object resultado = applyPipeline.invoke(pipelineClj, pixelsClj, width, height);

        PersistentVector resultadoVec = (PersistentVector) resultado;
        int[] pixelesResultado = new int[resultadoVec.size()];
        for (int i = 0; i < resultadoVec.size(); i++) {
            pixelesResultado[i] = ((Long) resultadoVec.nth(i)).intValue();
        }
        this.pixeles = pixelesResultado;
        if (onAplicar != null) onAplicar.accept(pixelesResultado);
    }

    public List<String> getPipeline(){
        return pipeline;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setOnReset(Runnable onReset) {
        this.onReset = onReset;
    }
}