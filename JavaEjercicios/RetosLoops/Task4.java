package Java.JavaEjercicios.RetosLoops;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa tu edad:");
        int edad = scanner.nextInt();
        System.out.println("Ingresa tu sueldo:");
        int sueldo = scanner.nextInt();
        double prima;

        if (edad >= 70) {
            prima = 500;
        } else if (edad >= 50) {
            prima = 400;
        } else if (edad >= 30) {
            prima = 250;
        } else {
            prima = 100;
        }

        if (sueldo >= 300) {
            prima *= 1.1;
        } else {
            prima *= 1.05;
        }
        System.out.println("Tu Prima es de: $" + prima);
        scanner.close();
    }
}