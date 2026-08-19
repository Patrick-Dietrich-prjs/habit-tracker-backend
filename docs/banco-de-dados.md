# Banco de Dados

## Tecnologia

- **MySQL 8** rodando localmente
- **Hibernate 6** como ORM (mapeamento objeto-relacional)
- Acesso via **Spring Data JPA**

---

## Tabelas

### `habits`
Hábitos diários que o usuário quer acompanhar.

| Coluna | Tipo | Descrição |
|---|---|---|
| `id` | INT (PK) | Identificador único |
| `name` | VARCHAR(100) | Nome do hábito |
| `description` | VARCHAR(255) | Descrição opcional |
| `category` | VARCHAR(50) | Categoria (saúde, estudo, etc.) |
| `active` | BOOLEAN | Se o hábito está ativo |
| `created_at` | DATETIME | Data de criação |

---

### `habit_logs`
Registro de cada vez que um hábito foi completado.

| Coluna | Tipo | Descrição |
|---|---|---|
| `id` | INT (PK) | Identificador único |
| `habit_id` | INT (FK) | Referência ao hábito |
| `done_date` | DATE | Data em que foi completado |

**Relacionamento:** `habit_logs.habit_id → habits.id` (muitos logs para um hábito)

---

### `tasks`
Tarefas com prazo e prioridade.

| Coluna | Tipo | Descrição |
|---|---|---|
| `id` | INT (PK) | Identificador único |
| `title` | VARCHAR(100) | Título da tarefa |
| `description` | TEXT | Descrição detalhada |
| `priority` | ENUM | BAIXA / MEDIA / ALTA |
| `due_date` | DATE | Data limite |
| `status` | ENUM | PENDENTE / CONCLUIDA |
| `created_at` | DATETIME | Data de criação |

---

### `challenges`
Desafios pessoais com meta e acompanhamento de progresso.

| Coluna | Tipo | Descrição |
|---|---|---|
| `id` | INT (PK) | Identificador único |
| `title` | VARCHAR(100) | Título do desafio |
| `description` | TEXT | Descrição e regras |
| `goal` | VARCHAR(255) | Meta a atingir |
| `deadline` | DATE | Prazo final |
| `progress` | INT | Progresso atual (0–100) |
| `status` | ENUM | EM_ANDAMENTO / CONCLUIDO / ABANDONADO |
| `created_at` | DATETIME | Data de criação |

---

### `daily_reports`
Relatório gerado ao final de cada dia.

| Coluna | Tipo | Descrição |
|---|---|---|
| `id` | INT (PK) | Identificador único |
| `report_date` | DATE (UNIQUE) | Data do relatório (único por dia) |
| `summary` | TEXT | Resumo automático gerado pelo backend |
| `comment` | TEXT | Comentário livre do usuário |
| `created_at` | DATETIME | Data de criação |

---

## Relacionamentos

```
habits ──────< habit_logs
(1 hábito tem muitos logs)

daily_reports
(independente — agrega dados de todos os outros no fechamento do dia)
```

---

## Configuração de conexão

Arquivo: `src/main/resources/application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/habit_tracker
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

> **Nota:** `ddl-auto=update` faz o Hibernate criar/atualizar as tabelas automaticamente durante o desenvolvimento. Em produção, usar `validate` ou `none`.
