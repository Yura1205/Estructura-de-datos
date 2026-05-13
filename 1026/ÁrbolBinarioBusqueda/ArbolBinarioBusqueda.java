public class ArbolBinarioBusqueda extends ArbolBinario {
    
	public ArbolBinarioBusqueda() {
		super();
	}

    public Nodo buscar(Object valor) {
        return buscar(raiz, (Comparador) valor);
    }

    public Nodo buscar(Nodo r, Comparador v) {
        if (r == null) {
            return null;
        } else if (v.igualQue(r.dato)) {
                return r;
        } else if (v.menorQue(r.dato)) {
            return buscar(r.subarbolIzdo(),v);
        } else { // mayor
            return buscar(r.subarbolDcho(),v);
        }
    }

    public Nodo BuscarIterativo (Object valor) {
        Comparador v = (Comparador)valor;
        Nodo r = raiz;
        Boolean encontrado = false;
        while (!encontrado && r != null) {
            if (v.equals(r.dato)) {
                encontrado = true;
            } else if (v.menorQue(r.dato)) {
                r = r.subarbolIzdo();
            } else {
                r = r.subarbolDcho();
            }
        }
        return r;
    }

    public void insertar (Object valor) {
        raiz = insertar (raiz, (Comparador)valor);
    }

    public Nodo insertar (Nodo r, Comparador v) {
        if (r == null) {
            r = new Nodo(v);
        } else if (v.menorQue(r.dato)) {
            r.ramaIzdo(insertar(r.subarbolIzdo(), v));
        } else if (v.mayorQue(r.dato)) {
            r.ramaDcho(insertar(r.subarbolDcho(), v));
        }
        return r;
    }

    public void eliminar(Object valor) {
        raiz = eliminar (raiz, (Comparador) valor);
    }

    public Nodo eliminar (Nodo r, Comparador v) {
        if (v.menorQue(r.dato)) {
            r.ramaIzdo(eliminar (r.subarbolIzdo(), v));
        } else if (v.mayorQue(r.dato)) {
            r.ramaDcho(eliminar (r.subarbolDcho(), v));
        } else {
            if ( r.subarbolIzdo() == null) {
                r = r.subarbolDcho();
            } else if (r.subarbolDcho() == null) {
                    r = r.subarbolIzdo();
            } else {
                Nodo a = r;
                Nodo p = r.subarbolIzdo();
                while (p.subarbolDcho() != null) {
                    a = p;
                    p = p.subarbolDcho();
                }
                r.dato = p.dato;
                //a = eliminar(p, (Comparador)p.dato);
                if (a == r) {
			        a.ramaIzdo(p.subarbolIzdo());
                } else {
			        a.ramaDcho(p.subarbolIzdo());
                }
            }
        }
        return r;
    }
}
