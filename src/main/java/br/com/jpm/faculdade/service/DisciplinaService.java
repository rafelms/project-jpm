package br.com.jpm.faculdade.service;

import br.com.jpm.faculdade.model.entity.Disciplina;
import br.com.jpm.faculdade.repository.DisciplinaRepository;
import jakarta.persistence.EntityExistsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DisciplinaService {

    @Autowired
    private DisciplinaRepository repository;

    public List<Disciplina> findAll() {
        return repository.findAll();
    }

    public Optional<Disciplina> findById(Long id){
        return repository.findById(id);
    }

    public Disciplina create(Disciplina disciplina){
        Optional<Disciplina> disciplinaExistente = repository.findById(disciplina.getId());
        if (disciplinaExistente.isPresent()) {
            throw new EntityExistsException("Curso já existente");
        }
        return repository.save(disciplina);
    }
}
