# Gerenciador de Tarefas

API REST para gerenciamento de tarefas, usuários, relacionamentos entre usuários e compartilhamento de tarefas.

> Projeto acadêmico desenvolvido como trabalho da faculdade das matérias de Engenharia de Software e Engenharia de Software.

## Tecnologias

- Java 17
- Spring Boot 3.3.5
- Spring Web
- Spring Data JPA
- Banco de dados H2
- Swagger UI / OpenAPI
- Maven

## Como executar

É necessário ter o Java 17 e o Maven instalados.

No terminal, acesse a pasta do backend e inicie a aplicação:

```bash
cd projGerenciamentoTarefasBackend
mvn spring-boot:run
```

A API ficará disponível em `http://localhost:8081`.

Para gerar o pacote executável:

```bash
mvn clean package
java -jar target/api-escola-conectada-0.0.1-SNAPSHOT.jar
```

## Documentação da API

Com a aplicação em execução, acesse a interface Swagger em:

`http://localhost:8081/swagger-ui.html`

## Rotas disponíveis

Todas as rotas abaixo são relativas à base `http://localhost:8081`.

### Usuários — `/usuarios`

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/usuarios` | Cadastrar usuário |
| `GET` | `/usuarios` | Listar usuários |
| `GET` | `/usuarios/{id}` | Buscar usuário por ID |
| `PUT` | `/usuarios/{id}` | Atualizar usuário |
| `DELETE` | `/usuarios/{id}` | Excluir usuário |

### Tarefas — `/tarefas`

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/tarefas` | Criar tarefa |
| `GET` | `/tarefas` | Listar tarefas |
| `GET` | `/tarefas/{id}` | Buscar tarefa por ID |
| `GET` | `/tarefas/usuario/{idUsuario}` | Listar tarefas de um usuário criador |
| `PUT` | `/tarefas/{id}` | Atualizar tarefa |
| `PUT` | `/tarefas/{id}/status` | Atualizar somente o status |
| `DELETE` | `/tarefas/{id}` | Excluir tarefa |

### Relacionamentos — `/relacionamentos`

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/relacionamentos` | Criar solicitação de relacionamento |
| `GET` | `/relacionamentos` | Listar relacionamentos |
| `GET` | `/relacionamentos/{id}` | Buscar relacionamento por ID |
| `GET` | `/relacionamentos/usuario/{idUsuario}` | Listar relacionamentos enviados pelo usuário |
| `GET` | `/relacionamentos/amigo/{idAmigo}` | Listar relacionamentos recebidos pelo usuário |
| `PUT` | `/relacionamentos/{id}` | Atualizar relacionamento |
| `DELETE` | `/relacionamentos/{id}` | Excluir relacionamento |

### Tarefas compartilhadas — `/tarefas-compartilhadas`

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/tarefas-compartilhadas` | Compartilhar tarefa |
| `GET` | `/tarefas-compartilhadas` | Listar compartilhamentos |
| `GET` | `/tarefas-compartilhadas/{id}` | Buscar compartilhamento por ID |
| `GET` | `/tarefas-compartilhadas/usuario/{idUsuario}` | Listar compartilhamentos de um usuário |
| `GET` | `/tarefas-compartilhadas/tarefa/{idTarefa}` | Listar compartilhamentos de uma tarefa |
| `PUT` | `/tarefas-compartilhadas/{id}` | Atualizar compartilhamento |
| `DELETE` | `/tarefas-compartilhadas/{id}` | Excluir compartilhamento |

## Exemplos de requisição

Criar usuário:

```http
POST /usuarios
Content-Type: application/json
```

```json
{
  "nome": "Ana",
  "email": "ana@example.com",
  "senha": "senha"
}
```

Criar tarefa associada a um usuário existente:

```http
POST /tarefas
Content-Type: application/json
```

```json
{
  "titulo": "Preparar apresentação",
  "descricao": "Organizar os slides da reunião",
  "status": "Pendente",
  "criador": {
    "id": 1
  }
}
```

Atualizar somente o status de uma tarefa:

```http
PUT /tarefas/1/status
Content-Type: application/json
```

```json
{
  "status": "Concluída"
}
```

## Banco de dados

A aplicação usa H2 em modo arquivo. Os dados são armazenados em `projGerenciamentoTarefasBackend/data/tarefasbd`, e o Hibernate atualiza o esquema automaticamente.

O console do H2 está habilitado em `http://localhost:8081/h2-console`. Use a URL JDBC `jdbc:h2:file:./data/tarefasbd`, usuário `sa` e senha em branco.
