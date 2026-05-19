package br.com.gerenciamentotarefas.service;

import br.com.gerenciamentotarefas.model.Usuario;
import br.com.gerenciamentotarefas.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario salvar(Usuario obj) {
        return usuarioRepository.save(obj);
    }

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    public Usuario atualizar(Long id, Usuario obj) {
        Usuario existente = buscarPorId(id);
        if (existente != null) {
            existente.setNome(obj.getNome());
            existente.setEmail(obj.getEmail());
            existente.setSenha(obj.getSenha());
            return usuarioRepository.save(existente);
        }
        return null;
    }

    public void deletar(Long id) {
        usuarioRepository.deleteById(id);
    }
}