package br.com.jpm.faculdade.service;

import br.com.jpm.faculdade.model.entity.Curso;
import br.com.jpm.faculdade.repository.CursoRepository;
import jakarta.persistence.EntityExistsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    @Autowired
    private CursoRepository repository;

    public List<Curso> findAll() {
        return repository.findAll();
    }

    public Optional<Curso> findById(Long id){
        return repository.findById(id);
    }

    public Curso create(Curso curso){
        Optional<Curso> cursoExistente = repository.findById(curso.getId());
        if (cursoExistente.isPresent()) {
            throw new EntityExistsException("Curso já existente");
        }
        return repository.save(curso);
    }
}
