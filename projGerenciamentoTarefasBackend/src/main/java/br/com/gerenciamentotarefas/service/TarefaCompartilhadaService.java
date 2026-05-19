package br.com.gerenciamentotarefas.service;

import br.com.gerenciamentotarefas.model.TarefaCompartilhada;
import br.com.gerenciamentotarefas.repository.TarefaCompartilhadaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaCompartilhadaService {

    private final TarefaCompartilhadaRepository repository;

    public TarefaCompartilhadaService(TarefaCompartilhadaRepository repository) {
        this.repository = repository;
    }

    public TarefaCompartilhada salvar(TarefaCompartilhada obj) {
        return repository.save(obj);
    }

    public List<TarefaCompartilhada> listar() {
        return repository.findAll();
    }

    public TarefaCompartilhada buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public TarefaCompartilhada atualizar(Long id, TarefaCompartilhada obj) {
        TarefaCompartilhada existente = buscarPorId(id);
        if (existente != null) {
            existente.setStatus(obj.getStatus());
            existente.setTarefa(obj.getTarefa());
            existente.setUsuario(obj.getUsuario());
            return repository.save(existente);
        }
        return null;
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}