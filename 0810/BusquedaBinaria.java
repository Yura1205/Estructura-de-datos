public class BusquedaBinaria {
    static double A[] = {1, 6, 7.7, 10.1, 14.8, 15.3, 20.3};
	
	static int busquedaBR(double a[], double clave, int inferior, int superior) {
		int central;
		if (inferior > superior) // no encontrado
			return -1;
		else {
			central = (inferior + superior) / 2;
			if (a[central] == clave)
				return central;
			else if (a[central] < clave)
				return busquedaBR(a, clave, central + 1, superior);
			else
				return busquedaBR(a, clave, inferior, central - 1);
		}
	}

	public static void main(String[] args) {
		System.out.println(busquedaBR( A,  6,  0,  6));
	}
}