package com.prueba;

import java.util.Date;

public class Alumno extends Persona {

    private String carrera;
    private String modalidad;
    private String matricula;

    public Alumno(String nombre, String segundoNombre, String apellidoPaterno, String apellidoMaterno,
                  int edad, Date fechaNacimiento, String curp, String isr,
                  String carrera, String modalidad, String matricula) {

        super(nombre, segundoNombre, apellidoPaterno, apellidoMaterno,
                edad, fechaNacimiento, curp, isr);

        this.carrera = carrera;
        this.modalidad = modalidad;
        this.matricula = matricula;
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre + " " + segundoNombre + " " + apellidoPaterno + " " + apellidoMaterno);
        System.out.println("Edad: " + edad);
        System.out.println("Carrera: " + carrera);
        System.out.println("Modalidad: " + modalidad);
        System.out.println("Matricula: " + matricula);
        System.out.println("-----------------------");
    }
}
