// ejercicio

// Crea un programa con las siguientes características:

// Clase Logger (Singleton)
// Debe cumplir:
// * Constructor privado
// * Campo estático instance que guarde la única instancia
// * Método getInstance() que devuelva esa única instancia
// * Lista interna donde se guardarán los mensajes de log (por ejemplo, List<String> logs)
// * Método log(String message) que:
//   + añada el mensaje a la lista
//   + muestre el mensaje por consola
// * Método showLogs() que imprima todos los logs generados hasta ese momento

package org.example;

import org.example.Clases.Logger;
import org.example.Clases.PaymentService;
import org.example.Clases.UserService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        UserService userService = new UserService();
        PaymentService paymentService = new PaymentService();

        boolean menu = true;

        while (menu) {
            System.out.println("=== MENÚ ===");
            System.out.println("1. Iniciar sesión de usuario");
            System.out.println("2. Cerrar sesión de usuario");
            System.out.println("3. Procesar el pago");
            System.out.println("4. Mostrar logs");
            System.out.println("5. Salir de la aplicación");
            System.out.println("Elige una opción: ");
            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    System.out.print("Introduce el nombre del usuario: ");
                    String login = scanner.nextLine();
                    userService.loginUser(login);
                    break;

                case 2:
                    System.out.print("Introduce el nombre del usuario: ");
                    String logout = scanner.nextLine();
                    userService.logoutUser(logout);
                    break;

                case 3:
                    System.out.print("Introduce la cantidad a pagar (€): ");
                    double amount = scanner.nextDouble();
                    paymentService.processPayment(amount);
                    break;

                case 4:
                    Logger.getInstance().showLogs();
                    break;

                case 5:
                    menu = false;
                    break;

                default:
                    System.out.println("Opción no válida.");

            }
        }

        scanner.close();
        System.out.println("Aplicación finalizada.");
    }
}
