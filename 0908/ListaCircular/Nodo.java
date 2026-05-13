public class Nodo {
    int dato;
    Nodo enlace;

    public Nodo(int entrada) {
        dato = entrada;
        enlace = this;
    }
}