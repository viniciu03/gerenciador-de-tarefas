package br.com.gerenciamentotarefas.controller;

import br.com.gerenciamentotarefas.model.Tarefa;
import br.com.gerenciamentotarefas.repository.TarefaRepository;
import br.com.gerenciamentotarefas.service.TarefaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
@CrossOrigin("*")
public class TarefaController {

    private final TarefaService service;
    private final TarefaRepository repository;

    public TarefaController(TarefaService service, TarefaRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @PostMapping
    public Tarefa cadastrar(@RequestBody Tarefa obj) {
        return service.salvar(obj);
    }

    @GetMapping
    public List<Tarefa> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Tarefa buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping("/usuario/{idUsuario}")
    public List<Tarefa> listarPorUsuario(@PathVariable Long idUsuario) {
        return repository.findByCriadorId(idUsuario);
    }

    @PutMapping("/{id}")
    public Tarefa atualizar(@PathVariable Long id, @RequestBody Tarefa obj) {
        return service.atualizar(id, obj);
    }

    @PutMapping("/{id}/status")
    public Tarefa atualizarStatus(@PathVariable Long id, @RequestBody Tarefa obj) {
        return service.atualizarStatus(id, obj.getStatus());
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
