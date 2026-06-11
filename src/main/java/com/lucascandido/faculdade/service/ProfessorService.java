package com.lucascandido.faculdade.service;

import com.lucascandido.faculdade.entity.Professor;
import com.lucascandido.faculdade.entity.ProfessorDeletado;
import com.lucascandido.faculdade.repository.ProfessorDeletadoRepository;
import com.lucascandido.faculdade.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfessorService {

    private final ProfessorRepository professorRepository;
    private final ProfessorDeletadoRepository professorDeletadoRepository;

    public ProfessorService(
            ProfessorRepository professorRepository,
            ProfessorDeletadoRepository professorDeletadoRepository
    ) {
        this.professorRepository = professorRepository;
        this.professorDeletadoRepository = professorDeletadoRepository;
    }

    public List<Professor> listar() {
        return professorRepository.findAll();
    }

    public Professor salvar(Professor professor) {
        return professorRepository.save(professor);
    }

    public Professor atualizar(Long id, Professor dadosNovos) {

        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professor não encontrado"));

        professor.setNome(dadosNovos.getNome());
        professor.setEmail(dadosNovos.getEmail());

        return professorRepository.save(professor);
    }

    public Professor atualizarEmail(Long id, String email) {

        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professor não encontrado"));

        professor.setEmail(email);

        return professorRepository.save(professor);
    }

    public void deletar(Long id) {

        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professor não encontrado"));

        // ✅ salva no histórico antes de deletar
        professorDeletadoRepository.save(new ProfessorDeletado(professor));

        professorRepository.deleteById(id);
    }
}
