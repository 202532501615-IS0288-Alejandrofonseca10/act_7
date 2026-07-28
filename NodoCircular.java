public class NodoCircular {
    private Jugador dato;
    private NodoCircular siguiente;

    public NodoCircular(Jugador dato) {
        this.dato = dato;
        this.siguiente = this; // Inicialmente apunta a sí mismo
    }

    public Jugador getDato() {
        return dato;
    }

    public void setDato(Jugador dato) {
        this.dato = dato;
    }

    public NodoCircular getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoCircular siguiente) {
        this.siguiente = siguiente;
    }
}