package clashito;
import org.jetbrains.annotations.NotNull;

import java.util.Date;


public class Jugador {
    private String nombreUsuario;
    private int nivel;
    private boolean enunClan;
    private String nombreClan;
    private Date cuentaCreacion;
    private int maxTrofeos;
    private int actualTrofeos;
    private int oro;
    private int gemas;
    private int arena;
    private int cantidadCartas;

    public Jugador(String nombreUsuario, int nivel, boolean enunClan, String nombreClan, Date cuentaCreacion, int maxTrofeos, int actualTrofeos, int oro, int gemas, int arena, int cantidadCartas) {
        this.nombreUsuario = nombreUsuario;
        this.nivel = nivel;
        this.enunClan = enunClan;
        this.nombreClan = nombreClan;
        this.cuentaCreacion = cuentaCreacion;
        this.maxTrofeos = maxTrofeos;
        this.actualTrofeos = actualTrofeos;
        this.oro = oro;
        this.gemas = gemas;
        this.arena = arena;
        this.cantidadCartas = cantidadCartas;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public int getNivel() {
        return nivel;
    }

    public boolean isEnunClan() {
        return enunClan;
    }

    public String getNombreClan() {
        return nombreClan;
    }

    public Date getCuentaCreacion() {
        return cuentaCreacion;
    }

    public int getMaxTrofeos() {
        return maxTrofeos;
    }

    public int getActualTrofeos() {
        return actualTrofeos;
    }

    public int getOro() {
        return oro;
    }

    public int getGemas() {
        return gemas;
    }

    public int getArena() {
        return arena;
    }

    public int getCantidadCartas() {
        return cantidadCartas;
    }
    public void usarCarta(@NotNull Carta carta) {
        System.out.println("Jugador " + nombreUsuario + " usó la carta " + carta.getDescripcionCarta() + " en batalla.");
    }

}

