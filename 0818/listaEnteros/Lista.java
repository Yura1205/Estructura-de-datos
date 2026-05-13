public class Lista {
    private Nodo primero;

	public Lista() {
		primero = null;
	}
	
	void crearLista() {
		primero = new Nodo(19);
		primero = new Nodo(61,primero);
		primero = new Nodo(4,primero);
	}

	public static void main(String[] args) {
			Lista l = new Lista();
			l.crearLista();
	}
}
