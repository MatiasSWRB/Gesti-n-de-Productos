import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SistemaProductosArchivo {
    public static void main(String[] args) {
        File archivo = new File("/Users/macbook/proyectos/Ejercicio2/productos.txt");
        if (!archivo.exists()) {
            System.out.println("Error: el archivo no existe.");
            return;
        }

        double total = 0, maxSub = 0;
        String nombreMayor = "";

        try {
            Scanner lector = new Scanner(archivo);
            while (lector.hasNext()) {
                String nombre = lector.next();
                double precio = lector.nextDouble();
                int cantidad = lector.nextInt();
                double subtotal = precio * cantidad;

                System.out.println("Producto: " + nombre);
                System.out.printf("Subtotal: $%.2f%n", subtotal);
                System.out.println("----------------------------");

                total += subtotal;
                if (subtotal > maxSub) {
                    maxSub = subtotal;
                    nombreMayor = nombre;
                }
            }
            lector.close();

            System.out.printf("Total general: $%.2f%n", total);
            System.out.printf("Producto mayor ingreso: %s ($%.2f)%n", nombreMayor, maxSub);
        } catch (FileNotFoundException e) {
            System.out.println("Error al leer el archivo.");
        }
    }
}
