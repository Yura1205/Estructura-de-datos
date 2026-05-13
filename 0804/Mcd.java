public class Mcd {
    static int mcdR(int m, int n) {
		if (n <= m && m%n == 0) 
			return n;
		else if (m < n)
			return mcdR(n,m);
		else
			return mcdR(n, m%n);
	}
	public static void main(String[] args) {
		System.out.println(mcdR(36,24));
	}
}
