public class Alfabeto {
    static void metodoA(char c) {
		if (c == 'A')
			System.out.print(" " + c);
		else
			metodoB(c);
	}
	static void metodoB(char c) {
		char otro = c;
		metodoA(--c);
		System.out.print(" " + otro);
	}
	public static void main(String[] args) {
		metodoA('Z');
	}  
}
