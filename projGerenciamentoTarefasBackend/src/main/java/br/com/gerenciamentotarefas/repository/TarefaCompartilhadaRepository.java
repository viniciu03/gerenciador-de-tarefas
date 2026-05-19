package br.com.gerenciamentotarefas.repository;

import br.com.gerenciamentotarefas.model.TarefaCompartilhada;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TarefaCompartilhadaRepository extends JpaRepository<TarefaCompartilhada, Long> {

    // Buscar compartilhamentos por tarefa
    List<TarefaCompartilhada> findByTarefaId(Long tarefaId);

    // Buscar tarefas compartilhadas com um usuário
    List<TarefaCompartilhada> findByUsuarioId(Long usuarioId);
}
