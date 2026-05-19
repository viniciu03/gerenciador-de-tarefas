package br.com.gerenciamentotarefas.controller;

import br.com.gerenciamentotarefas.model.RelacionamentoUsuarios;
import br.com.gerenciamentotarefas.repository.RelacionamentoUsuariosRepository;
import br.com.gerenciamentotarefas.service.RelacionamentoUsuariosService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/relacionamentos")
@CrossOrigin("*")
public class RelacionamentoUsuariosController {

    private final RelacionamentoUsuariosService service;
    private final RelacionamentoUsuariosRepository repository;

    public RelacionamentoUsuariosController(RelacionamentoUsuariosService service,
                                            RelacionamentoUsuariosRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @PostMapping
    public RelacionamentoUsuarios solicitarAmizade(@RequestBody RelacionamentoUsuarios obj) {
        return service.salvar(obj);
    }

    @GetMapping
    public List<RelacionamentoUsuarios> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public RelacionamentoUsuarios buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping("/usuario/{idUsuario}")
    public List<RelacionamentoUsuarios> listarEnviados(@PathVariable Long idUsuario) {
        return repository.findByUsuarioId(idUsuario);
    }

    @GetMapping("/amigo/{idAmigo}")
    public List<RelacionamentoUsuarios> listarRecebidos(@PathVariable Long idAmigo) {
        return repository.findByAmigoId(idAmigo);
    }

    @PutMapping("/{id}")
    public RelacionamentoUsuarios atualizar(@PathVariable Long id, @RequestBody RelacionamentoUsuarios obj) {
        return service.atualizar(id, obj);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}