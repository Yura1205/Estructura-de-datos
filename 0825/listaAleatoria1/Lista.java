public class Lista {
    protected Nodo primero, ultimo;

	public Lista() {
		primero = null;
		ultimo = null;
	}

    public Lista insertarCabeza(int entrada) {
		Nodo nuevo = new Nodo(entrada);
		nuevo.enlace = primero;
		primero = nuevo;
		if (ultimo == null)
			ultimo = primero;
		return this;
	}

	public Lista insertarUltimo(int elemento) {
		if (ultimo != null) {
			ultimo.enlace = new Nodo(elemento);
			ultimo = ultimo.enlace;
		} else {
			ultimo = new Nodo(elemento);
			primero = ultimo;	
		}
		return this;
	}

    public void visualizar() {
		Nodo n;
		int k = 0;
		n = primero;
		while (n != null) {
			System.out.print(n.dato + " ");
			n = n.enlace;
			k++;
			System.out.print((k % 15 != 0 ? " " : "\n"));
		}
	}

	public Nodo buscar(int buscado) {
		for (Nodo aux = primero; aux != null; aux = aux.enlace) {
			if ( aux.dato == buscado) {
				return aux;
			}
		}
		return null;
	}

	public Nodo buscarPosicion(int posicion) {
		for (Nodo aux = primero; aux != null; aux = aux.enlace) {
			if ( posicion ==  1) {
				return aux;
			} else {
				posicion--;
			}
		}
		return null;
	}

	public void eliminar (int elemento) {
		Nodo n = primero;
		Nodo anterior = null;
		for (; n != null; n = n.enlace) {
			if (elemento == n.dato) {
				break;
			} else {
				anterior = n;
			}
		}
		// eliminar en si
		if (n != null) {
			if (anterior != null) {
				anterior.enlace = n.enlace;
			} else {
				primero = n.enlace;
			}
		}
	}

	public void insertarOrdenado(int elemento) {
		Nodo nuevo = new Nodo(elemento) ;
		Nodo anterior = null;
		Nodo n = primero;
		while (n != null) {
			if (n.dato == elemento) {
				return;
			} else if (n.dato < elemento) {
				anterior = n;
				n = n.enlace;
			} else { // n.dato > elemento
				break;
			}
		}
		if (anterior == null) {
			nuevo.enlace = primero;
			primero = nuevo;
		} else {
			nuevo.enlace = anterior.enlace;
			anterior.enlace = nuevo;
		}
	}
}
