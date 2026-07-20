# Cadastro de Contatos

Aplicação web de agenda de contatos, desenvolvida como parte de uma trilha de estudos progressiva em Spring Boot. Este é um **monorepo** contendo o backend (API REST) e o frontend (interface web) do projeto.

## Sobre o projeto

O objetivo é praticar um CRUD completo (Create, Read, Update, Delete) com validação de formulário, agora com **frontend e backend desacoplados**: o backend expõe uma API REST em JSON, e o frontend consome essa API via `fetch`, sem renderização server-side.

Os dados são mantidos em memória (sem banco de dados).

## Estrutura do repositório

```
cadastro-contatos/
├── backend/     → API REST em Spring Boot
├── frontend/    → Interface web (HTML, CSS, JS puro)
└── README.md    → este arquivo
```

Cada pasta possui seu próprio README com instruções específicas de execução.

## Tecnologias utilizadas

**Backend**
- Java
- Spring Boot
- Spring Web (REST)
- Bean Validation
- Lombok

**Frontend**
- HTML5
- CSS3
- JavaScript (vanilla, sem framework)

## Como rodar o projeto completo

O backend e o frontend rodam de forma independente. Para usar a aplicação completa, é necessário ter ambos rodando ao mesmo tempo.

### 1. Rodar o backend

```bash
cd backend
./mvnw spring-boot:run
```

A API estará disponível em `http://localhost:8080`.

### 2. Rodar o frontend

```bash
cd frontend
```

Abra o arquivo `index.html` no navegador (ou utilize uma extensão como Live Server, no VS Code).

O frontend está configurado para consumir a API em `http://localhost:8080`.

> **Atenção:** o backend precisa estar rodando antes de usar o frontend, e o CORS está configurado para aceitar requisições apenas da origem utilizada em desenvolvimento (veja `CorsConfig` no backend).

## Endpoints principais da API

| Método | Rota | Descrição |
|---|---|---|
| POST | `/v1/contatos` | Cria um novo contato |
| GET | `/v1/contatos` | Lista todos os contatos |
| GET | `/v1/contatos/{id}` | Busca um contato específico |
| PUT | `/v1/contatos/{id}` | Atualiza um contato existente |
| DELETE | `/v1/contatos/{id}` | Remove um contato |

## Autor

[Leonardo Cruz de Jesus]
[Link do LinkedIn]https://www.linkedin.com/in/leonardo-cruz-de-jesus-128058337/
