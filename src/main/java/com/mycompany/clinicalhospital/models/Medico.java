package com.mycompany.clinicalhospital.models;


public class Medico extends Persona {
    private String especialidad;
    private String tarjetaProfesional;
    private int consultorio;

    public Medico() {
    }

    public Medico(String especialidad, String tarjetaProfesional, int consultorio) {
        this.especialidad = especialidad;
        this.tarjetaProfesional = tarjetaProfesional;
        this.consultorio = consultorio;
    }

    public Medico(String especialidad, String tarjetaProfesional, int consultorio, String nombre, int edad, String cedula, String telefono) {
        super(nombre, edad, cedula, telefono);
        this.especialidad = especialidad;
        this.tarjetaProfesional = tarjetaProfesional;
        this.consultorio = consultorio;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getTarjetaProfesional() {
        return tarjetaProfesional;
    }

    public void setTarjetaProfesional(String tarjetaProfesional) {
        this.tarjetaProfesional = tarjetaProfesional;
    }

    public int getConsultorio() {
        return consultorio;
    }

    public void setConsultorio(int consultorio) {
        this.consultorio = consultorio;
    }

    @Override
    public String toString() {
        return "Medico{" + "especialidad=" + especialidad + ", tarjetaProfesional=" + tarjetaProfesional + ", consultorio=" + consultorio + '}';
    }
    
    
    
}
