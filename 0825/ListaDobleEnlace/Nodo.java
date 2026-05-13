public class Nodo {
    private int dato;
    public Nodo anterior;
    public Nodo siguiente;

    public Nodo(int elemento) {
        dato = elemento;
        anterior = siguiente = null;
    }

    public int getDato() {
        return dato;
    }
}