import java.util.Random;

public class SimuladorJuego {
    private ListaCircular listaJugadores;
    private int limitePuntos;
    private Random random;
    private int contadorId;

    public SimuladorJuego(int limitePuntos) {
        this.listaJugadores = new ListaCircular();
        this.limitePuntos = limitePuntos;
        this.random = new Random();
        this.contadorId = 1;
    }

    public void agregarJugador(String nombre) {
        Jugador j = new Jugador(contadorId++, nombre);
        listaJugadores.insertarJugador(j);
    }

    public void iniciarSimulacion() {
        if (listaJugadores.getTamanio() < 2) {
            System.out.println("Se necesitan al menos 2 jugadores para iniciar la ronda.");
            return;
        }

        System.out.println("=================================================");
        System.out.println("      ¡INICIA EL JUEGO DE CARTAS 'LA RONDA'!    ");
        System.out.println("      Límite de eliminación: " + limitePuntos + " puntos");
        System.out.println("=================================================\n");

        int ronda = 1;

        while (listaJugadores.getTamanio() > 1) {
            System.out.println("\n*** RONDA " + ronda + " ***");
            listaJugadores.mostrarEstadoMesa();

            Jugador jugadorActual = listaJugadores.getActual().getDato();
            int cartaObtenida = random.nextInt(10) + 1; // Puntos entre 1 y 10
            
            System.out.println("\nTURNO DE: " + jugadorActual.getNombre());
            System.out.println(" Saca una carta de: " + cartaObtenida + " puntos.");
            
            jugadorActual.agregarPuntos(cartaObtenida);
            System.out.println(" Total acumulado: " + jugadorActual.getPuntos() + " puntos.");

            // Lógica de eliminación si excede el límite
            if (jugadorActual.getPuntos() >= limitePuntos) {
                System.out.println("\n  ¡" + jugadorActual.getNombre() + " ha superado los " 
                                   + limitePuntos + " puntos y ha sido ELIMINADO!");
                listaJugadores.eliminarJugadorActual();
            } else {
                listaJugadores.avanzarTurno();
            }

            ronda++;
            try {
                Thread.sleep(800); // Pausa breve para simular tiempo real
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        // Ganador
        System.out.println("\n=================================================");
        Jugador ganador = listaJugadores.getActual().getDato();
        System.out.println("  ¡EL GANADOR DE 'LA RONDA' ES: " + ganador.getNombre().toUpperCase() + "!");
        System.out.println("=================================================");
    }
}