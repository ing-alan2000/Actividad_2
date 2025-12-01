package com.prueba;

import java.util.Date;

public class App {
    public static void main(String[] args) {

        Alumno alumno1 = new Alumno(
                "Juan", "Carlos", "Pérez", "López",
                20, new Date(), "CURP1234", "ISR001",
                "Ingeniería en Sistemas", "Escolarizado", "A12345"
        );

        alumno1.mostrarDatos();

        Profesor profe1 = new Profesor("Carlos Gómez", 45, "C11223");
        profe1.mostrarProfesor();
    }
}
