# Entrega 11 — Defesa Técnica — Equipe 4

## Identificação

- Equipe: es2-2026_2-equipe-4
- Projeto: PublicaIFSC — vitrine de projetos universitários
- Integrantes: Bernardo Vieira de Souza, Gabriel Ferreira de Souza da Silva, Juliano Tavares da Silva, Marcos Júnior Lemes Ferreira, Pedro Henrique Bernhardt Valete
- Data da defesa: 25/11/2026

## Perguntas individuais

### Bernardo Vieira de Souza

**B1. Reengenharia (7.3)**

*Objetivo da pergunta:* confirmar a autoria e se entende a única reengenharia documentada pela equipe. Verificar se sabe justificar uma extração de responsabilidade, demonstrar que o comportamento foi preservado por testes e interpretar uma métrica de acoplamento que piorou numericamente, sem tratá-la isoladamente.

Você fez a extração do `ArmazenamentoArquivoService` (commit `88c93ba`, issue #131). Abra o commit e mostre o antes e o depois do `ProjetoService`. Por que extrair? Como vocês garantiram que o comportamento foi preservado? A tabela de `REENGENHARIA.md` mostra as dependências internas do `ProjetoService` subindo de 5 para 6: isso piorou o design?

- **Resposta esperada:** antes, o `ProjetoService` cuidava de dados e autoria dos projetos e também validava arquivos e gravava no GridFS (`GridFsTemplate`, `Document`, `ObjectId`), o que obrigava a simular o banco nos testes de upload. Depois, o novo serviço concentra o armazenamento e o `ProjetoService` apenas delega (`salvarArquivo`, `buscarArquivo`). Preservação: rotas, campos e mensagens mantidos; testes `ArmazenamentoArquivoServiceTest`, `ProjetoUploadControllerTest` e os de autoria executados antes e depois, com a limitação do MongoDB simulado. Métrica: o `ProjetoService` deixou de usar três tipos de armazenamento e ganhou uma dependência para o novo serviço; o acoplamento total subiu, mas ficou concentrado e a coesão aumentou. Acoplamento e coesão devem ser lidos juntos. Mencionar `scripts/medir_armazenamento.py`.

- **Nota:** 7

**B2. Arquitetura e modularização (4.3)**

*Objetivo da pergunta:* verificar se entende a decisão de modularização do frontend (sessão centralizada num provedor de contexto). Verificar também se reconhece as implicações de segurança do armazenamento do token e distingue a validação no cliente, que é só de UX, da autorização real, que é do backend.

Você criou o `ProvedorSessao.jsx` e o `contextoSessao.js` (commit `9021c49`, "encerra sessões expiradas"). Por que isolar a sessão num provedor de contexto em vez de cada página ler o token? Onde o token fica guardado, como a expiração é detectada e que risco essa escolha traz?

- **Resposta esperada:** o provedor centraliza o estado da sessão e o expõe às páginas via contexto, separando a regra de sessão da interface (um único ponto para ler, validar e encerrar a sessão). O token fica no `localStorage` (`chaveToken`); a expiração é lida do campo `exp` do JWT (`lerSessao`, comparando com `Date.now()`), a sessão é encerrada e o usuário é levado ao login com mensagem; o evento `storage` sincroniza abas. Risco: `localStorage` é acessível a qualquer script da página, portanto vulnerável a XSS; a alternativa seria cookie `HttpOnly`. A validação no cliente é só de UX: a autorização real é do backend.

- **Nota:** 3

**B3. Modelagem como documentação mínima (4.4)**

*Objetivo da pergunta:* avaliar se sabe julgar se a documentação arquitetural cumpre sua função (orientar uma mudança real), em vez de apenas existir. Verificar se reconhece as divergências entre `ARQUITETURA.md` e a RC (A5 da Entrega 9) e se propõe documentação mínima e útil, ligada às fronteiras do código.

Você documentou a "arquitetura real do MVP" (commit `bc893fc`) e revisou as ADRs. Suponha que um novo integrante entre amanhã com a tarefa de trocar o GridFS por um armazenamento externo de objetos (por exemplo, S3), consultando apenas a documentação. Com o `ARQUITETURA.md` e os diagramas atuais, ele conseguiria localizar o que mudar? Que documentação mínima você produziria para essa mudança?

- **Resposta esperada:** hoje não: `ARQUITETURA.md` e os diagramas não refletem integralmente a RC (A5 da Entrega 9) e não mostram o `ArmazenamentoArquivoService`, o GridFS nem o Render/Atlas. Documentação mínima: um diagrama de componentes com a fronteira do armazenamento (quem chama o serviço e o que ele expõe), uma ADR nova que substitua a decisão do GridFS (contexto, alternativas, consequências) e a lista de pontos afetados (rotas de imagem, testes, variáveis de ambiente). Diferencial: perceber que o `ProjetoService` depende da classe concreta e propor uma interface de armazenamento com implementações para GridFS e S3, o que reduz a mudança a uma nova implementação. A documentação deve ser mantida pela DoD de cada PR que altera a estrutura.

- **Nota:** 7

### Gabriel Ferreira de Souza da Silva

**G1. Estratégia de testes para CI/CD (5.2)**

*Objetivo da pergunta:* confirmar a autoria sobre um dos seus poucos commits de implementação e verificar se entende por que a estratégia de testes da equipe, com a API simulada nos testes do frontend, deixou passar um defeito de integração (A1 da Entrega 8). Verificar também se sabe propor o tipo de teste que o detectaria.

No commit `f90326d` ("apagar apenas próprios projetos") você alterou o tratamento da exclusão em `Projetos.jsx`. Abra o diff: o que o código fazia antes nos ramos `else` e `catch`? Como isso, somado aos testes com a API simulada, deixou passar uma interface com exclusão sem endpoint correspondente (A1 da Entrega 8)? Que teste teria detectado o defeito?

- **Resposta esperada:** antes, o código removia o projeto da lista mesmo quando a API respondia erro ou a requisição falhava, ou seja, a interface mostrava sucesso para uma operação que não existia no backend. O commit passou a exibir mensagens de erro, mas o endpoint `DELETE` só surgiu depois. Os testes do frontend simulavam a API, então nenhum deles verificava o contrato real. Teria detectado: teste de contrato ou de integração frontend-API (ou um teste E2E no pipeline) e, no próprio frontend, um teste que simulasse resposta 404/403 e esperasse que o projeto permanecesse na lista.

- **Nota:** 3

**G2. Refatoração orientada a design (4.5)**

*Objetivo da pergunta:* verificar se domina o código que escreveu na galeria a ponto de explicá-lo sem ler e de identificar seus problemas de design (acúmulo de responsabilidades). Verificar também se sabe propor uma refatoração concreta que preserve o comportamento por testes.

Você escreveu boa parte da galeria em `Projetos.jsx` (commits `a2daafc`, `a9b4478`). Hoje o arquivo tem cerca de 250 linhas, com requisições, estado, modal, confirmação de exclusão e estilos *inline*. Que problemas de design isso traz e como você o refatoraria?

- **Resposta esperada:** o componente acumula responsabilidades (busca de dados, paginação, exclusão, apresentação e estilo), o que aumenta a complexidade, dificulta testes e espalha a dependência da API. Refatoração: extrair as chamadas para um módulo de serviço ou *hook* (por exemplo, `useProjetos`), separar componentes de apresentação (cartão, modal, confirmação) e mover estilos para CSS, mantendo o comportamento e cobrindo-o com testes antes da mudança. Deve explicar o próprio código sem leitura.

- **Nota:** 7

**G3. Pull requests e *code review* (2.2)**

*Objetivo da pergunta:* verificar se a contribuição rastreável é sobretudo de revisões, sabe conduzir uma revisão de código sob pressão de prazo e reconhece os limites das próprias revisões. Gabriel registrou 11 aprovações em PRs (#3, #73, #82, #83, #107, #110, #114, #157, #158, #220 e #221), nenhuma com pedido de mudança nem comentário em linha de código; os textos, quando existem, são “Ta beleza!” ou “de boas”.

*Situação:* é o dia do prazo da entrega, às 23h25. Chega para sua revisão o PR `entrega-n` → `main` com 62 arquivos alterados, +2.403/−431 linhas e 84 commits, misturando backend, frontend, testes, workflows e documentação. Todos os checks do CI estão verdes. O autor pede: “aprova aí que o prazo é 23h59”. (Esse é o tamanho real do PR #226, aberto às 23h25 de 18/11 e integrado às 23h35, com uma única aprovação, “ok”.). Você aprovaria? Em 30 minutos, o que revisaria primeiro, e por quê?

- **Resposta esperada:** Não aprovaria às cegas. Com tempo curto, priorizaria pelo risco: código de produção do backend (segurança, autorização, persistência, como `ProjetoService`, `Authorization.java` e `application.properties`), depois mudanças de configuração e deploy (workflows, `docker-compose.yml`, `.env.example`), depois frontend, e por último documentação. Verificaria também se cada mudança tem teste e se os PRs menores já revisados na branch `entrega-n` cobrem parte do conteúdo. A resposta é melhor quando registra no PR o que foi e o que não foi revisado, em vez de apenas “ok”. Recusar a aprovação com justificativa também é aceitável, desde que se proponha como integrar.

- **Nota:** 7

### Juliano Tavares da Silva

**J1. Integração contínua (6.1)**

*Objetivo da pergunta:* confirmar a autoria sobre a correção de uma condição de corrida no cadastro de contas e verificar se ele sabe:

- explicar por que a verificação no código (`existsByEmail`) não basta e por que o índice único no banco resolve;
- dizer o que o teste concorrente de fato prova;
- explicar como o pipeline consegue executar esse teste contra um MongoDB real, coisa que um teste com o banco simulado não faria.

*Contexto para o integrante:* em 18/11 você fez dois commits:

- `d58b3ca` (“ativa índice único de e-mail”): acrescentou `spring.data.mongodb.auto-index-creation=true` ao `application.properties`;
- `df74e1a` (“cobre cadastro concorrente e gestão da conta”): criou em `AuthHttpIntegrationTest` o teste `cadastrosConcorrentesCriamUmaUnicaConta`, que envia ao mesmo tempo dois `POST /users/createAccount/0.0.1/novousers` com o mesmo e-mail (um deles em maiúsculas) e espera os códigos `[201, 409]` e uma única conta no banco.

O `UserService.createUser` normaliza o e-mail, consulta `existsByEmail` e só depois chama `save`. A entidade `User` já tinha `@Indexed(unique = true)` no campo `email`.

Perguntas, nesta ordem:

1. Antes do `d58b3ca`, a anotação `@Indexed(unique = true)` já existia. Por que ela não impedia contas duplicadas? O que a propriedade que você acrescentou muda?
2. Se o `createUser` já consulta `existsByEmail` antes de salvar, como duas requisições simultâneas conseguiam criar duas contas com o mesmo e-mail? Com o índice, de onde vem o 409 da segunda requisição?
3. O teste dispara as duas requisições com `sendAsync`. Ele garante que elas foram de fato concorrentes? Se o índice fosse removido, o teste falharia sempre?
4. Esse teste precisa de um MongoDB real. Mostre no `ci.yml` como o pipeline o fornece e como o teste descobre o endereço do banco no CI.
5. Suponha que o banco do Atlas já tenha, antes do deploy, duas contas com o mesmo e-mail (por exemplo, cadastradas antes da normalização para minúsculas). O que aconteceria ao publicar essa versão no Render?

- **Resposta esperada:**
  1. No Spring Data MongoDB, `@Indexed` só declara o índice. A criação automática a partir das anotações vem desligada por padrão nas versões recentes, de modo que o índice não existia no banco e nada impedia o duplicado. Com `auto-index-creation=true`, o Spring cria o índice único ao iniciar a aplicação, e o próprio MongoDB passa a rejeitar o segundo documento com o mesmo e-mail.
  2. É uma corrida do tipo *check-then-act* (verificar e depois agir). As duas requisições executam `existsByEmail` antes de qualquer uma salvar, as duas recebem `false` e as duas chamam `save`. Sem uma restrição no banco, as duas gravam. Com o índice, o MongoDB recusa o segundo `insert`, o Spring traduz o erro em `DuplicateKeyException` (subclasse de `DataIntegrityViolationException`) e o `GlobalExceptionHandler` responde 409 com “Já existe um registro com os dados informados”. A requisição que perde a corrida antes da gravação recebe o 409 pelo caminho normal do `AccountController`. A `existsByEmail` continua útil para a mensagem no caso comum, mas a garantia é do banco. Isso só funciona porque o e-mail é normalizado (`trim().toLowerCase(Locale.ROOT)`) antes de gravar; por isso o teste usa uma das variantes em maiúsculas.
  3. Não garante. `sendAsync` dispara as duas requisições quase ao mesmo tempo, mas o escalonamento das threads pode fazer uma terminar antes de a outra começar. Nesse caso, o 409 vem da `existsByEmail` e o teste passaria mesmo sem o índice. O teste é útil, mas não é determinístico em detectar a regressão. Uma resposta forte complementa com uma prova determinística da garantia do banco, que o próprio commit inclui: o teste de duplicidade insere diretamente pelo `userRepository.insert` e espera `DuplicateKeyException`, sem depender de concorrência. Outra opção seria forçar o entrelaçamento, por exemplo com um `CountDownLatch`.
  4. O job `backend-tests` declara um contêiner de serviço `mongodb` com a imagem `mongo:8`, publicado na porta 27017, e define `SPRING_MONGODB_URI: mongodb://localhost:27017/testdb` no passo `./gradlew test`. No teste, `@DynamicPropertySource` chama `uriBancoDeTeste()`, que usa `TEST_MONGODB_URI` se existir. Caso contrário, aproveita a `SPRING_MONGODB_URI` e troca o nome do banco por `publicaifsc_auth_test`, isolando os dados do teste. É isso que torna o teste de integração reprodutível no pipeline. Diferencial: notar que, sem nenhuma variável, o método recorre a uma URI com `admin:admin123`, credenciais retiradas do código no `8c0f085` mas que ainda aparecem nesse teste.
  5. Ao iniciar, o Spring tentaria criar o índice único sobre dados que já violam a restrição, e o MongoDB recusaria a criação. Dependendo da configuração, a aplicação falha ao subir ou sobe sem o índice, reabrindo a corrida. Como o Render publica cada merge na `main` automaticamente, isso só seria percebido em produção. A solução é verificar e tratar os duplicados no Atlas antes do deploy (consulta de agregação por e-mail normalizado) e preferir uma migração explícita do índice a depender da criação automática na inicialização. O CI não detectaria o problema, porque sempre parte de um banco vazio.

- **Nota:** 7

**J2. Testes automatizados e manutenção (5.3)**

*Objetivo da pergunta:* verificar se sabe explicar o teste e a correção que escreveu e delimitar com precisão o que eles protegem. A pergunta distingue a troca de imagem, que ficou protegida, da edição completa em duas requisições, que continua sem atomicidade (A2 da Entrega 9). Verifica-se assim se o integrante evita superestimar a cobertura dos próprios testes.

Nos commits `20706d2` e `f77b3b6` você testou o fluxo de imagens e passou a remover a imagem nova quando o projeto não é atualizado. Explique o teste e a correção. A edição completa, feita pelo frontend em duas requisições (metadados e depois imagem), ficou protegida?

- **Resposta esperada:** o teste `trocarImagemDeProjetoExcluidoDuranteUploadRemoveArquivoNovo` simula o projeto excluído durante o upload (`atualizarImagens` retorna 0) e verifica que só o arquivo recém-salvo é removido via `removerArquivo`, e não a imagem antiga, evitando arquivo órfão no GridFS. Os testes de `20706d2` cobrem o fluxo HTTP de imagens e a falha no upload. A correção protege apenas a troca de imagem. A edição completa continua sem atomicidade: se `PUT /projetos/{id}` tiver sucesso e `PUT /projetos/{id}/imagem` falhar, o projeto fica com os dados novos e a imagem antiga, sem rollback (A2 da Entrega 9). Propor endpoint único ou compensação e o teste correspondente.

- **Nota:** 0

**J3. Qualidade como critérios verificáveis (5.1)**

*Objetivo da pergunta:* avaliar se, como responsável por qualidade, sabe transformar uma percepção vaga do usuário num critério verificável (atributo, métrica, limite e forma de medição). Verificar também se reconhece que as métricas atuais da equipe não captariam um problema real do ambiente publicado: a hibernação da API no plano gratuito do Render.

Suponha que usuários relatem que a galeria leva cerca de 40 segundos para abrir na primeira visita da manhã. Como transformar essa reclamação em um critério de qualidade verificável (atributo, métrica, limite, forma de medição) e que solução vocês proporiam? 

- **Resposta esperada:** a causa provável é a API no plano gratuito do Render, que dorme após 15 minutos sem uso. Atributo: eficiência de desempenho ou disponibilidade (ausente entre os priorizados em `qualidade.md`: confiabilidade, manutenibilidade, segurança e capacidade de interação). Critério: tempo da primeira resposta de `/projetos` abaixo de um limite (por exemplo, p95 < 3 s), medido por requisição agendada ou monitor externo, com registro em ficha própria. Soluções: plano que não hiberne, aquecimento agendado respeitando os termos do provedor, e mensagem de carregamento no frontend. Deve distinguir esse critério dos já existentes (cobertura M-03, densidade de defeitos M-06), que não detectariam o problema.

- **Nota:** 3

### Marcos Júnior Lemes Ferreira

**M1. Padrões de projeto OO (4.2)**

*Objetivo da pergunta:* verificar se, como autor de `PADROES-DE-PROJETO.md`, sabe reconhecer um padrão no código que ele próprio escreveu (Chain of Responsibility no filtro JWT) e distinguir padrão GoF, padrão de framework e padrão arquitetural. Verificar também se avalia criticamente onde a regra de propriedade foi colocada. Na Entrega 6, dois padrões justificados não foram entregues (A8).

Você implementou o sistema JWT (commit `38bd186`) e a verificação de dono da conta (commit `a040582`). O `JwtAuthenticationFilter` participa da cadeia de filtros do Spring Security: que padrão é esse e como o filtro decide repassar a requisição? Em `a040582`, por que a verificação de dono ficou no controller, e não no service ou na configuração de segurança?

- **Resposta esperada:** Chain of Responsibility. O filtro estende `OncePerRequestFilter`, lê o cabeçalho `Authorization`, valida o token com `JwtUtil` e, se válido, preenche o `SecurityContext`; em qualquer caso chama `filterChain.doFilter(...)`, e a negação fica com as regras de `Authorization.java` adiante. Sobre `a040582`: a regra de propriedade depende do usuário autenticado e do recurso, por isso não cabe numa regra de rota; colocá-la no controller funciona, mas espalha a regra (os projetos fazem a mesma checagem no `ProjetoService`). Valoriza-se distinguir padrão GoF de padrão arquitetural e de framework, e reconhecer que a equipe não implementou padrão GoF próprio.

- **Nota:** 7

**M2. Containers como meio de reprodutibilidade (6.4)**

*Objetivo da pergunta:* confirmar a autoria sobre a retirada das credenciais do código e verificar se entende que remover um segredo do arquivo não o remove do histórico do Git. Verificar também se sabe explicar como o sistema é reproduzido com Docker Compose e variáveis obrigatórias.

No commit `8c0f085` você retirou os dados sensíveis do código e criou o `.env.example`. O que estava versionado antes? O problema foi resolvido só com esse commit? Como alguém sobe o sistema hoje com Docker Compose?

- **Resposta esperada:** **fato verificável:** antes de 09/11, o repositório tinha `admin`/`admin123` no `docker-compose.yml` e no `application.properties` e um valor padrão para o segredo JWT (`chave-super-forte-impossivel-de-adivinhar-...`). O commit passou tudo para variáveis obrigatórias (`${JWT_SECRET:?...}`), mas os valores continuam no histórico do Git: seria preciso trocá-los (o do Render e o do Atlas não podem ser esses) e não reutilizá-los. Execução: `cp .env.example .env`, definir as variáveis e rodar `docker compose up --build`. Mencionar a imagem `mongo:8` fixada no lugar de `latest` e a divergência do seed entre `.env.example` e Compose.

- **Nota:** 7

**M3. Métricas, estimativa e previsão (3.2)**

*Objetivo da pergunta:* avaliar se sabe usar os dados históricos do próprio projeto para estimar e prever, com faixa e reserva para risco, em vez de dar palpites. Verificar também se reconhece a fragilidade da métrica sob sua responsabilidade (M-02, coletada manualmente e sem comando reproduzível) como apoio a decisões.

Suponha que a equipe tivesse mais uma sprint de duas semanas para implementar a busca textual, que ficou fora do MVP. Usando os dados históricos das métricas do projeto, como vocês estimariam o esforço e preveriam se a funcionalidade cabe na sprint? 

- **Resposta esperada:** decompor a funcionalidade (índice de texto no MongoDB ou Atlas Search, parâmetro na rota de listagem, campo de busca no frontend, testes e aceitação) e estimar com base no histórico: issues fechadas por sprint (M-07, por exemplo 7 de 18 no milestone em 01/10), retrabalho (M-05 ≈ 43%) e variação de escopo (M-08), usando faixa em vez de valor único e reserva para risco. A M-02 indicaria onde a mudança é arriscada (métodos mais complexos da listagem) e onde testar mais, mas foi coletada por contagem manual e aproximada (V(G) = D + 1, "aproximadamente 8 classes"), sem ferramenta nem comando; para apoiar decisões precisaria de ferramenta de análise estática (PMD, Lizard, SonarQube). Admitir as fichas sem coleta final (A9 da Entrega 7).

- **Nota:** 3

### Pedro Henrique Bernhardt Valete

**P1. Projeto orientado a objetos (4.1)**

*Objetivo da pergunta:* verificar se entende as escolhas de projeto OO no código de edição que escreveu e as relaciona ao defeito apontado: entidade usada como corpo da requisição, ausência de `@Valid`, regra de autoria no service e modelo anêmico. Verificar também se sabe propor a separação entre DTO e entidade com o teste correspondente.

Você implementou a edição de projetos (commit `8a2d3a0`). Abra o `atualizarProjeto` no controller e no service. Que objeto chega como `@RequestBody`? Por que a validação completa do cadastro não se aplica aqui (A1 da Entrega 9)? Onde fica a regra de autoria e que tipo de modelo de domínio isso caracteriza?

- **Resposta esperada:** o corpo é desserializado diretamente na entidade `Projeto` (`@Document` no pacote `dtos`), sem `@Valid`; o service valida apenas o título e copia campo a campo. Por isso autores em branco, links inválidos e demais campos passam. A regra de autoria fica no `ProjetoService` (compara `autorId` com o usuário autenticado), e a entidade é só dados: um modelo anêmico. Correção: DTO de entrada próprio com Bean Validation e `@Valid`, separado da entidade, e testes de edição com campos inválidos esperando 400.

- **Nota:** 7

**P2. Implantação (6.3)**

*Objetivo da pergunta:* confirmar que, como responsável pelo deploy, conhece o caminho real de um commit até a produção e sabe se o deploy depende do resultado do CI. Verificar também se reconhece os riscos da implantação atual: sem staging, sem rollback testado e com as limitações do plano gratuito.

Você criou os Dockerfiles (commit `60d7430`), configurou o Render e acrescentou o push na `main` ao CI (commit `f7a19eb`). Descreva o caminho de um commit até o Render. O deploy espera o CI passar? O que acontece se um merge quebrar a produção?

- **Resposta esperada:** o Render observa a `main`; cada merge dispara build e deploy do Static Site e do Web Service (`docs/DEPLOY.md`). O CI roda no PR e no push para `main`, mas o deploy é disparado pelo Render de forma independente: não há dependência explícita do resultado do CI (salvo se configurado no Render, o que a equipe deve mostrar). Sem staging, o ambiente publicado acumula staging e produção; rollback seria manual, pelo painel do Render ou por *revert*, sem procedimento testado. A API no plano gratuito dorme após inatividade e o Atlas aceita `0.0.0.0/0`.

- **Nota:** 7

**P3. Planejamento de releases e governança (3.4)**

*Objetivo da pergunta:* avaliar se quem publicou as releases da equipe domina o ciclo completo de uma correção até a produção (issue, branch, PR, testes, revisão, tag, release) e a numeração semântica de versões. Verificar também se entende o efeito da ausência da tag `v1.0.0`, que a Entrega 10 exigia, sobre a rastreabilidade do que foi demonstrado e avaliado.

Primeiro, informe qual versão está publicada no Render (commit anotado no bloco 0). Suponha agora que o professor peça a correção da falha de validação na edição (A1 da Entrega 9) e a publicação de uma nova versão. Descreva o processo completo, da issue à produção, incluindo a numeração da versão. 

- **Resposta esperada:** publicado: `79f7251` (= `v1.0.0-rc.1`), pois o Render publica cada merge na `main`. Processo: issue → branch `TASK/<issue>-...` → PR com teste de edição inválida esperando 400, revisão e CI → merge na `main` → tag e release com notas de versão → deploy verificado no Render. Numeração: antes, criar a `v1.0.0` em `79f7251`; a correção é um *patch* compatível, portanto `v1.0.1` (SemVer). Sem a `v1.0.0`, não há referência imutável do que foi demonstrado e avaliado, nem base para as notas da nova versão ou para voltar à versão anterior. Reconhecer que o enunciado da Entrega 10 exigia a tag e a release `v1.0.0` e explicar por que não foram criadas.

- **Nota:** 7

