package clashito;


public class Torre {
    private String tipo;
    private int vida;
    private int dano;

    public Torre(String tipo, int vida, int dano) {
        this.tipo = tipo;
        this.vida = vida;
        this.dano = dano;
    }

    public void atacar() {
        System.out.println(tipo + " ataca causando " + dano + " puntos de daño.");
    }


    public String getTipo() {
        return tipo;
    }

    public int getVida() {
        return vida;
    }
}

