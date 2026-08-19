# Arquitetura do Backend

## Visão geral

O backend segue o padrão de camadas do Spring Boot, separando responsabilidades de forma clara. Cada camada tem um papel bem definido e só se comunica com a camada adjacente.

```
Request HTTP
     ↓
Controller       → recebe a requisição, valida entrada, devolve resposta
     ↓
Service          → aplica as regras de negócio
     ↓
Repository       → acessa o banco de dados via JPA/Hibernate
     ↓
MySQL
```

---

## Camadas

### Controller
- Recebe as requisições HTTP do frontend React
- Valida os dados de entrada (DTO)
- Chama o Service correspondente
- Devolve a resposta em JSON
- **Não contém lógica de negócio**

### Service
- Contém toda a lógica de negócio do app
- Exemplo: calcular streaks, gerar resumo do relatório diário
- Chama o Repository para buscar ou salvar dados
- **Não conhece HTTP nem SQL diretamente**

### Repository
- Interface que herda de `JpaRepository`
- Spring Data JPA gera as queries automaticamente
- Queries personalizadas ficam aqui quando necessário
- **Só se comunica com o banco via Hibernate**

### Model (Entidade)
- Classes Java anotadas com `@Entity`
- Mapeadas diretamente para tabelas do MySQL via Hibernate
- Contêm apenas atributos e getters/setters
- **Não contêm lógica de negócio**

### DTO (Data Transfer Object)
- Objetos usados para receber dados do frontend (Request)
- Objetos usados para enviar dados ao frontend (Response)
- Evitam expor a entidade diretamente na API
- **Separam a camada de API da camada de banco**

---

## Entidades principais

| Entidade | Tabela | Descrição |
|---|---|---|
| `Habit` | `habits` | Hábitos diários do usuário |
| `Task` | `tasks` | Tarefas com prazo e prioridade |
| `Challenge` | `challenges` | Desafios pessoais com meta e progresso |
| `DailyReport` | `daily_reports` | Relatório diário com comentário livre |

---

## Decisões de design

- **Por que Spring Boot?** Framework padrão do mercado Java para APIs REST. Evita configuração manual de servidor, injeção de dependência e roteamento.
- **Por que DTO?** Separar o contrato da API do modelo de banco garante que mudanças internas não quebrem o frontend.
- **Por que JPA/Hibernate?** ORM profissional que elimina SQL repetitivo e garante portabilidade entre bancos de dados.
