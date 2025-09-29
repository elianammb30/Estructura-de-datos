package biblioteca;

import java.util.List;
import java.util.ArrayList;

// Clase responsable solo de manejar la lista de libros
public class GestorLibros {
    // Lista generica para almacenar los titulos de los libros
    private List<String> libros;

    // Constructor que inicializa la lista usando ArrayList
    // Crea una nueva lista vacia para guardar los libros
    public GestorLibros() {
        libros = new ArrayList<String>(); // Inicializa la lista con ArrayList
    }

    // Metodo para agregar un libro a la lista
    // Recibe el titulo y lo agrega al final de la lista
    public void agregar(String titulo) {
        libros.add(titulo); // Inserta el titulo en la lista
    }

    // Metodo para obtener el titulo de un libro segun su posicion
    // Recibe la posicion y devuelve el titulo en esa posicion
    public String obtener(int posicion) {
        return libros.get(posicion); // Retorna el titulo en la posicion dada
    }

    // Metodo para modificar el titulo de un libro en una posicion dada
    // Recibe la posicion y el nuevo titulo, actualiza el libro en la lista
    public void modificar(int posicion, String nuevoTitulo) {
        libros.set(posicion, nuevoTitulo); // Cambia el titulo en la posicion dada
    }

    // Metodo para eliminar y devolver el titulo del libro en la posicion indicada
    // Recibe la posicion y elimina el libro, retorna el titulo eliminado
    public String eliminar(int posicion) {
        return libros.remove(posicion); // Elimina y retorna el libro en la posicion dada
    }

    // Metodo para devolver el numero total de libros en la lista
    // Retorna la cantidad de libros guardados
    public int tamaño() {
        return libros.size(); // Retorna el tamaño de la lista
    }

    // Metodo para devolver la lista completa de titulos de libros
    // Retorna la lista generica de libros
    public List<String> obtenerLista() {
        return libros; // Retorna la lista de libros
    }

    // Metodo para verificar si una posicion es valida en la lista
    // Retorna true si la posicion esta dentro del rango de la lista
    public boolean posicionValida(int posicion) {
        return posicion >= 0 && posicion < libros.size(); // Verifica limites de la lista
    }
}