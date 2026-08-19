# Decisões Técnicas

Registro das escolhas feitas durante o projeto — o porquê de cada tecnologia e abordagem.
Atualizar conforme o projeto evolui.

---

## Stack inicial definida

**Decisão:** Java 21 + Spring Boot 3 + Hibernate + MySQL + React

**Contexto:**
Projeto pessoal de habit tracker com objetivo duplo: uso diário e aprendizado de programação.

**Motivos:**
- Java força aprendizado real de Orientação a Objetos desde o início
- Spring Boot é o padrão do mercado Java para APIs REST
- Hibernate evita SQL repetitivo e ensina ORM profissional
- MySQL é o banco relacional mais usado no mercado
- React é o framework frontend mais exigido no mercado
- Separar backend e frontend reflete arquitetura real de produtos profissionais

**Alternativas consideradas:**
- Python + SQLite (descartado: menos representativo do mercado Java)
- Aplicativo desktop nativo (descartado: web tem maior flexibilidade e acesso multiplataforma)

---

## MySQL em vez de SQLite

**Decisão:** Usar MySQL como banco de dados

**Motivos:**
- MySQL é banco de dados cliente-servidor, mais próximo do ambiente real de produção
- Ensina conceitos de conexão, usuários e permissões que o SQLite não exige
- MySQL Workbench facilita visualização e aprendizado de SQL

**Trade-off:**
- Requer servidor MySQL rodando localmente
- Mais configuração inicial do que SQLite

---

## Hibernate como ORM

**Decisão:** Usar Hibernate 6 via Spring Data JPA

**Motivos:**
- Elimina SQL repetitivo de CRUD
- Anotações @Entity ensinam mapeamento objeto-relacional
- Spring Data JPA reduz boilerplate de repositórios
- Padrão da indústria Java

**Atenção registrada:**
- Aprender SQL puro na Fase 2 antes de usar o Hibernate
- Hibernate esconde o SQL — entender o que está por baixo é essencial para depuração

---

## Entidades separadas (Habit, Task, Challenge)

**Decisão:** Manter três entidades distintas em vez de uma entidade genérica com tipo

**Motivos:**
- Cada entidade tem campos específicos (ex: `progress` é exclusivo de Challenge)
- Evita tabela com muitas colunas nulas
- Código mais legível e intuitivo para aprendizado

**Alternativa considerada:**
- Tabela única com campo `type` (descartado: campos inconsistentes por tipo)

---

<!-- Adicione novas decisões aqui conforme o projeto evolui -->
