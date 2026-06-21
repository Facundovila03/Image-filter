package imagefilter;

public record Filtro(TipoFiltro tipo, int valor) {

    public Filtro(TipoFiltro tipo) {
        this(tipo, 0);
    }

    @Override
    public String toString() {
        return tipo.needsValue() ? tipo.nombre() + ": " + valor : tipo.nombre();
    }
}