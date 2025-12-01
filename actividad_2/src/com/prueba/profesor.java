package com.prueba;

public class Profesor {

    private String nombre;
    private int edad;
    private String cedula;

    public Profesor(String nombre, int edad, String cedula) {
        this.nombre = nombre;
        this.edad = edad;
        this.cedula = cedula;
    }

    public void mostrarProfesor() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Cédula: " + cedula);
        System.out.println("-----------------------");
    }
}
