package com.lucascandido.faculdade.repository;

import com.lucascandido.faculdade.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Professor, Long> { }
