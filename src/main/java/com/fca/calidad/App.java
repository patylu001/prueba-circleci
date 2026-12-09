package com.fca.calidad;

public class App {

    public String saludar(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return "Hola, mundo";
        }
        return "Hola, " + nombre;
    }
}
