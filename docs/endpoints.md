# Endpoints da API

Base URL: `http://localhost:8080/api`

---

## Hábitos `/habits`

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/habits` | Lista todos os hábitos ativos |
| GET | `/habits/{id}` | Busca um hábito por ID |
| POST | `/habits` | Cria um novo hábito |
| PUT | `/habits/{id}` | Atualiza um hábito |
| DELETE | `/habits/{id}` | Remove um hábito |
| POST | `/habits/{id}/check` | Registra conclusão do hábito no dia |

---

## Tarefas `/tasks`

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/tasks` | Lista todas as tarefas |
| GET | `/tasks?status=PENDENTE` | Filtra por status |
| GET | `/tasks/{id}` | Busca uma tarefa por ID |
| POST | `/tasks` | Cria uma nova tarefa |
| PUT | `/tasks/{id}` | Atualiza uma tarefa |
| PATCH | `/tasks/{id}/complete` | Marca tarefa como concluída |
| DELETE | `/tasks/{id}` | Remove uma tarefa |

---

## Desafios `/challenges`

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/challenges` | Lista todos os desafios |
| GET | `/challenges/{id}` | Busca um desafio por ID |
| POST | `/challenges` | Cria um novo desafio |
| PUT | `/challenges/{id}` | Atualiza um desafio |
| PATCH | `/challenges/{id}/progress` | Atualiza o progresso |
| DELETE | `/challenges/{id}` | Remove um desafio |

---

## Relatório Diário `/reports`

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/reports` | Lista todos os relatórios |
| GET | `/reports/today` | Retorna (ou gera) o relatório de hoje |
| GET | `/reports/{date}` | Busca relatório por data (yyyy-MM-dd) |
| PATCH | `/reports/{id}/comment` | Adiciona ou edita comentário livre |

---

## Convenções

- Todos os endpoints retornam **JSON**
- Datas no formato **ISO 8601**: `yyyy-MM-dd`
- Códigos de resposta:
  - `200` — sucesso
  - `201` — criado com sucesso
  - `400` — dados inválidos
  - `404` — recurso não encontrado
  - `500` — erro interno do servidor

---

> **Como testar:** Use o **Postman** ou **Insomnia** para testar os endpoints antes de conectar ao frontend React.
