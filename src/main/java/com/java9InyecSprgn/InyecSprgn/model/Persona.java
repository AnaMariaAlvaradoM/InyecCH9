package com.java9InyecSprgn.InyecSprgn.model;


public class Persona {
    private Long id_persona;
    private String nombre;
    private String cargo;

    public Persona() {
    }

    public Persona(Long id_persona, String nombre, String cargo) {
        this.id_persona = id_persona;
        this.nombre = nombre;
        this.cargo = cargo;
    }

    public Long getId_persona() {
        return id_persona;
    }

    public void setId_persona(Long id_persona) {
        this.id_persona = id_persona;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
}
