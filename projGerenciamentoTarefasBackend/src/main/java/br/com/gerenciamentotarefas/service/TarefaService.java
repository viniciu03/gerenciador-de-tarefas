package br.com.gerenciamentotarefas.service;

import br.com.gerenciamentotarefas.model.Tarefa;
import br.com.gerenciamentotarefas.repository.TarefaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public Tarefa salvar(Tarefa obj) {
        return tarefaRepository.save(obj);
    }

    public List<Tarefa> listar() {
        return tarefaRepository.findAll();
    }

    public Tarefa buscarPorId(Long id) {
        return tarefaRepository.findById(id).orElse(null);
    }

    public Tarefa atualizar(Long id, Tarefa obj) {
        Tarefa existente = buscarPorId(id);
        if (existente != null) {
            if (obj.getTitulo() != null) {
                existente.setTitulo(obj.getTitulo());
            }
            if (obj.getDescricao() != null) {
                existente.setDescricao(obj.getDescricao());
            }
            if (obj.getStatus() != null) {
                existente.setStatus(obj.getStatus());
            }
            if (obj.getCriador() != null) {
                existente.setCriador(obj.getCriador());
            }
            return tarefaRepository.save(existente);
        }
        return null;
    }

    public Tarefa atualizarStatus(Long id, String status) {
        Tarefa existente = buscarPorId(id);
        if (existente != null) {
            existente.setStatus(status);
            return tarefaRepository.save(existente);
        }
        return null;
    }

    public void deletar(Long id) {
        tarefaRepository.deleteById(id);
    }
}
