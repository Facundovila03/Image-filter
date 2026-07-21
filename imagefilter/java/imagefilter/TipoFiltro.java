package imagefilter;

public enum TipoFiltro {
    DESATURAR("Desaturar", false),
    INVERTIR("Invertir", false),
    BRILLO("Brillo", true),
    REALCE("Realce", false),
    DIFUMINADO("Difuminado", false),
    BORDES("Bordes", false);

    private final String nombre;
    private final boolean needsValue;

    TipoFiltro(String nombre, boolean needsValue) {
        this.nombre = nombre;
        this.needsValue = needsValue;
    }

    public String nombre() {
        return nombre;
    }

    public boolean needsValue() {
        return needsValue;
    }
}