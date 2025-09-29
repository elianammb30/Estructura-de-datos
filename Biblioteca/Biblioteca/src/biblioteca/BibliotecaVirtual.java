package biblioteca;

import java.util.List;
import java.util.Scanner;

// Clase principal que coordina el flujo del programa y muestra la interfaz
public class BibliotecaVirtual {
    // Instancia de GestorLibros para manejar la lista de libros
    private static GestorLibros lista = new GestorLibros();
    // Instancia de Scanner para leer datos del usuario
    private static Scanner scanner = new Scanner(System.in);

    // Metodo principal que ejecuta el programa y controla el menu
    // Repite el menu hasta que el usuario elige salir
    public static void main(String[] args) {
        int opcion; // Variable para guardar la opcion seleccionada

        do {
            mostrarMenu(); // Muestra el menu principal
            opcion = leerOpcion(); // Lee la opcion del usuario

            switch (opcion) { // Ejecuta la accion segun la opcion
                case 1:
                    agregarLibro(); // Agrega un libro nuevo
                    break;
                case 2:
                    verLibroEspecifico(); // Muestra un libro especifico
                    break;
                case 3:
                    modificarLibro(); // Modifica un libro existente
                    break;
                case 4:
                    eliminarLibro(); // Elimina un libro de la lista
                    break;
                case 5:
                    mostrarCantidad(); // Muestra la cantidad de libros
                    break;
                case 6:
                    mostrarTodosLosLibros(); // Muestra todos los libros
                    break;
                case 0:
                    mostrarMensaje("Adios!"); // Mensaje de salida
                    break;
                default:
                    mostrarMensaje("Opcion invalida."); // Mensaje de error
            }
        } while (opcion != 0); // Repite hasta que el usuario elige salir

        scanner.close(); // Cierra el scanner al finalizar
    }

    // Metodo para mostrar el menu principal en pantalla
    // Imprime las opciones disponibles para el usuario
    private static void mostrarMenu() {
        System.out.println("=== BIBLIOTECA VIRTUAL ==="); // Titulo del menu
        System.out.println("1. Agregar libro"); // Opcion para agregar libro
        System.out.println("2. Ver libro especifico"); // Opcion para ver libro
        System.out.println("3. Modificar libro"); // Opcion para modificar libro
        System.out.println("4. Eliminar libro"); // Opcion para eliminar libro
        System.out.println("5. Ver cantidad de libros"); // Opcion para ver cantidad
        System.out.println("6. Mostrar todos los libros"); // Opcion para mostrar todos
        System.out.println("0. Salir"); // Opcion para salir
        System.out.print("Seleccione una opcion: "); // Solicita seleccion
    }

