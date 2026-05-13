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
}
