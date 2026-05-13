public class PilaLineal {
    private static final int TamPila =100;
    public Object [] pila;
    public int cima;

    public PilaLineal() {
        pila = new Object[TamPila];
        cima = -1;
    }

    public boolean pilaVacia () {
        return cima == -1;
    }

    public boolean pilaLlena () {
        return cima == TamPila -1;
    }

    public void limpiarPila () {
        cima = -1;
    }

    public void insertar (Object elemento) throws Exception {
        if (pilaLlena()) {
            throw new Exception("Desbordamiento pila"); 
        }
        cima++;
        pila[cima] = elemento;
    }

    public Object quitar () throws Exception {
        if (pilaVacia()) {
            throw new Exception("Pila vacía, no se puede extraer."); 
        }
        Object aux = pila[cima]; 
        cima--;
        return aux;
    }

    public Object cimaPila () throws Exception {
        if (pilaVacia()) {
            throw new Exception("Pila vacía, no se puede obtener la cima"); 
        }
        return pila[cima];
     }
}