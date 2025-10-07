package clashito;

public abstract class Carta {
    private String rareza;
    private int costeElixir;
    private int nivel;
    private String descripcionCarta;
    private boolean evolucion;

    public Carta(String rareza, int costeElixir, int nivel, String descripcionCarta, boolean evolucion) {
        this.rareza = rareza;
        this.costeElixir = costeElixir;
        this.nivel = nivel;
        this.descripcionCarta = descripcionCarta;
        this.evolucion = evolucion;
    }


    public String getRareza() {
        return rareza;
    }

    public int getCosteElixir() {
        return costeElixir;
    }

    public int getNivel() {
        return nivel;
    }

    public String getDescripcionCarta() {
        return descripcionCarta;
    }

    public boolean isEvolucion() {
        return evolucion;
    }




}
