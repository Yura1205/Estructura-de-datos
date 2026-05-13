import java.util.*;

public class ListaAleatoria {
    
	public static void main(String[] args) {

		Random r;
		int d;
		Lista lista;
		int k;
		r = new Random(1);
		lista = new Lista(); // crea lista vacía
		k = Math.abs(r.nextInt() % 55); // número de nodos
		// se insertan elementos en la lista
		for (; k > 0; k--) {
			d = r.nextInt() % 100;
			lista.insertarOrdenado(d);
		}
		// recorre la lista para escribir sus elementos
		System.out.println("Elementos de la lista generados al azar");
		lista.visualizar();
		//lista.eliminar(7);
		//System.out.println("\nLista después de eliminar");
		//lista.visualizar();
    }
}
