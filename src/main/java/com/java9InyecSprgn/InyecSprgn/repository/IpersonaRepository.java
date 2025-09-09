package com.java9InyecSprgn.InyecSprgn.repository;
import com.java9InyecSprgn.InyecSprgn.model.Persona;
import java.util.List;

public interface IpersonaRepository {
    List<Persona> findAll();
    Persona findById(Long id);
    void save(Persona persona);
}
