/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package listaestudiantes;

import java.util.LinkedList;
import java.util.List;
import javax.swing.JOptionPane;

public class lista {

    private List<Estudiante> lista;

    public lista() {
        lista = new LinkedList<>();
    }

    public void agregarEstudiante(String nombre, double nota) {
        lista.add(new Estudiante(nombre, nota));
    }

    public Estudiante obtenerEstudiante(int posi) {
        if (posi >= 0 && posi < lista.size()) {
            return lista.get(posi);
        }
        return null;
    }

    public void modificarEstudiante(int posi, String nuevoNombre, double nuevaNota) {
        if (posi >= 0 && posi < lista.size()) {
            Estudiante est = lista.get(posi);
            est.setNombre(nuevoNombre);
            est.setNota(nuevaNota);
        }
    }

    public void eliminarEstudiante(int posi) {
        if (posi >= 0 && posi < lista.size()) {
            lista.remove(posi);
        }
    }

    public int cantidadEstudiantes() {
        return lista.size();
    }

    public void mostrarEstudiantes() {
        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(null, "La lista esta vacia.");
        } else {
            for (int i = 0; i < lista.size(); i++) {
                JOptionPane.showMessageDialog(null, "Estudiantes inscritos:\n" + i + ". " + lista.get(i));
            }
        }
    }

    public double calcularPromedio() {
        if (lista.isEmpty()) {
            return 0;
        }

        double suma = 0;
        for (Estudiante e : lista) {
            suma += e.getNota();
        }
        return suma / lista.size();
    }
}
