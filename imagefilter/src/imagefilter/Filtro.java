package imagefilter;

public class Filtro {
    public final TipoFiltro tipo;
    public final int valor;

    // para todos
    public Filtro(TipoFiltro tipo) {
        this.tipo = tipo;
        this.valor = 0;
    }

    // para el brillo
    public Filtro(TipoFiltro tipo, int valor) {
        this.tipo = tipo;
        this.valor = valor;
    }

    @Override
    public String toString() {
        return tipo == TipoFiltro.BRILLO ? "Brillo: " + valor : nombre();
    }

    public String nombre() {
        return switch (tipo) {
            case DESATURAR -> "Desaturar";
            case INVERTIR  -> "Invertir";
            case BRILLO    -> "Brillo";
            case REALCE    -> "Realce";
            case DIFUMINADO -> "Difuminado";
            case BORDES    -> "Bordes";
        };
    }
}