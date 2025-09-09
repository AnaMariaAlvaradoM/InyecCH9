package com.java9InyecSprgn.InyecSprgn.repository;
import com.java9InyecSprgn.InyecSprgn.model.Persona;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PersonaRepository implements IpersonaRepository{
    private List<Persona> personas = new ArrayList<>();
    public PersonaRepository(){
        personas.add(new Persona(1L, "David", "Desarrollador"));
        personas.add(new Persona(2L, "Samuel", "Desarrollador"));
    }
    @Override
    public List<Persona> findAll() {
        return personas;
    }
    @Override
    public Persona findById(Long id) {
        for (Persona persona : personas) {
            if (persona.getId_persona().equals(id)) {
                return persona;
            }
        }
        return null;
    }
    @Override
    public void save(Persona persona) {
        personas.add(persona);
    }
}
