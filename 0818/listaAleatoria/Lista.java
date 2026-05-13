public class Lista {
    protected Nodo primero;

	public Lista() {
		primero = null;
	}

    public Lista insertarCabeza(int entrada) {
		Nodo nuevo = new Nodo(entrada);
		nuevo.enlace = primero;
		primero = nuevo;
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
}
