package br.com.gerenciamentotarefas.controller;

import br.com.gerenciamentotarefas.model.TarefaCompartilhada;
import br.com.gerenciamentotarefas.repository.TarefaCompartilhadaRepository;
import br.com.gerenciamentotarefas.service.TarefaCompartilhadaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas-compartilhadas")
@CrossOrigin("*")
public class TarefaCompartilhadaController {

    private final TarefaCompartilhadaService service;
    private final TarefaCompartilhadaRepository repository;

    public TarefaCompartilhadaController(TarefaCompartilhadaService service,
                                         TarefaCompartilhadaRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @PostMapping
    public TarefaCompartilhada compartilhar(@RequestBody TarefaCompartilhada obj) {
        return service.salvar(obj);
    }

    @GetMapping
    public List<TarefaCompartilhada> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public TarefaCompartilhada buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping("/usuario/{idUsuario}")
    public List<TarefaCompartilhada> listarPorUsuario(@PathVariable Long idUsuario) {
        return repository.findByUsuarioId(idUsuario);
    }

    @GetMapping("/tarefa/{idTarefa}")
    public List<TarefaCompartilhada> listarPorTarefa(@PathVariable Long idTarefa) {
        return repository.findByTarefaId(idTarefa);
    }

    @PutMapping("/{id}")
    public TarefaCompartilhada atualizar(@PathVariable Long id, @RequestBody TarefaCompartilhada obj) {
        return service.atualizar(id, obj);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}