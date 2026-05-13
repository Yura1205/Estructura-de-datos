import java.util.Arrays;

public class Pueblos {
	final int n = 6;
	int[] pueblos = new int[n];
	static boolean solucion;
	static int x = 0, y = 5;
	int[][] M =  { {0,4,0,2,0,0}, {4,0,3,0,3,0}, {0,3,0,0,0,2}, {2,0,0,0,3,0}, {0,3,0,3,0,1}, {0,0,2,0,1,0} };
	int distancia = 0;
	int distanciaOpt = 1000;
	int [] pueblosOpt = new int[n];

	public boolean solucionPueblos() {
		solucion = false;
		for (int i=0;i<n; i++)
			pueblos[i] = -1;
		ponerPueblo(x, x);
		return solucion;
	}

	private void ponerPueblo(int i, int ant) {
		pueblos[i] = ant; // visita el pueblo i
		// inicializa posibles movimientos
		for (int j=0; j<n;j++) {
			if ((pueblos[j] == -1) && valido(i,j)) {
				if (i != y) { // no completado el problema
					distancia += M[i][j];
					ponerPueblo(j, i);
					// vuelta atrás
					// if (!solucion)
					pueblos[j] = -1;
					distancia -= M[i][j];
				} else {
					solucion = true;
					if (distancia < distanciaOpt) {
						distanciaOpt = distancia;
						pueblosOpt = Arrays.copyOf(pueblos, pueblos.length);
					}
				}
			}
		}
	}

	private boolean valido(int i, int j) {
		return M[i][j] > 0;
	}

	void escribirPueblos(int p, int distancia)	{
		if (p != x)	{
			escribirPueblos(pueblosOpt[p], distancia + M[pueblosOpt[p]][p]);
			System.out.printf("%2d ", p);
		} else {
			System.out.printf("Distancia: %2d\n", distancia);
			System.out.printf("%2d ", x);
		}
	}
		
	public static void main(String[] args) {
		Pueblos miPueblo = new Pueblos();
		if (miPueblo.solucionPueblos()) {
			miPueblo.escribirPueblos(y, 0);
		} else
			System.out.println("No Resuelto");
	}
    
}