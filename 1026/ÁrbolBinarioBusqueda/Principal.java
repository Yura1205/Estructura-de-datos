public class Principal {
    public static void main(String srgs[]) {
        ArbolBinarioBusqueda a = new ArbolBinarioBusqueda();
        a.insertar(new Estudiante("", 40));
        a.insertar(new Estudiante("", 20));
        a.insertar(new Estudiante("", 10));
        a.insertar(new Estudiante("", 30));
        a.insertar(new Estudiante("", 60));
        a.insertar(new Estudiante("", 50));
        a.insertar(new Estudiante("", 70));
        a.insertar(new Estudiante("", 45));
        a.insertar(new Estudiante("", 55));
        a.insertar(new Estudiante("", 54));
        ArbolBinario.dibujar("", false, a.raiz);
        Nodo n = a.buscar(new Estudiante("", 50));
        System.out.println(n.dato);
        //a.eliminar(new Estudiante("", 10));
        //ArbolBinario.dibujar("", false, a.raiz);
    }
}
