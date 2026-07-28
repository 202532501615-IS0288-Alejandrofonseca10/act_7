public class Jugador {
    private int id;
    private String nombre;
    private int puntos;

    public Jugador(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.puntos = 0;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntos() {
        return puntos;
    }

    public void agregarPuntos(int cantidad) {
        this.puntos += cantidad;
    }

    @Override
    public String toString() {
        return "Jugador #" + id + " [" + nombre + "] - Puntos: " + puntos;
    }
}