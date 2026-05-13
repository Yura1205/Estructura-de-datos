public class ListaCircular {
    Nodo primero;

    public ListaCircular () {
        primero = null;
    }

    public ListaCircular insertar(int entrada) {
        Nodo n = new Nodo(entrada);
        if (primero != null) {
            n.enlace = primero.enlace;
            primero.enlace = n;
        }
        primero = n;
        return this;
    }

    public void eliminar (int entrada) {
        Nodo n = primero;
        if (n == null) return;
        if (entrada == primero.dato) {
            if (n.enlace == primero) {
                primero = null;
                return;
            } else {
                while ( n.enlace != primero) n = n.enlace;
                n.enlace = n.enlace.enlace;
                primero = primero.enlace;
            }
            return;
        }
        while ( n.enlace != primero) {
            if (n.enlace.dato == entrada ) {
                //eliminar
                n.enlace = n.enlace.enlace;
                break;
            }
            n = n.enlace;
        }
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
