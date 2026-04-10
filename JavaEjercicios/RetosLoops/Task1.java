package Java.JavaEjercicios.RetosLoops;
import java.util.Random;
import java.util.Scanner;

public class Task1 {

    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.println("=====Bienvenido al Sorteo=====");
        System.out.println("Ingresa un numero entero:");
        int NumParticipantes = 0;

        while (true) {
            if (scanner.hasNextInt()) {
                NumParticipantes = scanner.nextInt();
                if (NumParticipantes > 0) {
                    break;
                } else {
                    System.out.print("El número debe ser mayor a 0. Intenta de nuevo: ");
                }
            } else {
                System.out.print("Entrada inválida. Ingresa un número entero: ");
                scanner.next();
            }
        }
        int numeroGanador = random.nextInt(NumParticipantes) + 1;

        System.out.println("\n--- Resultado del sorteo ---");
        System.out.println("Total de participantes : " + NumParticipantes);
        System.out.println("Número ganador         : " + numeroGanador);
        System.out.println("¡El participante #" + numeroGanador + " es el ganador!");

        scanner.close();

    }

}
