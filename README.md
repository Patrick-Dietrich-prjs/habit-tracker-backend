# Habit Tracker — Frontend

Interface web desenvolvida em React, responsável pela experiência visual do Habit Tracker. Consome a API REST do backend Java.

## Stack

| Camada | Tecnologia |
|---|---|
| Framework UI | React 18 |
| Linguagem | JavaScript |
| Estilização | Tailwind CSS |
| Chamadas HTTP | Axios |
| Build tool | Vite |
| Roteamento | React Router |

## Pré-requisitos

- Node.js LTS instalado
- Backend Java rodando em `http://localhost:8080`

## Como rodar localmente

```bash
# 1. Instale as dependências
npm install

# 2. Configure a URL da API em:
src/services/api.js

# 3. Rode o projeto
npm run dev
```

A interface sobe em: `http://localhost:5173`

## Estrutura de pastas

```
src/
├── components/     → componentes reutilizáveis (botões, cards, inputs)
├── pages/          → telas principais da aplicação
├── services/       → funções de chamada à API (Axios)
├── hooks/          → hooks customizados do React
└── assets/         → imagens e ícones
```

## Documentação

| Arquivo | Conteúdo |
|---|---|
| [docs/componentes.md](docs/componentes.md) | Mapa dos componentes e suas responsabilidades |
| [docs/telas.md](docs/telas.md) | Descrição de cada tela e seu propósito |

## Status do projeto

- [X] Fase 1 — Ambiente configurado
- [X] Fase 2 — Telas básicas com React
- [X] Fase 3 — Integração com API (Axios)
- [X] Fase 4 — Relatório diário
