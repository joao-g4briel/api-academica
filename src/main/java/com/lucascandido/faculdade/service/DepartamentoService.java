package com.lucascandido.faculdade.service;

import com.lucascandido.faculdade.entity.Departamento;
import com.lucascandido.faculdade.entity.Professor;
import com.lucascandido.faculdade.repository.DepartamentoRepository;
import com.lucascandido.faculdade.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartamentoService {

    private final DepartamentoRepository departamentoRepository;
    private final ProfessorRepository professorRepository;

    public DepartamentoService(
            DepartamentoRepository departamentoRepository,
            ProfessorRepository professorRepository
    ) {
        this.departamentoRepository = departamentoRepository;
        this.professorRepository = professorRepository;
    }

    public List<Departamento> listar() {
        return departamentoRepository.findAll();
    }

    public Departamento salvar(Departamento departamento) {
        return departamentoRepository.save(departamento);
    }

    public Departamento atribuirProfessores(Long departamentoId, List<Long> professorIds) {

        Departamento departamento = departamentoRepository.findById(departamentoId)
                .orElseThrow(() -> new RuntimeException("Departamento não encontrado"));

        List<Professor> professores = professorRepository.findAllById(professorIds);

        if (professores.size() != professorIds.size()) {
            throw new RuntimeException("Um ou mais professores não encontrados");
        }

        departamento.getProfessores().addAll(professores); // adiciona sem substituir os existentes

        return departamentoRepository.save(departamento);
    }

    public void deletar(Long id) {

        if (!departamentoRepository.existsById(id)) {
            throw new RuntimeException("Departamento não encontrado");
        }

        departamentoRepository.deleteById(id);
    }
}
