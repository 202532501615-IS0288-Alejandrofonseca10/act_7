public class Main {
    public static void main(String[] args) {
        // Inicializar simulador con un límite de 21 puntos para eliminación
        SimuladorJuego juego = new SimuladorJuego(21);

        // Registro de participantes
        juego.agregarJugador("Carlos");
        juego.agregarJugador("María");
        juego.agregarJugador("Andrés");
        juego.agregarJugador("Lucía");
        juego.agregarJugador("Felipe");

        // Ejecutar simulación
        juego.iniciarSimulacion();
    }
}