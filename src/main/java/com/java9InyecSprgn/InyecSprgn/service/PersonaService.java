package com.java9InyecSprgn.InyecSprgn.service;

import com.java9InyecSprgn.InyecSprgn.model.Persona;
import com.java9InyecSprgn.InyecSprgn.repository.IpersonaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PersonaService implements IservicePersona{
    private IpersonaRepository personaRepository;
    @Autowired
    public PersonaService(IpersonaRepository personaRepository){
        this.personaRepository = personaRepository;
    }
    @Override
    public List<Persona> obtenerTodos() {
        return personaRepository.findAll();
    }
    @Override
    public Persona obtenerPorId(Long id) {
        return personaRepository.findById(id);
    }
    @Override
    public void guardarPersona(Persona persona) {
        personaRepository.save(persona);
    }
}
