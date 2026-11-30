# API de autenticação e cadastro

A API do backend expõe endpoints públicos para login e criação de conta. As rotas abaixo não exigem token de autenticação. A descrição completa, com respostas e erros, está em [rotas-login.md](rotas-login.md).

## Rotas públicas

### Login

- Método: `POST`
- Rota: `/api/v1/auth/login`
- Descrição: autentica um usuário e retorna um JWT em JSON.
- Body exemplo:

```json
{
  "email": "usuario@email.com",
  "password": "123456"
}
```

- Resposta esperada:

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

- Uso do token em rotas protegidas:

```http
Authorization: Bearer <token>
```

### Verificação da API

- Método: `GET`
- Rota: `/api/v1/auth/status`
- Descrição: endpoint de health check simples.

### Cadastro de usuário

- Método: `POST`
- Rota: `/api/v1/users/createAccount/0.0.1/novousers`
- Descrição: cria um novo usuário no sistema.
- Body exemplo:

```json
{
  "nome": "Maria Silva",
  "email": "maria@email.com",
  "password": "123456"
}
```

### Health check do cadastro

- Método: `GET`
- Rota: `/api/v1/users/createAccount/0.0.1/run`
- Descrição: endpoint de verificação da rota de cadastro.

### Consulta de projetos

- Método: `GET`
- Rotas: `/api/v1/projetos` e `/api/v1/projetos/**` (listagem, detalhe e imagens)
- Descrição: leitura pública dos projetos publicados. Ver [rotas-publicas-de-listagem-de-projetos.md](rotas-publicas-de-listagem-de-projetos.md).

## Rotas protegidas

As demais rotas exigem autenticação por JWT, entre elas a publicação, a edição e a exclusão de projetos e a atualização e a exclusão de contas. Sem token válido, a resposta é `401`. A atualização e a exclusão de conta só são permitidas ao próprio dono; para outra conta, a resposta é `403`.
