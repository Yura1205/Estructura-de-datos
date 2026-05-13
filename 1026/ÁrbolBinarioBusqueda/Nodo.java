public class Nodo {
    Object dato;
    Nodo izdo;
    Nodo dcho;

    public Nodo(Object dato) {
        this.dato = dato;
        izdo = dcho = null;
    }

    public Nodo(Nodo izdo, Object dato, Nodo dcho) {
        this.dato = dato;
        this.izdo = izdo;
        this.dcho = dcho;
    }

    // operaciones de acceso
	public Object valorNodo() {
		return dato;
	}

	public Nodo subarbolIzdo() {
		return izdo;
	}

	public Nodo subarbolDcho() {
		return dcho;
	}

	public void nuevoValor(Object d) {
		dato = d;
	}

	public void ramaIzdo(Nodo n) {
		izdo = n;
	}

	public void ramaDcho(Nodo n) {
		dcho = n;
	}

	public void visitar() {
		System.out.print(dato + " ");
	}
}