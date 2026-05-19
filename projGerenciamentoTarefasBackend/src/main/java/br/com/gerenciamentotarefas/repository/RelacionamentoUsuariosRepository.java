package br.com.gerenciamentotarefas.repository;

import br.com.gerenciamentotarefas.model.RelacionamentoUsuarios;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RelacionamentoUsuariosRepository extends JpaRepository<RelacionamentoUsuarios, Long> {

    // Buscar amizades enviadas por um usuário
    List<RelacionamentoUsuarios> findByUsuarioId(Long usuarioId);

    // Buscar amizades recebidas
    List<RelacionamentoUsuarios> findByAmigoId(Long amigoId);

    // Buscar relacionamento específico entre dois usuários
    RelacionamentoUsuarios findByUsuarioIdAndAmigoId(Long usuarioId, Long amigoId);
}
