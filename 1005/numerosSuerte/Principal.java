import java.util.*;

public class Principal {
    public static void main(String args[]) {
        Random r = new Random();
        int n = 10 + r.nextInt(50);
        System.out.println("n: " + n);
        ColaLista q = new ColaLista();
        for (int i = 1; i <= n; i++) {
            int v = r.nextInt(100);
            q.insertar(v);
            System.out.print(" " + v);
        }
        int n1 = 1 + r.nextInt(10);
        System.out.println("\nn1: " + n1);
        try {
            while (n1 <= n) {
                int cont = 0;
                System.out.print("Eliminar: ");
                for (int i = 1; i <= n; i++) {
                    Integer v = (Integer) q.quitar();
                    if (i % n1 != 1) {
                        q.insertar(v);
                        cont++;
                    } else {
                        System.out.print(" " + v);
                    }
                }
                n = cont;
                n1 = 1 + r.nextInt(10);
                System.out.println("\nn1: " + n1);
            }
            while (!q.colaVacia()) {
                Integer v = (Integer) q.quitar();
                System.out.print(" " + v);
            }
        } catch (Exception e) {
            e.getMessage();
            e.getStackTrace();
        }
    }
}
