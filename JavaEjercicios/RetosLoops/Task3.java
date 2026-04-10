package Java.JavaEjercicios.RetosLoops;

import java.util.Scanner;
import java.util.Random;

public class Task3 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.println("=====Bienvenido a Adivina el numero=====");
        System.out.println("Ingresa un numero del 1 al 10:");
        int numeroEntrada;
        int numeroRandom = random.nextInt(10) + 1;

        do {
            System.out.println("Ingresa un número: ");
            numeroEntrada = scanner.nextInt();

            if (numeroEntrada < numeroRandom) {
                System.out.println("El número que ingresaste es menor al número secreto.");
            } else if (numeroEntrada > numeroRandom) {
                System.out.println("El número que ingresaste es mayor al número secreto.");
            }

        } while (numeroEntrada != numeroRandom);

        System.out.println("¡Correcto! El número secreto era: " + numeroRandom);
        System.out.println("¡Felicidades, lo adivinaste!");
        scanner.close();
    }
}
