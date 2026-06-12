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
    private Runnable onInicio;
    private Runnable onFin;

    private int[] pixeles;
    private int width;
    private int height;


    public Pipeline(){ pipeline = new ArrayList<>(); }

    public void setImagen(int[] pixeles, int width, int height) {
        this.pixeles = pixeles;
        this.width = width;
        this.height = height;
    }

    public void setOnAgregar(Consumer<String> onAgregar){ this.onAgregar = onAgregar; }

    public void setOnAplicar(Consumer<int[]> onAplicar) { this.onAplicar = onAplicar; }

    public void setOnReset(Runnable onReset) { this.onReset = onReset; }

    public void setOnInicio(Runnable onInicio) { this.onInicio = onInicio; }

    public void setOnFin(Runnable onFin) { this.onFin = onFin; }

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
        if (pipeline.isEmpty()) return;

        if (onInicio != null) onInicio.run();

        Thread hilo = new Thread(() -> {
            Object pixelesClj = convertirPixeles();
            Object filtrosClj = convertirFiltros();
            Object resultado = clojureExec(pixelesClj, filtrosClj);

            int[] pixelesResultado = convertirAInt(resultado);
            this.pixeles = pixelesResultado;

            if (onAplicar != null) onAplicar.accept(pixelesResultado);
            if (onFin != null) onFin.run();
        });

        hilo.setDaemon(true);
        hilo.start();
    }

//  Clojure necesita un persistentVector, no un arreglo de java, y ese pV no puede tener ints tiene que tener Objects
    private PersistentVector convertirPixeles(){
        Object[] boxed = new Object[pixeles.length];
        for (int i = 0; i < pixeles.length; i++) {
            boxed[i] = pixeles[i];
        }
        return PersistentVector.create(boxed);
    }

//  lo mismo q arriba, apply-pipeline espera una lista  demapas [{:id :invertir}] y nosotros tenemos List<String>
    private PersistentVector convertirFiltros(){
        Object[] filtros = new Object[pipeline.size()];
        for (int i = 0; i < pipeline.size(); i++) {
            var filtroValor = pipeline.get(i).split(":");
            String nombre = filtroValor[0].trim().toLowerCase(); // Brillo: 5 -> brillo
            if (nombre.equals("brillo")){
                int valor = Integer.parseInt(filtroValor[1].trim());
                filtros[i] =RT.map(
                        Keyword.intern("id"), Keyword.intern("brillo"),
                        Keyword.intern("value"),(long)valor // clojure siempre espera longs
                );
            }else{
                filtros[i]= RT.map(Keyword.intern("id"),Keyword.intern(nombre));
            }
        }
        return PersistentVector.create(filtros);
    }

    private Object clojureExec(Object pixelsClj,Object filtrosClj){
        //estas dos lineas cargan el namespace de de clojure, es como "importar clojure"
        IFn require = Clojure.var("clojure.core","require");
        require.invoke(Clojure.read("imagefilter.pipeline"));

        // me guardo una referencia a mi funcion apply-pipeline en el archivo pipeline de clj y la invoco
        IFn applypipeline =Clojure.var("imagefilter.pipeline", "apply-pipeline");
        return applypipeline.invoke(filtrosClj,pixelsClj,width,height);
    }

//  converitmos de vuelta a int para guardar en el pipeline
    private int[] convertirAInt(Object res){
        PersistentVector persistentRes  = (PersistentVector) res;
        int[] pixelsRes = new int[persistentRes.size()];
        for (int i = 0; i < persistentRes.size(); i++) {
            pixelsRes[i] = ((Long) persistentRes.nth(i)).intValue();
        }
        return pixelsRes;
    }

    public int getWidth() { return width; }

    public int getHeight() { return height; }
}