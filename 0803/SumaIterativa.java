public class SumaIterativa {
    public static void main(String [] args) {
        int n = 50;
        int suma = 0;

        for (int i=1; i<=n; i++) {
            suma += i;
        }
        System.out.println(suma);
    }
}