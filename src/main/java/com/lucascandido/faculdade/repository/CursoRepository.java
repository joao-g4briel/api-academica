package com.lucascandido.faculdade.repository;

import com.lucascandido.faculdade.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> { }
