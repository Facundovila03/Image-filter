package imagefilter;

import clojure.java.api.Clojure;
import clojure.lang.*;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Pipeline {
    private List<Filtro> pipeline = new ArrayList<>();
    private Consumer<String> onAgregar;
    private Consumer<int[]> onAplicar;
    private Runnable onReset;
    private Runnable onInicio;
    private Runnable onFin;
    private Consumer<int[]> onResetImagen;

    private int[] pixelesOriginal;
    private int[] pixeles;
    private int width;
    private int height;

    public void setImagen(int[] pixeles, int width, int height) {
        this.pixeles = pixeles;
        this.pixelesOriginal = pixeles.clone();
        this.width = width;
        this.height = height;
    }

    public void setOnAgregar(Consumer<String> onAgregar) { this.onAgregar = onAgregar; }

    public void setOnAplicar(Consumer<int[]> onAplicar)  { this.onAplicar = onAplicar; }

    public void setOnReset(Runnable onReset)             { this.onReset = onReset; }

    public void setOnInicio(Runnable onInicio)           { this.onInicio = onInicio; }

    public void setOnFin(Runnable onFin)                 { this.onFin = onFin; }

    public void agregar(TipoFiltro tipo) {
        Filtro filtro = new Filtro(tipo);
        pipeline.add(filtro);
        if (onAgregar != null) onAgregar.accept(filtro.toString());
    }

    public void agregar(TipoFiltro tipo, int valor) {
        Filtro filtro = new Filtro(tipo, valor);
        pipeline.add(filtro);
        if (onAgregar != null) onAgregar.accept(filtro.toString());
    }
    
    public void eliminar(String nombre) {
        for (int i = 0; i < pipeline.size(); i++) {
            if (pipeline.get(i).toString().equals(nombre)) {
                pipeline.remove(i);
                return;
            }
        }
    }

    public void reset() {
        pipeline.clear();
        if (pixelesOriginal != null) {
            this.pixeles = pixelesOriginal.clone();
        }
        if (onReset != null) onReset.run();
        if (onResetImagen != null && pixelesOriginal != null) {
            onResetImagen.accept(pixelesOriginal.clone());
        }
    }

    public void aplicar() {
        if (pixeles == null) return;
        if (pipeline.isEmpty()) return;

        if (onInicio != null) onInicio.run();

        Thread hilo = new Thread(() -> {
            try {
                Object pixelesClj = convertirPixeles();
                Object filtrosClj = convertirFiltros();
                Object resultado  = clojureExec(pixelesClj, filtrosClj);

                int[] pixelesResultado = convertirAInt(resultado);
                this.pixeles = pixelesResultado;

                if (onAplicar != null) onAplicar.accept(pixelesResultado);
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (onFin != null) onFin.run();
            }
        });
        hilo.setDaemon(true);
        hilo.start();
    }

    private PersistentVector convertirPixeles() {
        Object[] boxed = new Object[pixeles.length];
        for (int i = 0; i < pixeles.length; i++) boxed[i] = pixeles[i];
        return PersistentVector.create(boxed);
    }

    private PersistentVector convertirFiltros() {
        Object[] filtros = new Object[pipeline.size()];
        for (int i = 0; i < pipeline.size(); i++) {
            Filtro f = pipeline.get(i);
            String id = f.tipo().name().toLowerCase();
            if (f.tipo() == TipoFiltro.BRILLO) {
                filtros[i] = RT.map(
                        Keyword.intern("id"),    Keyword.intern("brillo"),
                        Keyword.intern("value"), (long) f.valor()
                );
            } else {
                filtros[i] = RT.map(Keyword.intern("id"), Keyword.intern(id));
            }
        }
        return PersistentVector.create(filtros);
    }

    private Object clojureExec(Object pixelsClj, Object filtrosClj) {
        IFn require = Clojure.var("clojure.core", "require");
        require.invoke(Clojure.read("imagefilter.pipeline"));
        IFn applyPipeline = Clojure.var("imagefilter.pipeline", "apply-pipeline");
        return applyPipeline.invoke(filtrosClj, pixelsClj, width, height);
    }

    private int[] convertirAInt(Object res) {
        PersistentVector pv = (PersistentVector) res;
        int[] result = new int[pv.size()];
        for (int i = 0; i < pv.size(); i++) result[i] = ((Long) pv.nth(i)).intValue();
        return result;
    }

    public int getWidth()  { return width; }
    public int getHeight() { return height; }

    public void setOnResetImagen(Consumer<int[]> onResetImagen) { this.onResetImagen = onResetImagen; }

    public void confirmarGuardado() {
        if (pixeles != null) {
            this.pixelesOriginal = pixeles.clone();
        }
    }
}
