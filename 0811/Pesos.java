public class Pesos {
    static final int n = 5;
	static int objs[] = {1,2,3,4,5};
	static int objetivo = 10;
	static int k = 0;
	static int bolsa[] = new int[n];
	//static int suma = 0;

	public void seleccion(int candidato, int suma) {
		while (candidato < n) {
			candidato++;
			if ((suma + objs[candidato - 1]) <= objetivo) {
				k++; // es anotado
				bolsa[k - 1] = candidato - 1;
				suma += objs[candidato - 1];
				if (suma < objetivo) // ensaya con siguiente objeto
				{
					seleccion(candidato, suma);
				} else // objetos totalizan el objetivo
					escribirSeleccion();
				// se borra la anotación
				k--;
				suma -= objs[candidato - 1];
			}
		}
	}

	public void escribirSeleccion() {
		for (int i=0; i<k; i++)
				System.out.print(objs[bolsa[i]] + " ");
		System.out.println();
	}

	public static void main(String[] args) {
		Pesos p = new Pesos();
		p.seleccion(0,0);
		p.escribirSeleccion();
	}

}