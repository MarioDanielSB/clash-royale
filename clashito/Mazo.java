package clashito;



public class Mazo extends Carta {
    public Mazo(String rareza, int costeElixir, int nivel, String descripcionCarta, boolean evolucion) {
        super(rareza, costeElixir, nivel, descripcionCarta, evolucion);
    }


    @Override
    public String getRareza() {
        return super.getRareza();
    }

    @Override
    public int getCosteElixir() {
        return super.getCosteElixir();
    }

    @Override
    public int getNivel() {
        return super.getNivel();
    }

    @Override
    public String getDescripcionCarta() {
        return super.getDescripcionCarta();
    }

    @Override
    public boolean isEvolucion() {
        return super.isEvolucion();
    }



}

