import java.util.*;

public class ListaAleatoria {
    
	public static void main(String[] args) {

		Random r;
		int d;
		Lista lista;
		int k;
		r = new Random(0);
		lista = new Lista(); // crea lista vacía
		k = Math.abs(r.nextInt() % 55); // número de nodos
		// se insertan elementos en la lista
		for (; k > 0; k--) {
			d = r.nextInt() % 10;
			lista.insertarUltimo(d);
		}
		// recorre la lista para escribir sus elementos
		System.out.println("Elementos de la lista generados al azar");
		lista.visualizar();
		Nodo n;
		if ((n = lista.buscarPosicion(1)) == null ) {
			System.out.println("\nNo está");
		} else {
			System.out.println("\nSi está");
			System.out.println(n.dato);
		}
    }
}
