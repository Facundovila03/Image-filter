package imagefilter;

public record Filtro(TipoFiltro tipo, int valor) {
    // para todos
    public Filtro(TipoFiltro tipo) {
        this(tipo, 0);
    }

    @Override
    public String toString() {
        return tipo == TipoFiltro.BRILLO ? "Brillo: " + valor : nombre();
    }

    public String nombre() {
        return switch (tipo) {
            case DESATURAR -> "Desaturar";
            case INVERTIR -> "Invertir";
            case BRILLO -> "Brillo";
            case REALCE -> "Realce";
            case DIFUMINADO -> "Difuminado";
            case BORDES -> "Bordes";
        };
    }
}