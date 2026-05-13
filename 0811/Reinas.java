public class Reinas {
	final int N = 8;
	final int n = (N + 1);
	int[] reinas = new int[n];
	static boolean solucion;

	public boolean solucionReinas() {
		solucion = false;
		ponerReina(1);
		return solucion;
	}

	private void ponerReina(int i) {
		int j;
		j = 0; // inicializa posibles movimientos
		do {
			j++;
			reinas[i] = j; // prueba a colocar reina i en fila j,
			// a la vez queda anotado el movimiento
			if (valido(i)) {
				if (i < N) // no completado el problema
				{
					ponerReina(i + 1);
					// vuelta atrás
					if (!solucion)
						reinas[i] = 0;
				} else // todas las reinas colocadas
					solucion = true;
			}
		} while (!solucion && (j < 8));
	}

	private boolean valido(int i) {
		/*
		 * Inspecciona si la reina de la columna i es atacada por alguna reina colocada
		 * anteriormente
		 */
		int r;
		boolean libre;
		libre = true;
		for (r = 1; r <= i - 1; r++) {
			// no esté en la misma fila
			libre = libre && (reinas[i] != reinas[r]);
			// no esté en alguna de las dos diagonales
			libre = libre && ((i + reinas[i]) != (r + reinas[r]));
			libre = libre && ((i - reinas[i]) != (r - reinas[r]));
		}
		return libre;
	}

	void escribirReinas()	{
		for(int i = 1; i <= N; i++)	{
				System.out.printf("%2d ", reinas[i]);
		}
	}
		
	public static void main(String[] args) {
		Reinas miReina = new Reinas();
		if (miReina.solucionReinas()) {
			miReina.escribirReinas();
		} else
			System.out.println("No Resuelto");
	}
    
}
