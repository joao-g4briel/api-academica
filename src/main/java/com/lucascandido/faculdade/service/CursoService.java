package com.lucascandido.faculdade.service;

import com.lucascandido.faculdade.entity.Curso;
import com.lucascandido.faculdade.entity.Professor;
import com.lucascandido.faculdade.repository.CursoRepository;
import com.lucascandido.faculdade.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;
    private final ProfessorRepository professorRepository;

    public CursoService(
            CursoRepository cursoRepository,
            ProfessorRepository professorRepository
    ) {
        this.cursoRepository = cursoRepository;
        this.professorRepository = professorRepository;
    }

    public List<Curso> listar() {
        return cursoRepository.findAll();
    }

    public Curso salvar(Curso curso) {

        // Extrai os IDs da lista de professores recebida no JSON
        List<Long> ids = curso.getProfessores()
                .stream()
                .map(Professor::getId)
                .toList();

        // Busca todos os professores de uma vez no banco
        List<Professor> professores = professorRepository.findAllById(ids);

        // Garante que todos os IDs enviados existem no banco
        if (professores.size() != ids.size()) {
            throw new RuntimeException("Um ou mais professores não encontrados");
        }

        curso.setProfessores(professores);

        return cursoRepository.save(curso);
    }

    public Curso atualizar(Long id, Curso dadosNovos) {

        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));

        curso.setNome(dadosNovos.getNome());
        curso.setCargaHoraria(dadosNovos.getCargaHoraria());

        List<Long> ids = dadosNovos.getProfessores()
                .stream()
                .map(Professor::getId)
                .toList();

        List<Professor> professores = professorRepository.findAllById(ids);

        if (professores.size() != ids.size()) {
            throw new RuntimeException("Um ou mais professores não encontrados");
        }

        curso.setProfessores(professores);

        return cursoRepository.save(curso);
    }

    public Curso atualizarCargaHoraria(Long id, Integer cargaHoraria) {

        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));

        curso.setCargaHoraria(cargaHoraria);

        return cursoRepository.save(curso);
    }

    public void deletar(Long id) {

        if (!cursoRepository.existsById(id)) {
            throw new RuntimeException("Curso não encontrado");
        }

        cursoRepository.deleteById(id);
    }
}
