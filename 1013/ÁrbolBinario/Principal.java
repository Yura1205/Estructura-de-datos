public class Principal {
    public static void main(String[] args) {
        try {
            ArbolBinario arbol;
            Nodo a1, a2, a, b;
            a1 = ArbolBinario.nuevoArbol(null, "Maria", null);
            a2 = ArbolBinario.nuevoArbol(null, "Rodrigo", null);
            a = ArbolBinario.nuevoArbol(a1, "Esperanza2", a2);
            a1 = ArbolBinario.nuevoArbol(null, "Anyora", null);
            a2 = ArbolBinario.nuevoArbol(null, "Abel", null);
            b = ArbolBinario.nuevoArbol(a1, "M Jesus", a2);
            a = ArbolBinario.nuevoArbol(a, "Esperanza1", b);
            arbol = new ArbolBinario(a);
            ArbolBinario.dibujar("",false, arbol.raiz);
            /*System.out.println("Recorrido PreOrden: ");
            ArbolBinario.preorden(arbol.raiz);
            System.out.println("\nRecorrido EnOrden: ");
            ArbolBinario.inorden(arbol.raiz);
            System.out.println("\nRecorrido PostOrden: ");
            ArbolBinario.postorden(arbol.raiz);
            System.out.println("\nNúmero de nodos: "+ ArbolBinario.numNodos(arbol.raiz));
            */
        } catch (Exception t) {
            System.out.println("Ha ocurrido la excepción: " + t);
        }
    }
}
