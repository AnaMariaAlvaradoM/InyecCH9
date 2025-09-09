package com.java9InyecSprgn.InyecSprgn.service;

import com.java9InyecSprgn.InyecSprgn.model.Persona;

import java.util.List;

public interface IservicePersona {
    List<Persona> obtenerTodos();
    Persona obtenerPorId(Long id);
    void guardarPersona(Persona persona);
}
