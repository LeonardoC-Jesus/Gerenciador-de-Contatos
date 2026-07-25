# Cadastro de Contatos — Backend

API REST desenvolvida em Spring Boot para gerenciamento de uma agenda de contatos (nome, e-mail e telefone). Este é o backend do projeto — para a visão geral e instruções de execução completa (backend + frontend), veja o [README da raiz](../README.md).

## Sobre

Esta API expõe operações de CRUD (Create, Read, Update, Delete) para contatos, com validação de dados via Bean Validation, tratamento centralizado de erros e suporte a CORS para consumo por um frontend separado. Os dados são mantidos em memória durante a execução da aplicação (sem persistência em banco de dados).

## Tecnologias utilizadas

- Java
- Spring Boot
- Spring Web
- Bean Validation (Jakarta Validation)
- Lombok

## Como rodar localmente

Pré-requisitos: Java 17+ instalado (o projeto usa o Maven Wrapper, não precisa ter Maven instalado separadamente).

```bash
cd backend
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`.

## Endpoints

### Criar contato
`POST /v1/contatos`

**Request body:**
```json
{
  "nome": "Maria Silva",
  "email": "maria.silva@email.com",
  "telefone": "(11) 91234-5678"
}
```

**Response — 201 Created:**
```json
{
  "id": 1,
  "nome": "Maria Silva",
  "email": "maria.silva@email.com",
  "telefone": "(11) 91234-5678"
}
```

**Response — 400 Bad Request (validação):**
```json
{
  "message": "Erro de validação",
  "erros": {
    "email": "deve ser um endereço de e-mail bem formado",
    "telefone": "Telefone inválido. Formato esperado: (DD) XXXXX-XXXX"
  }
}
```

---

### Listar todos os contatos
`GET /v1/contatos`

**Response — 200 OK:**
```json
[
  {
    "id": 1,
    "nome": "Maria Silva",
    "email": "maria.silva@email.com",
    "telefone": "(11) 91234-5678"
  }
]
```

---

### Buscar contato por id
`GET /v1/contatos/{id}`

**Response — 200 OK:** mesmo formato do objeto acima.

**Response — 404 Not Found:**
```json
{
  "message": "Contato não encontrado com o id: 99"
}
```

---

### Atualizar contato
`PUT /v1/contatos/{id}`

**Request body:** mesmo formato do POST.

**Response — 200 OK:** contato atualizado.
**Response — 404 Not Found:** caso o id não exista.
**Response — 400 Bad Request:** caso a validação falhe.

---

### Remover contato
`DELETE /v1/contatos/{id}`

**Response — 204 No Content:** remoção realizada com sucesso.

## Validações

| Campo | Regra |
|---|---|
| nome | Obrigatório, não pode ser vazio |
| email | Obrigatório, deve estar em formato válido (`@Email`) |
| telefone | Obrigatório, deve seguir o formato `(DD) 9XXXX-XXXX`, validado através de uma anotação customizada (`@Telefone`) |

## Decisões técnicas

- **API REST:** toda comunicação do backend é em JSON, consumida por um frontend desacoplado (ver pasta `../frontend`).
- **IDs gerados em memória:** os identificadores são gerados por um contador incremental no `ContatoService`, simulando o comportamento de uma chave primária auto-incrementada.
- **Validação customizada de telefone:** em vez de validar o formato manualmente dentro do service, foi criada uma anotação própria (`@Telefone`) seguindo o mesmo padrão do Bean Validation nativo (`@Email`, `@NotBlank`), tornando a regra reutilizável e declarativa.
- **Tratamento de erros centralizado:** um `@RestControllerAdvice` único trata tanto erros de validação (`MethodArgumentNotValidException`, retornando os erros por campo) quanto exceções de negócio (ex: contato não encontrado, retornando 404), mantendo o padrão de resposta de erro consistente em toda a API.
- **CORS configurado explicitamente:** como o frontend roda em uma origem diferente do backend, o CORS é liberado apenas para a origem de desenvolvimento do frontend, evitando expor a API a qualquer origem (`*`).

## Estrutura de pacotes

```
com.seuprojeto.contatos
├── controller
├── service
├── model
├── dto
├── exception
├── config
└── validation
```