    // Metodo para mostrar un mensaje en pantalla
    // Imprime el mensaje recibido
    private static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje); // Muestra el mensaje
    }

    // Metodo para mostrar un libro con su numero
    // Imprime el numero y el titulo del libro
    private static void mostrarLibro(int numero, String titulo) {
        System.out.println(numero + ". " + titulo); // Muestra libro numerado
    }

    // Metodo para mostrar todos los libros usando for tradicional y foreach
    // Imprime la lista de libros usando dos recorridos
    private static void mostrarTodosLosLibros() {
        List<String> libros = lista.obtenerLista(); // Obtiene la lista de libros
        if (libros.size() == 0) { // Verifica si la lista esta vacia
            System.out.println("No hay libros prestados."); // Mensaje si no hay libros
            return; // Sale del metodo
        }

        System.out.println("=== TODOS LOS LIBROS ==="); // Titulo de la seccion

        System.out.println("Usando for tradicional:"); // Indica recorrido tradicional
        for (int i = 0; i < libros.size(); i++) { // Recorre la lista por indices
            System.out.println((i + 1) + ". " + libros.get(i)); // Muestra cada libro
        }
        System.out.println("========================"); // Fin de la seccion
    }

    // Metodo para leer la opcion seleccionada por el usuario
    // Devuelve el numero de la opcion elegida
    private static int leerOpcion() {
        int opcion = scanner.nextInt(); // Lee un entero
        scanner.nextLine(); // Limpia el buffer
        return opcion; // Retorna la opcion
    }

    // Metodo para agregar un libro a la lista
    // Solicita el titulo y lo agrega usando GestorLibros
    private static void agregarLibro() {
        System.out.print("Ingrese el titulo del libro: "); // Solicita titulo
        String titulo = scanner.nextLine(); // Lee el titulo
        lista.agregar(titulo); // Agrega el libro a la lista
        mostrarMensaje("Libro agregado: " + titulo); // Confirma agregado
    }

    // Metodo para mostrar un libro especifico
    // Solicita la posicion y muestra el libro si existe
    private static void verLibroEspecifico() {
        if (lista.tamaño() == 0) { // Verifica si hay libros
            mostrarMensaje("No hay libros prestados."); // Mensaje si no hay
            return; // Sale del metodo
        }

        mostrarMensaje("Libros disponibles:"); // Muestra lista de libros
        for (int i = 0; i < lista.tamaño(); i++) { // Recorre la lista
            mostrarLibro(i + 1, lista.obtener(i)); // Muestra cada libro
        }

        System.out.print("Ingrese el numero del libro: "); // Solicita numero
        int posicion = scanner.nextInt() - 1; // Convierte a indice base 0
        scanner.nextLine(); // Limpia buffer

        if (lista.posicionValida(posicion)) { // Verifica posicion
            String libro = lista.obtener(posicion); // Obtiene el libro
            mostrarMensaje("Libro: " + libro); // Muestra el libro
        } else {
            mostrarMensaje("Posicion invalida."); // Mensaje de error
        }
    }

    // Metodo para modificar un libro existente
    // Solicita la posicion y el nuevo titulo, luego actualiza el libro
    private static void modificarLibro() {
        if (lista.tamaño() == 0) { // Verifica si hay libros
            mostrarMensaje("No hay libros para modificar."); // Mensaje si no hay
            return; // Sale del metodo
        }

        mostrarMensaje("Libros disponibles:"); // Muestra lista de libros
        for (int i = 0; i < lista.tamaño(); i++) { // Recorre la lista
            mostrarLibro(i + 1, lista.obtener(i)); // Muestra cada libro
        }

        System.out.print("Ingrese el numero del libro: "); // Solicita numero
        int posicion = scanner.nextInt() - 1; // Convierte a indice base 0
        scanner.nextLine(); // Limpia buffer

        if (lista.posicionValida(posicion)) { // Verifica posicion
            mostrarMensaje("Libro actual: " + lista.obtener(posicion)); // Muestra libro actual
            System.out.print("Ingrese el nuevo titulo del libro: "); // Solicita nuevo titulo
            String nuevoTitulo = scanner.nextLine(); // Lee nuevo titulo
            lista.modificar(posicion, nuevoTitulo); // Modifica el libro
            mostrarMensaje("Libro modificado exitosamente."); // Confirma modificacion
        } else {
            mostrarMensaje("Posicion invalida."); // Mensaje de error
        }
    }

    // Metodo para eliminar un libro de la lista
    // Solicita la posicion y elimina el libro si existe
    private static void eliminarLibro() {
        if (lista.tamaño() == 0) { // Verifica si hay libros
            mostrarMensaje("No hay libros para eliminar."); // Mensaje si no hay
            return; // Sale del metodo
        }

        mostrarMensaje("Libros disponibles:"); // Muestra lista de libros
        for (int i = 0; i < lista.tamaño(); i++) { // Recorre la lista
            mostrarLibro(i + 1, lista.obtener(i)); // Muestra cada libro
        }

        System.out.print("Ingrese el numero del libro: "); // Solicita numero
        int posicion = scanner.nextInt() - 1; // Convierte a indice base 0
        scanner.nextLine(); // Limpia buffer

        if (lista.posicionValida(posicion)) { // Verifica posicion
            String libroEliminado = lista.eliminar(posicion); // Elimina el libro
            mostrarMensaje("Libro eliminado: " + libroEliminado); // Confirma eliminacion
        } else {
            mostrarMensaje("Posicion invalida."); // Mensaje de error
        }
    }

    // Metodo para mostrar la cantidad de libros prestados
    // Imprime el numero total de libros en la lista
    private static void mostrarCantidad() {
        int cantidad = lista.tamaño(); // Obtiene cantidad de libros
        mostrarMensaje("Cantidad de libros prestados: " + cantidad); // Muestra cantidad
    }
}