public class ListaDE {
    Nodo primero;

    public ListaDE() {
        primero = null;
    }

    public ListaDE insertarCabeza(int entrada) {
        Nodo n = new Nodo(entrada);
        n.siguiente = primero;
        if (primero != null)
            primero.anterior = n;
        primero = n;
        return this;
    }

    public ListaDE insertarDespues(Nodo anterior, int entrada) {
        // anterior debe ser distinto de null
        Nodo n = new Nodo(entrada);
        n.anterior = anterior;
        n.siguiente = anterior.siguiente;
        if (anterior.siguiente != null)
            anterior.siguiente.anterior = n;
        anterior.siguiente = n;
        return this;
    }

    public ListaDE eliminar(int entrada) {
        Nodo n = primero;
        while (n != null) {
            if (n.getDato() == entrada)
                break;
            n = n.siguiente;
        }
        // eliminar en si
        if (n != null) {
            if (n.anterior != null) {
                n.anterior.siguiente = n.siguiente;
                if (n.siguiente != null)
                    n.siguiente.anterior = n.anterior;
            } else {
                primero = primero.siguiente;
                primero.anterior = null;
            }
        }
        return this;
    }

    public void visualizar() {
        int i = 1;
        for(Nodo n = primero; n != null;n = n.siguiente) {
            System.out.print(n.getDato());
            System.out.print((i++%15!=0?" ":"\n"));
        }
    }
}
