import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AddressBook agenda = new AddressBook();

        // Cargamos los contactos al iniciar el programa
        agenda.load();

        int opcion = 0;

        // Bucle para mantener el menú activo hasta que el usuario elija salir
        while (opcion != 4) {
            System.out.println("\n--- MENÚ DE AGENDA TELEFÓNICA ---");
            System.out.println("1. Mostrar contactos (list)");
            System.out.println("2. Crear nuevo contacto (create)");
            System.out.println("3. Borrar contacto (delete)");
            System.out.println("4. Guardar y Salir");
            System.out.print("Elige una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingresa un número válido.");
                continue;
            }

            switch (opcion) {
                case 1:
                    agenda.list();
                    break;
                case 2:
                    System.out.print("Ingresa el número telefónico: ");
                    String numero = scanner.nextLine();
                    System.out.print("Ingresa el nombre del contacto: ");
                    String nombre = scanner.nextLine();
                    agenda.create(numero, nombre);
                    break;
                case 3:
                    System.out.print("Ingresa el número telefónico a eliminar: ");
                    String numEliminar = scanner.nextLine();
                    agenda.delete(numEliminar);
                    break;
                case 4:
                    // Guardamos los cambios antes de salir
                    agenda.save();
                    System.out.println("Cambios guardados. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }
        }
        scanner.close();
    }
}