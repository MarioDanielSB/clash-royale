package clashito;
import java.util.Date;

public class Main {
    public static void main(String[] args) {


        Jugador jugador = new Jugador(
                "Pepe",
                12,
                true,
                "Los Épicos",
                new Date(),
                5500,
                5200,
                12000,
                500,
                10,
                98
        );


        Carta montapuercos = new CartaTropa(
                "Épica",
                4,
                11,
                "Montapuercos",
                false,
                300,
                800
        );


        Arena arena = new Arena("Arena Legendaria");


        arena.mostrarInfo();
        System.out.println();


        jugador.usarCarta(montapuercos);
        System.out.println();


        arena.batalla();
    }
}

