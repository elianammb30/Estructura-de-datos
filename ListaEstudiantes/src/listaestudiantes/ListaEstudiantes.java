/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package listaestudiantes;

import javax.swing.JOptionPane;

public class ListaEstudiantes {

    public static void main(String[] args) {
        int opcion = 0, posicion;
        String nombre, nuevoNombre;
        double nota, nuevaNota, promedio;
        Estudiante est;
        lista e = new lista();
        do {
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(null,
                        "MENU\n"
                        + "1. Agregar estudiante.\n"
                        + "2. Obtener estudiante.\n"
                        + "3. Modificar estudiante.\n"
                        + "4. Eliminar estudiante.\n"
                        + "5. Cantidad de estudiantes inscritos.\n"
                        + "6. Mostrar lista.\n"
                        + "7. Nota promedio de estudiantes.\n"
                        + "8. Salir.\n"));
                switch (opcion) {
                    case 1:
                        nombre = JOptionPane.showInputDialog(null, "Inserte nombre del estudiante.");
                        nota = Integer.parseInt(JOptionPane.showInputDialog(null, "Inserte nota del estudiante."));
                        e.agregarEstudiante(nombre, nota);
                        JOptionPane.showMessageDialog(null, "Estudiante agregado.");
                        break;
                    case 2:
                        posicion = Integer.parseInt(JOptionPane.showInputDialog(null, "Inserte posicion del estudiante"));
                        est = e.obtenerEstudiante(posicion);
                        if (est != null) {
                            JOptionPane.showMessageDialog(null, "Estudiante encontrado:\n+" + est);
                        } else {
                            JOptionPane.showMessageDialog(null, "Estudiante no encontrado");
                        }
                        break;
                    case 3:
                        posicion = Integer.parseInt(JOptionPane.showInputDialog(null, "Inserte posicion del estudiante a modificar"));
                        est = e.obtenerEstudiante(posicion);
                        if (est != null) {
                            JOptionPane.showMessageDialog(null, "Estudiante encontrado:\n" + est);
                            nuevoNombre = JOptionPane.showInputDialog(null, "Inserte nuevo nombre del estudiante.");
                            nuevaNota = Integer.parseInt(JOptionPane.showInputDialog(null, "Inserte nueva nota del estudiante."));
                            e.modificarEstudiante(posicion, nuevoNombre, nuevaNota);
                            JOptionPane.showMessageDialog(null, "Datos del estudiante modificados.");
                        } else {
                            JOptionPane.showMessageDialog(null, "Estudiante no encontrado");
                        }
                        break;
                    case 4:
                        posicion = Integer.parseInt(JOptionPane.showInputDialog(null, "Inserte posicion del estudiante"));
                        est = e.obtenerEstudiante(posicion);
                        if (est != null) {
                            e.eliminarEstudiante(posicion);
                            JOptionPane.showMessageDialog(null, est + " estudiante eliminado.");
                        } else {
                            JOptionPane.showMessageDialog(null, "Estudiante no encontrado");
                        }
                        break;
                    case 5:
                        JOptionPane.showMessageDialog(null, "Hay " + e.cantidadEstudiantes() + " estudiantes en la lista.");
                        break;
                    case 6:
                        e.mostrarEstudiantes();
                        break;
                    case 7:
                        promedio = e.calcularPromedio();
                        if (promedio == 0) {
                            JOptionPane.showMessageDialog(null, "La lista esta vacia");
                        } else {
                            JOptionPane.showMessageDialog(null, "La nota promedio de los estudiantes es: " + promedio);
                        }
                        break;
                    case 8:
                        JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opcion no disponible.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Error. Ingrese un numero.");
            }
        } while (opcion != 8);
    }

}
