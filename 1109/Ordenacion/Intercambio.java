public class Intercambio {
    public static void main(String[] args) {
        int  A[] = {8, 4, 6, 2};
        int n = A.length;

        for (int i=0; i<n-1; i++) {
            for (int j=i+1; j<n; j++) {
                
            }
        }

    }
    
    void intercambio (int [] A, int x, int y) {
        int c = A[x];
        A[x] = A[y];
        A[y] = c;
    }
}