package org.kmontano.webapp.jaxws.services;

import jakarta.ejb.Local;
import org.kmontano.webapp.jaxws.models.Curso;

import java.util.List;
import java.util.Optional;

@Local
public interface CursoServicie {
    List<Curso> listar();
    Curso guardar(Curso curso);
    Optional<Curso> porId(Long id);
    void eliminar(Long id);
}
