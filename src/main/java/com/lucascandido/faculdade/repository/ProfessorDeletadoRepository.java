package com.lucascandido.faculdade.repository;

import com.lucascandido.faculdade.entity.ProfessorDeletado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfessorDeletadoRepository extends JpaRepository<ProfessorDeletado, Long> {}
