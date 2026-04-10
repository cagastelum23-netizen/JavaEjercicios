package Java.JavaEjercicios.RetosLoops;
import java.util.Scanner;
public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa tu nombre de usuario:");
        String nombre = scanner.nextLine();
        System.out.println("Ingresa tu contraseña de usuario:");
        String contraseña = scanner.nextLine();
        System.out.println("1.Consultar saldo");
        System.out.println("2.Ingresar dinero");
        System.out.println("3.Retirar dinero");
        System.out.println("4.Consultar ultimos movimientos");
        System.out.println("5.Convertir divisas");
        System.out.println("0.Salir");
        int saldo = 10000;
        int opcion;
        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Ingresar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Consultar ultimos movimientos");
            System.out.println("5. Convertir divisas");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Tu saldo es de: $" + saldo);
                    break;
                case 2:
                    System.out.println("Cuanto dinero desea depositar:");
                    int deposito = scanner.nextInt();
                    saldo = saldo + deposito;
                    System.out.println("Deposito exitoso! Tu nuevo saldo es de: $" + saldo);
                    break;
                case 3:
                    System.out.println("Cuanto dinero quieres retirar:");
                    int retiro = scanner.nextInt();
                    if (saldo < retiro) {
                        System.out.println("No cuentas con saldo suficiente, tu saldo es: $" + saldo);
                    } else {
                        saldo = saldo - retiro;
                        System.out.println("Retiro exitoso! Tu nuevo saldo es de: $" + saldo);
                    }
                    break;
                case 4:
                    System.out.println("Tus ultimos movimientos son:");
                    break;
                case 5:
                    int divisa;
                    do {
                        System.out.println("\n-- Convertir divisas --");
                        System.out.println("1. MXN → USD");
                        System.out.println("2. MXN → EUR");
                        System.out.println("3. USD → EUR");
                        System.out.println("0. Regresar al menú anterior");
                        System.out.print("Elige una opción: ");
                        divisa = scanner.nextInt();

                        int conversion;
                        switch (divisa) {
                            case 1:
                                System.out.println("Ingresa el monto en MXN:");
                                conversion = scanner.nextInt();
                                System.out.println("Equivale a: $" + (conversion / 16.75) + " USD");
                                break;
                            case 2:
                                System.out.println("Ingresa el monto en MXN:");
                                conversion = scanner.nextInt();
                                System.out.println("Equivale a: $" + (conversion / 20.54) + " EUR");
                                break;
                            case 3:
                                System.out.println("Ingresa el monto en USD:");
                                conversion = scanner.nextInt();
                                System.out.println("Equivale a: $" + (conversion * 1.17) + " EUR");
                                break;
                            case 0:
                                System.out.println("Regresando al menú principal...");
                                break;
                            default:
                                System.out.println("Opción no válida.");
                        }
                    } while (divisa != 0); // Se repite hasta que elija 0
                    break;
                case 0:
                    System.out.println("\nGracias por usar el cajero. ¡Hasta pronto, " + nombre + "!");
                    break;
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }

        } while (opcion != 0); // El cajero se repite hasta que opcion sea 0

        scanner.close();
    }
}
