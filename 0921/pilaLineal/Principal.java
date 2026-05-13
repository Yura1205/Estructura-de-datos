public class Principal {
    public static void main (String [] args) {
        try {
            PilaLineal p = new PilaLineal();
            //p.quitar();
            p.insertar(10);
            p.insertar(20); 
           // p.limpiarPila();
            p.insertar(30); 
            Integer valor = (Integer)p.cimaPila();
            System.out.println(valor);
            valor = (Integer)p.quitar();
            System.out.println(valor);
        } catch (Exception e) {
            System.out.println("Error");
            // TODO: handle exception
        }

    }
}
