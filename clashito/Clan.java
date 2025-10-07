package clashito;

import java.util.Date;

public class Clan {
    private int cantidadUsuario;
    private String nombreClan;
    private String lider;
    private String coLider;
    private Date creacionClan;
    private int nivelClan;
    private String descripcionClan;

    public Clan(int cantidadUsuario, String nombreClan, String lider, String coLider, Date creacionClan, int nivelClan, String descripcionClan) {
        this.cantidadUsuario = cantidadUsuario;
        this.nombreClan = nombreClan;
        this.lider = lider;
        this.coLider = coLider;
        this.creacionClan = creacionClan;
        this.nivelClan = nivelClan;
        this.descripcionClan = descripcionClan;
    }

    public int getCantidadUsuario() {
        return cantidadUsuario;
    }

    public String getNombreClan() {
        return nombreClan;
    }

    public String getLider() {
        return lider;
    }

    public String getCoLider() {
        return coLider;
    }

    public Date getCreacionClan() {
        return creacionClan;
    }

    public int getNivelClan() {
        return nivelClan;
    }

    public String getDescripcionClan() {
        return descripcionClan;
    }
}
