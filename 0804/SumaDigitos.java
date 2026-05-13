public class SumaDigitos {
    static long sumaDigRec(int n) {
		if (n <= 9)
			return n;
		else
			return sumaDigRec(n / 10) + (n % 10);
	}
	public static void main(String[] args) {
		int n = 123456789;
		System.out.println(sumaDigRec(n));
	}
}