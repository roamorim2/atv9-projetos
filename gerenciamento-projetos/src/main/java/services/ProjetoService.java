package com.exemplo.projetos.services;

import com.exemplo.projetos.entities.Projeto;
import com.exemplo.projetos.repositories.ProjetoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProjetoService {

    @Autowired
    private ProjetoRepository repository;

    public List<Projeto> findAll() {
        return repository.findAll();
    }

    public Projeto findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Projeto insert(Projeto obj) {
        return repository.save(obj);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}