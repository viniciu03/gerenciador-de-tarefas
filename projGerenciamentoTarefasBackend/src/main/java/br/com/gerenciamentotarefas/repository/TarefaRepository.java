package br.com.gerenciamentotarefas.repository;

import br.com.gerenciamentotarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

    // Buscar tarefas pelo criador
    List<Tarefa> findByCriadorId(Long criadorId);

    // Buscar tarefas por status
    List<Tarefa> findByStatus(String status);
}