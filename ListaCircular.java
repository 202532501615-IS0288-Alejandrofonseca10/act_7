public class ListaCircular {
    private NodoCircular actual;
    private int tamanio;

    public ListaCircular() {
        this.actual = null;
        this.tamanio = 0;
    }

    public int getTamanio() {
        return tamanio;
    }

    public NodoCircular getActual() {
        return actual;
    }

    public boolean estaVacia() {
        return actual == null;
    }

    // Insertar manteniendo la estructura en anillo
    public void insertarJugador(Jugador jugador) {
        NodoCircular nuevo = new NodoCircular(jugador);

        if (estaVacia()) {
            actual = nuevo;
            actual.setSiguiente(actual); // El único nodo se apunta a sí mismo
        } else {
            // Buscar el último nodo (el anterior al actual) para conectarlo al nuevo
            NodoCircular anterior = obtenerAnteriorAlActual();
            nuevo.setSiguiente(actual);
            anterior.setSiguiente(nuevo);
        }
        tamanio++;
    }

    // Avanzar iterativamente al siguiente nodo
    public void avanzarTurno() {
        if (!estaVacia()) {
            actual = actual.getSiguiente();
        }
    }

    // Retorna el nodo que está justo antes del puntero 'actual'
    private NodoCircular obtenerAnteriorAlActual() {
        if (estaVacia()) return null;

        NodoCircular aux = actual;
        while (aux.getSiguiente() != actual) {
            aux = aux.getSiguiente();
        }
        return aux;
    }

    // Elimina el nodo actual reconectando el 'anterior' con el 'siguiente'
    public Jugador eliminarJugadorActual() {
        if (estaVacia()) {
            return null;
        }

        Jugador eliminado = actual.getDato();

        // Caso base: Solo queda un jugador en la lista
        if (tamanio == 1) {
            actual = null;
        } else {
            // Caso general: Encontrar el anterior y 'puentear' el nodo actual
            NodoCircular anterior = obtenerAnteriorAlActual();
            NodoCircular siguienteNodo = actual.getSiguiente();

            anterior.setSiguiente(siguienteNodo);
            actual = siguienteNodo; // El turno pasa automáticamente al siguiente
        }

        tamanio--;
        return eliminado;
    }

    public void mostrarEstadoMesa() {
        if (estaVacia()) {
            System.out.println("Mesa vacía.");
            return;
        }

        System.out.println("--- JUGADORES EN LA MESA (" + tamanio + ") ---");
        NodoCircular aux = actual;
        do {
            String indicadorActual = (aux == actual) ? " --> [TURNO ACTUAL]" : "";
            System.out.println(" - " + aux.getDato().toString() + indicadorActual);
            aux = aux.getSiguiente();
        } while (aux != actual);
        System.out.println("------------------------------------");
    }
}