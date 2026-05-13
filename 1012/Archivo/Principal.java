import java.io.*;
public class Principal {
    public static void main(String [] args) {
        File archivo = new File("entrada.txt");
        if (!archivo.exists()) {
            System.out.println("Archivo entrada.txt no encontrado");
            return;
        }
        try {
            BufferedReader archivoLeer = new BufferedReader(new FileReader(archivo));
            String linea;
            while ((linea = archivoLeer.readLine()) != null) {
                System.out.print("\nNúmero:   " + linea +"\nSeparado: ");
                for (int i = 0; i < linea.length(); i++) {
                    int c = linea.charAt(i) - '0';
                    System.out.print("C:"+c);
                }
            }
            archivoLeer.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}