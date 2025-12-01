package com.prueba;

import java.util.Date;

public class Persona {
    protected String nombre;
    protected String segundoNombre;
    protected String apellidoPaterno;
    protected String apellidoMaterno;
    protected int edad;
    protected Date fechaNacimiento;
    protected String curp;
    protected String isr;

    public Persona(String nombre, String segundoNombre, String apellidoPaterno, String apellidoMaterno,
                   int edad, Date fechaNacimiento, String curp, String isr) {

        this.nombre = nombre;
        this.segundoNombre = segundoNombre;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.edad = edad;
        this.fechaNacimiento = fechaNacimiento;
        this.curp = curp;
        this.isr = isr;
    }
}
