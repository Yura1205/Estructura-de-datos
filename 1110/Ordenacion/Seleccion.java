public class Seleccion {
    public static void main(String[] args) {
        int  A[] = {51, 21, 39, 80, 36};
        int n = A.length;

        for (int i=0; i<n; i++) {
            int indiceMin = i;
            for (int j=i+1; j<n; j++) {
                if (A[j] < A[indiceMin]) {
                    indiceMin = j;
                }
            }
            if (A[i] > A[indiceMin]) {
                intercambio(A, indiceMin, i);
            }
        }
        for (int i=0; i<n; i++) {
            System.out.print(" "+ A[i]);
        }

    }
    
    static void intercambio (int [] A, int x, int y) {
        int c = A[x];
        A[x] = A[y];
        A[y] = c;
    }
}
