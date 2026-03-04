package javaapplication77;

import java.util.ArrayList;

public class GestorTareas {

    private ArrayList<Tarea> listaTareas;

    public GestorTareas() {
        this.listaTareas = new ArrayList<>();
    }

    public void añadirTarea(String descripcion) {
        Tarea nuevaTarea = new Tarea(descripcion);
        listaTareas.add(nuevaTarea);
    }

    public void mostrarTareas() {
        for (int i = 0; i < listaTareas.size(); i++) {
            Tarea t = listaTareas.get(i);
            String estado = t.isCompletada() ? "[X]" : "[ ]";
            System.out.println(i + ". " + estado + " " + t.getDescripcion());
        }
    }
}
