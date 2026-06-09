package imagefilter;

import clojure.lang.PersistentVector;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Pipeline {
    private List<String> pipeline = null;
    private Consumer<String> onAgregar;
    private int[] pixeles;
    private int width;
    private int height;


    public Pipeline(){
        //llamar a crearpipeline en clojure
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

    public void agregar(String filtro){
        pipeline.add(filtro);
//        me comunico con clojure
        onAgregar.accept(filtro);
        System.out.println("agregando " + filtro +" al pipeline");
    }

    public void agregar(String filtro, int valor){
        pipeline.add(filtro+": "+valor);
        onAgregar.accept(filtro);
        System.out.println("agregando "+ filtro +" al pipeline con valor: "+valor );
    }

    public void eliminar(String filtro){
        pipeline.remove(filtro);
//        me comunico con clojure
        System.out.println("eliminando " + filtro + " del pipeline");
    }

    public void reset(){
        pipeline.clear();
//        me comunico con clojure
        System.out.println("reseteando el pipeline");
    }

    public void aplicar(){
        if (pixeles == null) return;
        PersistentVector imagenRGB = convertirAListaRGB();
        // tengo que llamar a clojure con imagen
        System.out.println("aplicando pipeline");
    }

    public List<String> getPipeline(){
        return pipeline;
    }

    private PersistentVector convertirAListaRGB() {
        Object[] filas = new Object[height];
        for (int y = 0; y < height; y++) {
            Object[] fila = new Object[width];
            for (int x = 0; x < width; x++) {
                int pixel = pixeles[y * width + x];
                int r = (pixel >> 16) & 0xFF;
                int g = (pixel >> 8)  & 0xFF;
                int b =  pixel        & 0xFF;
                fila[x] = PersistentVector.create(r, g, b);
            }
            filas[y] = PersistentVector.create(fila);
        }
        return PersistentVector.create(filas);
    }
}