public class Principal {
    public static void main(String args[]) {
        int numero = 13421;
        int n = numero;
        System.out.println(numero);
        PilaLista pila = new PilaLista();
        ColaCircular cola = new ColaCircular();
        try {
            // separar los dígitos e insertarlos en la lista y la cola
            while (n > 0) {
                int digito = n % 10;
                pila.insertar(digito);
                cola.insertar(digito);
                System.out.println(digito);
                n = n / 10;
            }
            // Validar que es capicúa usando la lista y la cola
            while (!pila.pilaVacia()) {
                Integer p = (Integer)pila.quitar();
                Integer c = (Integer)cola.quitar();
                if (p != c) {
                    System.out.println("No es Capicúa");
                    return;
                }
            }
            System.out.println("Sí es Capicúa");
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}