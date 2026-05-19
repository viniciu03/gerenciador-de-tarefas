package br.com.gerenciamentotarefas.service;

import br.com.gerenciamentotarefas.model.RelacionamentoUsuarios;
import br.com.gerenciamentotarefas.repository.RelacionamentoUsuariosRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RelacionamentoUsuariosService {

    private final RelacionamentoUsuariosRepository repository;

    public RelacionamentoUsuariosService(RelacionamentoUsuariosRepository repository) {
        this.repository = repository;
    }

    public RelacionamentoUsuarios salvar(RelacionamentoUsuarios obj) {
        return repository.save(obj);
    }

    public List<RelacionamentoUsuarios> listar() {
        return repository.findAll();
    }

    public RelacionamentoUsuarios buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public RelacionamentoUsuarios atualizar(Long id, RelacionamentoUsuarios obj) {
        RelacionamentoUsuarios existente = buscarPorId(id);
        if (existente != null) {
            existente.setUsuario(obj.getUsuario());
            existente.setAmigo(obj.getAmigo());
            existente.setStatus(obj.getStatus());
            return repository.save(existente);
        }
        return null;
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}