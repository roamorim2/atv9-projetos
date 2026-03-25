package com.exemplo.projetos.repositories;

import com.exemplo.projetos.entities.Projeto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjetoRepository extends JpaRepository<Projeto, Long> {
}