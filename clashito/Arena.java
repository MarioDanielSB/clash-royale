package clashito;
import java.util.ArrayList;
import java.util.List;

public class Arena {
    private String nombre;
    private List<Torre> torres;

    public Arena(String nombre) {
        this.nombre = nombre;
        this.torres = new ArrayList<>();


        torres.add(new Torre("Torre del Rey", 5000, 250));
        torres.add(new Torre("Torre de la Corona Izquierda", 3000, 150));
        torres.add(new Torre("Torre de la Corona Derecha", 3000, 150));
    }

    public void mostrarInfo() {
        System.out.println("Arena: " + nombre);
        System.out.println("Tiene las siguientes torres:");
        for (Torre t : torres) {
            System.out.println(" - " + t.getTipo() + " con " + t.getVida() + " de vida");
        }
    }

    public void batalla() {
        System.out.println("¡Comienza la batalla en " + nombre + "!");
        for (Torre t : torres) {
            t.atacar();
        }
    }
}


