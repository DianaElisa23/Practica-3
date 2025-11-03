import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Cuenta c1 = new Cuenta(1122, 20000, 4.5);
        Cuenta c2 = new Cuenta(0, 100, 0);
        Cuenta c3 = new Cuenta(1, 100, 0);
        Cuenta c4 = new Cuenta(2, 100, 0);
        Cuenta c5 = new Cuenta(3, 100, 0);
        Cuenta c6 = new Cuenta(4, 100, 0);
        Cuenta c7 = new Cuenta(5, 100, 0);
        Cuenta c8 = new Cuenta(6, 100, 0);
        Cuenta c9 = new Cuenta(7, 100, 0);
        Cuenta c10 = new Cuenta(8, 100, 0);
        Cuenta c11 = new Cuenta(9, 100, 0);
        int opcion;

        do { 
            System.out.println("Ingrese una identificación: ");
            System.out.println("Menu principal");

            System.out.println("1. Saldo actual \n 2. Retirar \n 3. Depositar \n 4. Salir");
            System.out.println( );
            System.out.println("Ingrese una de las opciones: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 : 
                    System.out.println("El saldo es: " );
                    break;
                case 2 :
                    System.out.println("Ingrese una cantidad a retirar: ");
                    break;
                case 3 : 
                    System.out.println("Ingrese una cantidad a depositar: ");
                    break;
                case 4 :
                    System.out.println("Saliendo del sistema");
                    break;
                default:
                    System.out.println("Opcion invalida. Intenta de nuevo con un numero en la lista");
            }
        } while (opcion != 4);
    }
}
