public class ArbolBinarioBusqueda extends ArbolBinario {
    
	public ArbolBinarioBusqueda() {
		super();
	}

    public Nodo buscar(Object valor) {
        Comparador v = (Comparador) valor;
        if (raiz != null) {
            if (v.equals(raiz.valorNodo())) {
                return raiz;
            } else if (v.menorQue(raiz.valorNodo())) {
                raiz.izdo.buscar(valor);)
            } else { // mayor

            }
        }
    }
}