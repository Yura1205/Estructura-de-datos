public class ArbolBinario {
    protected Nodo raiz;

	public ArbolBinario() {
		raiz = null;
	}

	public ArbolBinario(Nodo raiz) {
		this.raiz = raiz;
	}

	public Nodo raizArbol() {
		return raiz;
	}

	// Comprueba el estatus del Árbol
	boolean esVacio() {
		return raiz == null;
	}

	// ...
	public static Nodo nuevoArbol(Nodo ramaIzqda, Object dato, Nodo ramaDrcha) {
		return new Nodo(ramaIzqda, dato, ramaDrcha);
	}

	public static void dibujar(String prefijo, boolean esCola, Nodo n) {
		if (n != null) {
			System.out.println(prefijo + (esCola ? "└── " : "├── ") + n.dato);
			dibujar(prefijo + (esCola ? "    " : "│   "), false, n.subarbolIzdo());
			dibujar(prefijo + (esCola ? "    " : "│   "), true, n.subarbolDcho());
		}
	} 

	public static void preorden(Nodo n) {
		if (n != null) {
			n.visitar();
			preorden(n.subarbolIzdo());
			preorden(n.subarbolDcho());
		}
	}

	public static void enorden(Nodo n) {
		if (n != null) {
			enorden(n.subarbolIzdo());
			n.visitar();
			enorden(n.subarbolDcho());
		}
	}

	public static void postorden(Nodo n) {
		if (n != null) {
			postorden(n.subarbolIzdo());
			postorden(n.subarbolDcho());
			n.visitar();
		}
	}

	public static int numNodos(Nodo n) {
		int cantidad = 0;
		if (n != null) {
			cantidad += 1 + numNodos(n.subarbolIzdo()) + numNodos(n.subarbolDcho());
		}
		return cantidad;
	}
}
