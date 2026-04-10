package Java.JavaEjercicios.RetosArray;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;
public class Reto1 {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, String> productos = new HashMap<>();
        System.out.println("======Bienvenido a la lista de Productos======");
        String idnum;
        String nombre;
        do {
            System.out.println("======Ingresa el id de tu producto (ingresa '0000' para salir)======");
            idnum = scanner.nextLine();
            if (!idnum.equals("0000")) {
                System.out.println("======Ingresa el nombre de tu producto======");
                nombre = scanner.nextLine();
                productos.put(idnum, nombre);
                System.out.println("Agregaste: " + nombre + " con id: " + idnum);
            }


        } while (!idnum.equals("0000"));

        System.out.println("\n--- Productos registrados ---");
        if (productos.isEmpty()) {
        System.out.println("No se registró ningún producto.");
        } else {
        for (Map.Entry<String, String> entry : productos.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " | Producto: " + entry.getValue());
            }
        }
        scanner.close();
    }
}