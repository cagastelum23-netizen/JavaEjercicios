package Java.JavaEjercicios.RetosLoops;
import java.util.Scanner;

public class Task2 {
    public static boolean esPalindromo(String texto) {
        int izq = 0;
        int der = texto.length() - 1;

        while (izq < der) {
            if (texto.charAt(izq) != texto.charAt(der)) {
                return false;
            }
            izq++;
            der--;
        }
        return true;
    }
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("=====Bienvenido al Identificador de Palindromos=====");
        System.out.println("Ingresa una palabra:");
        String palabra = scanner.nextLine();
        int izq = 0;
        int der = palabra.length() - 1;

        if (esPalindromo(palabra)) {
            System.out.println(palabra + " → es palíndromo");
        } else {
            System.out.println(palabra + " → NO es palíndromo");
        }
        scanner.close();
    }
}
