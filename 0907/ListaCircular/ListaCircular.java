public class ListaCircular {
    Nodo primero;
    Nodo ultimo;

    public ListaCircular () {
        primero = null;
    }

    public ListaCircular insertarCabeza(int entrada) {
        Nodo n = new Nodo(entrada);
        if (primero != null) {
            n.enlace = primero;
        }
        primero = n;
        return this;
    }

    public void visualizar() {
        Nodo n = primero;
        int i = 1;
        do {
            System.out.print(n.dato);
            System.out.print((i++%15!=0?" ":"\n"));
            n = n.enlace;
        } while(n != primero);
    }
}
