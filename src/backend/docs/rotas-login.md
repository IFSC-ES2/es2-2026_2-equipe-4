# Rotas de login e contas

Todas as rotas usam o prefixo `/api/v1` (contexto definido em `application.properties`). A porta padrão é `8080`. As respostas são JSON em português. Para os exemplos locais, use `http://localhost:8080`.

## Autenticação

### `GET /api/v1/auth/status`

Verifica se o serviço de autenticação está disponível. Não exige token.

Resposta `200`:

```json
{"mensagem":"Serviço de autenticação disponível"}
```

### `POST /api/v1/auth/login`

Autentica uma conta existente. Não exige token.

Requisição:

```json
{"email":"ana@example.com","password":"senha123"}
```

Resposta `200`:

```json
{"token":"<JWT>"}
```

Credenciais inválidas retornam `401`:

```json
{"status":401,"erro":{"mensagem":"E-mail ou senha incorretos"},"path":"/api/v1/auth/login"}
```

Campos ausentes, e-mail inválido ou senha fora do tamanho permitido retornam `400`, com os detalhes em `erro`.

### `GET /api/v1/auth/token`

Valida o JWT apresentado no cabeçalho `Authorization: Bearer <JWT>`. Para um token válido, retorna `200` com `{"mensagem":"Token válido","userId":"<id do usuário autenticado>"}`. Requisições sem token, com token expirado ou inválido recebem `401`.

## Criação e gerenciamento de contas

O segmento `0.0.1` corresponde à versão configurada por `app.api.version`.

### `GET /api/v1/users/createAccount/0.0.1/run`

Verifica se o serviço de contas está disponível. Resposta `200` com mensagem em português.

### `POST /api/v1/users/createAccount/0.0.1/novousers`

Cria uma conta. Não exige token. A senha é armazenada com hash BCrypt; o e-mail é normalizado para minúsculas.

Requisição:

```json
{"nome":"Ana Silva","email":"ana@example.com","password":"senha123"}
```

Sucesso retorna `201`:

```json
{"status":201,"message":"Usuário criado com sucesso","path":"/api/v1/users/createAccount/0.0.1","userId":"<id>"}
```

E-mail já cadastrado retorna `409`; campos inválidos retornam `400`.

### `PUT /api/v1/users/createAccount/0.0.1/atualizar`

Exige token. Atualiza o nome e a senha da conta do usuário autenticado. Envie `nome`, `email` e `password` conforme as mesmas validações da criação; o `email` precisa ser o mesmo do token. Retorna `200` em sucesso, `403` quando o e-mail é de outra conta e `404` quando a conta não existe.

### `DELETE /api/v1/users/createAccount/0.0.1/delete/{id}`

Exige token. Remove a conta pelo identificador, desde que seja a do usuário autenticado. Retorna `204` sem corpo em sucesso e `403` quando o identificador é de outra conta.

## Erros comuns

As respostas de erro incluem `status`, `erro` e `path`. Códigos usados: `400` para corpo/validação inválidos, `401` para autenticação ausente ou inválida, `403` para operação em conta de outro usuário, `404` para recurso inexistente, `405` para método não permitido, `409` para e-mail duplicado, `413` para imagem acima de 5 MB e `500` para falha inesperada no servidor.

Exceção conhecida: o `401` de token ausente ou inválido é gerado pelo filtro de segurança e usa `caminho` no lugar de `path`; o `404` de rota inexistente também usa `caminho`. A unificação está no risco R09.

## Configuração do JWT

Em `application.properties`, `app.jwt.secret` vem da variável `JWT_SECRET`, obrigatória e sem valor padrão; `app.jwt.expiration-ms` define a duração em milissegundos (padrão: 3.600.000 ms, uma hora), com sobrescrita por `JWT_EXPIRATION_MS`. O segredo precisa ter pelo menos 32 bytes para HS256. Em ambiente publicado, configure um segredo privado por variável de ambiente.

## Teste manual

A página de teste em `testes-manuais-python/` foi removida do repositório. Para testar à mão, use as páginas de Cadastro e Login do front-end ou `curl`:

```
curl -X POST http://localhost:8080/api/v1/auth/login -H "Content-Type: application/json" -d '{"email":"ana@example.com","password":"senha123"}'
```
