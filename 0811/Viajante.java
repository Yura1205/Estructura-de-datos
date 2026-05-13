public class Viajante {
    private int n;
	private int[] pesoObjs;
	private int[] valorObjs;
	private int cardinalActual;
	private int[] actual;
	private int cardinalOptimo;
	private int[] optimo;
	private int pesoMaximo;
	private int mejorValor;

// constructor, leer n y los objetos
	public Viajante() {
// realizar la entrada de los objetos
		pesoObjs = new int[] {800, 600, 300, 400, 200};
		valorObjs = new int[] {60, 48, 14, 31, 10};
		pesoMaximo = 1100;
		
		n = pesoObjs.length;
	}

	public void seleccionOptima() {
		int totalValor = 0;
		actual = new int[n];
		optimo = new int[n];
		mejorValor = 0;
		cardinalActual = 0;
		cardinalOptimo = 0;
		for (int j = 0; j < n; j++)
			totalValor += valorObjs[j];
		seleccionOptima(1, 0, totalValor);
		escribirSeleccion();
	}

	private void seleccionOptima(int i, int pt, int va) {
		int valExclusion;
		if (pt + pesoObjs[i - 1] <= pesoMaximo) // objeto i se incluye
		{
			cardinalActual++;
			actual[cardinalActual - 1] = i - 1; // índices del objeto
			if (i < n)
				seleccionOptima(i + 1, pt + pesoObjs[i - 1], va);
			else // los n objetos probados
				if (va > mejorValor) // nuevo optimo
				{
					mejorValor = va;
					System.arraycopy(actual, 0, optimo, 0, cardinalActual);
					cardinalOptimo = cardinalActual;
				}
			cardinalActual--; // vuelta atrás, ensaya exclusión de objeto i
		}
		/*
		 * proceso de exclusión del objeto i para seguir la búsqueda sistemática con el
		 * objeto i+1
		 */
		valExclusion = va - valorObjs[i - 1]; /*
												 * decrementa el valor del objeto excluido
												 */
		if (valExclusion > mejorValor) /*
										 * se puede alcanzar una mejor selección, sino poda la búsqueda
										 */
			if (i < n)
				seleccionOptima(i + 1, pt, valExclusion);
			else {
				mejorValor = valExclusion;
				System.arraycopy(actual, 0, optimo, 0, cardinalActual);
				cardinalOptimo = cardinalActual;
			}
	}

	public void escribirSeleccion() {
		for(int i = 0; i < cardinalOptimo; i++)	{
				System.out.printf("%2d (%d)  ", pesoObjs[optimo[i]], valorObjs[optimo[i]]);
		}
		System.out.println("- Cardinal óptimo: " + cardinalOptimo 
				+ " - Mejor valor: " + mejorValor);
	}

	public static void main(String[] args) {
		Viajante v = new Viajante();
		v.seleccionOptima();
		//v.escribirSeleccion();
	}
}