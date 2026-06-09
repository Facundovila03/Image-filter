package imagefilter;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Pipeline {
    private List<String> pipeline = null;
    private Consumer<String> onAgregar;

    public Pipeline(){
        //llamar a crearpipeline en clojure
        pipeline = new ArrayList<>();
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
        System.out.println("aplicando pipeline");
    }

    public List<String> getPipeline(){
        return pipeline;
    }
}