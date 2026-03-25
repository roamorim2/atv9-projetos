package com.exemplo.projetos.controllers;

import com.exemplo.projetos.entities.Projeto;
import com.exemplo.projetos.services.ProjetoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping(value = "/projetos")
public class ProjetoController {

    @Autowired
    private ProjetoService service;

    @PostMapping
    public Projeto insert(@RequestBody Projeto obj) {
        return service.insert(obj);
    }

    @GetMapping
    public List<Projeto> findAll() {
        return service.findAll();
    }

    @GetMapping(value = "/{id}")
    public Projeto findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @DeleteMapping(value = "/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}