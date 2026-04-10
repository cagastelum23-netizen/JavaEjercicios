package Java.JavaEjercicios.RetosLoops;
import java.util.Scanner;

public class Task6 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int anterior = 0;
        int actual = 1;
        System.out.println("=====Fibonacci=====");
        System.out.println("Ingresa cuantos numeros de la secuencia deseas ver:");
        int cantidad = scanner.nextInt();
        for (int i = 1; i <= cantidad; i++) {
            System.out.print(anterior);

            if (i < cantidad) System.out.print(", ");

            int siguiente = anterior + actual;
            anterior = actual;
            actual = siguiente;
        }
        System.out.println();
        scanner.close();

    }
}
