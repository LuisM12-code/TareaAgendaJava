import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class AddressBook {
    // Aquí declaramos el HashMap. La llave (Key) es el número, el valor (Value) es el nombre.
    private HashMap<String, String> contactos;
    private String rutaArchivo = "contactos.csv"; // Nombre del archivo de texto plano

    // Constructor: se ejecuta cuando creamos un nuevo AddressBook
    public AddressBook() {
        contactos = new HashMap<>();
    }

    // Método para cargar los contactos desde el archivo CSV
    public void load() {
        try {
            File archivo = new File(rutaArchivo);
            if (!archivo.exists()) {
                archivo.createNewFile(); // Si el archivo no existe, lo crea vacío
            }
            BufferedReader lector = new BufferedReader(new FileReader(archivo));
            String linea;
            while ((linea = lector.readLine()) != null) {
                // Separamos la línea por la coma. Ej: "123456,Juan" -> ["123456", "Juan"]
                String[] partes = linea.split(",");
                if (partes.length == 2) {
                    contactos.put(partes[0], partes[1]); // Guardamos en el HashMap
                }
            }
            lector.close();
        } catch (IOException e) {
            System.out.println("Error al cargar el archivo: " + e.getMessage());
        }
    }

    // Método para guardar los contactos en el archivo CSV
    public void save() {
        try {
            BufferedWriter escritor = new BufferedWriter(new FileWriter(rutaArchivo));
            for (Map.Entry<String, String> entrada : contactos.entrySet()) {
                // Escribimos en formato "Número,Nombre"
                escritor.write(entrada.getKey() + "," + entrada.getValue());
                escritor.newLine(); // Salto de línea
            }
            escritor.close();
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo: " + e.getMessage());
        }
    }

    // Método para mostrar los contactos
    public void list() {
        System.out.println("\nContactos:");
        if (contactos.isEmpty()) {
            System.out.println("La agenda está vacía.");
        } else {
            for (Map.Entry<String, String> entrada : contactos.entrySet()) {
                System.out.println(entrada.getKey() + " : " + entrada.getValue());
            }
        }
    }

    // Método para crear un nuevo contacto
    public void create(String numero, String nombre) {
        contactos.put(numero, nombre);
        System.out.println("¡Contacto guardado exitosamente!");
    }

    // Método para borrar un contacto
    public void delete(String numero) {
        if (contactos.containsKey(numero)) {
            contactos.remove(numero);
            System.out.println("¡Contacto eliminado exitosamente!");
        } else {
            System.out.println("El número no existe en la agenda.");
        }
    }
}