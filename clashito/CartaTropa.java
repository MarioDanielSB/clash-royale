package clashito;

public class CartaTropa extends Carta {
    private int daño;
    private int vida;

    public CartaTropa(String rareza, int costeElixir, int nivel, String descripcionCarta, boolean evolucion, int daño, int vida) {
        super(rareza, costeElixir, nivel, descripcionCarta, evolucion);
        this.daño = daño;
        this.vida = vida;
    }

    public int getDaño() {
        return daño;
    }

    public int getVida() {
        return vida;
    }
}
