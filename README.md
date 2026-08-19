# Habit Tracker — Backend

API REST desenvolvida em Java com Spring Boot, responsável por toda a lógica de negócio e persistência de dados do Habit Tracker.

## Stack

| Camada | Tecnologia |
|---|---|
| Linguagem | Java 21 |
| Framework | Spring Boot 3 |
| ORM | Hibernate 6 / JPA |
| Banco de dados | MySQL 8 |
| Gerenciador de dependências | Maven |
| IDE | IntelliJ IDEA Community |

## Pré-requisitos

- Java 21 instalado
- MySQL 8 rodando localmente
- Maven (embutido no IntelliJ)

## Como rodar localmente

```bash
# 1. Clone o repositório
git clone <url-do-repositorio>

# 2. Configure as credenciais do banco em:
src/main/resources/application.properties

# 3. Rode o projeto pelo IntelliJ ou via terminal:
./mvnw spring-boot:run
```

A API sobe em: `http://localhost:8080`

## Configuração do banco

Crie o banco de dados antes de rodar o projeto:

```sql
CREATE DATABASE habit_tracker;
```

Arquivo `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/habit_tracker
spring.datasource.username=root
spring.datasource.password=SUA_SENHA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

## Estrutura de pastas

```
src/main/java/com/patrick/habit_tracker/
├── config/         → configuração de CORS
├── model/          → entidades JPA e enums
├── repository/     → interfaces de acesso ao banco
├── service/        → lógica de negócio
└── controller/     → endpoints REST
```

## Entidades

| Entidade | Tabela | Descrição |
|---|---|---|
| `Habit` | `habits` | Hábitos diários do usuário |
| `HabitLog` | `habit_logs` | Registro de check-ins diários |
| `Task` | `tasks` | Tarefas com prazo e prioridade |
| `Challenge` | `challenges` | Desafios pessoais com meta e progresso |
| `DailyReport` | `daily_reports` | Relatório diário com comentário livre |

## Endpoints principais

| Método | URL | Descrição |
|---|---|---|
| GET | `/api/habits` | Lista todos os hábitos |
| POST | `/api/habits` | Cria um hábito |
| PUT | `/api/habits/{id}` | Atualiza um hábito |
| DELETE | `/api/habits/{id}` | Remove um hábito |
| POST | `/api/habit-logs/{habitId}` | Registra check-in do dia |
| GET | `/api/tasks` | Lista todas as tarefas |
| POST | `/api/tasks` | Cria uma tarefa |
| PATCH | `/api/tasks/{id}/complete` | Marca tarefa como concluída |
| DELETE | `/api/tasks/{id}` | Remove uma tarefa |
| GET | `/api/challenges` | Lista todos os desafios |
| POST | `/api/challenges` | Cria um desafio |
| PATCH | `/api/challenges/{id}/progress` | Atualiza progresso |
| DELETE | `/api/challenges/{id}` | Remove um desafio |
| GET | `/api/daily-reports/today` | Retorna ou cria o relatório de hoje |
| PATCH | `/api/daily-reports/{id}/comment` | Salva comentário do dia |
| GET | `/api/daily-reports` | Lista histórico de relatórios |

## Documentação

| Arquivo | Conteúdo |
|---|---|
| [docs/arquitetura.md](docs/arquitetura.md) | Visão geral das camadas e decisões técnicas |
| [docs/banco-de-dados.md](docs/banco-de-dados.md) | Modelagem das tabelas e relacionamentos |
| [docs/endpoints.md](docs/endpoints.md) | Lista completa dos endpoints da API |
| [docs/decisoes.md](docs/decisoes.md) | Registro das decisões técnicas do projeto |

## Frontend

O frontend React que consome esta API está em um repositório separado:
`habit-tracker-frontend`

## Status do projeto

- [x] Fase 1 — Ambiente configurado
- [x] Fase 2 — Banco de dados modelado
- [x] Fase 3 — API REST funcionando
- [x] Fase 4 — Relatório diário implementado
- [ ] Fase 5 — Refinamentos e uso diário
