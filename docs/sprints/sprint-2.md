# Sprint 2

## 1. Meta da Sprint 2

Após a Sprint Review, foi decidido uma mudança de escopo e projeto. A mudança foi mudar a ideia central de submissão de artigos, para o envio de projetos universitários, com autenticação por usuário. Então a ideia da Sprint 2 é entregar o núcleo da vitrine de projetos universitários: cadastro e login de usuários, submissão de projetos apenas por usuário autenticado e listagem pública dos projetos publicados, com toda a aplicação executável por um único comando (`docker-compose up`).


## 2. Itens do backlog selecionados

| Issue | Descrição | Tipo |
|---|---|---|
| #101 | Sistema de cadastro de usuários | Feature |
| #104 | Sistema de login com token (JWT) | Task |
| #103 | Remodelar o banco e adaptar o back-end ao projeto (renomeia o fluxo de artigo para projeto, listagem pública e submissão autenticada) | Task |
| #106 | Páginas de Login, Cadastro e Header no front-end | Task |
| #97 | Completar o Docker Compose com back-end e front-end | Task |


## 3. Justificativa da escolha

**MVP e prioridades.** O [BASELINE](../BASELINE.md) priorizou a submissão e a listagem como as funcionalidades visíveis ao usuário e listou "autenticação de usuários" e "cadastro e gerenciamento de contas" como candidatas a entrar depois da implementação inicial. A sprint review de 23/09/2026 trouxe essas funcionalidades para o centro do produto (ver seção 4), por isso cadastro, login, submissão autenticada e listagem pública formam o núcleo desta sprint.

**Estimativas.** O [ESTIMATIVAS](../ESTIMATIVAS.md) registra apenas as issues #17, #18 e #20; os itens desta sprint não foram reestimados. Na escala da equipe, a maioria deles se compara à âncora #20 (tamanho M: atravessa mais de uma camada, mas reaproveita estrutura existente): a #103, por exemplo, reaproveita o fluxo de submissão e o modelo já construídos na Sprint 1. A exceção é a autenticação (#101 e #104), que introduz Spring Security e JWT, tecnologia ainda não usada no projeto, o que repete a incerteza descrita na limitação 1 do ESTIMATIVAS (stack não exercitada).

**Capacidade da equipe.** O BASELINE (seção "Disponibilidade estimada") registra que cerca de dois terços dos integrantes trabalham em paralelo às aulas. A Sprint 1 mostrou o custo disso: retrabalho causado por decisões tomadas sem confirmar com quem já estava implementando. Por isso as dependências entre os itens foram explicitadas: a #103 reaproveita o cadastro (#101) e o login (#104), e a #106 depende da #103, como declarado na própria issue.

**Riscos.** O [registro de riscos](../riscos.md) orientou o recorte:

- R01 (escopo do MVP): a mudança de tema foi avaliada e decidida em conjunto na sprint review, como a mitigação prevê.
- R02 (subestimação do prazo): a mudança foi decidida a poucos dias do prazo, então o escopo funcional ficou limitado ao núcleo (cadastro, login, submissão e listagem).
- R04 (dificuldade técnica): a #103 reaproveita o código existente em vez de criar um fluxo paralelo.
- R05 (qualidade do fluxo central): a revisão do CI (#87) e os testes das novas features (#86) tratam o risco.
- R07 (integração entre tecnologias): a #97 aplica a ação preventiva de conteinerizar todo o projeto.

## 4. Decisões tomadas e ajustes de escopo

- **Mudança de tema e escopo (sprint review de 23/09/2026).** A plataforma deixa de ser uma submissão de artigos acadêmicos e passa a ser uma vitrine de projetos universitários com autenticação: o visitante vê a lista de projetos publicados e só o usuário autenticado publica. Os itens #17 a #22 do backlog foram escritos para artigos; os já entregues na Sprint 1 (#17 e #18) foram adaptados ao novo modelo pela #103.
- **Reaproveitar em vez de recriar.** O fluxo de artigo foi renomeado para projeto (rota `/projetos`, coleção `projetos`) em vez de criar um pacote paralelo, e tudo ficou em uma única issue (#103), porque modelo, repository, service e controller precisam compilar juntos.
- **Regra de acesso.** A leitura da listagem de projetos é pública; a submissão exige token JWT, e o autor do projeto é preenchido a partir do usuário logado.
- **Infraestrutura.** A aplicação completa sobe com um único comando (#97) e o CI passa a validar o build do back-end e do front-end (#87).
- **Ficam fora desta sprint: #19, #21 e #22.** Essas issues foram escritas para artigos em PDF. O modelo novo do projeto usa imagens e links (repositório e demonstração) em vez de um arquivo PDF, então #19 (armazenamento do PDF) e #22 (visualização com acesso ao PDF) precisam ser reescritas antes de entrar em uma sprint. A #21 (busca) depende da listagem e do novo modelo estarem estáveis. A #20 (listagem pública) teve a parte de back-end entregue dentro da #103; a página de listagem no front-end não faz parte desta seleção.
- **Front-end em paralelo.** A construção das páginas do front-end (#106) corre separada do back-end, e só consome a API depois da #103.

## 5. Escopo da sprint

> **Fechamento retroativo.** As seções 5.2, 5.3, 6 e 8 ficaram com "A preencher" no marco da entrega (achado A2 da avaliação da Entrega 6). Foram preenchidas em 30/11/2026 por Bernardo Vieira de Souza (Scrum Master), com base nas issues, nos PRs da `entrega-6` e nas fichas de métricas. O que aconteceu depois de 01/10 está marcado como posterior.

### 5.1 Issues planejadas

Ver seção 2.

### 5.2 Issues concluídas

| Issue | Entrega | PR |
|---|---|---|
| #97 Docker Compose com back-end e front-end | Aplicação completa sobe com um comando | #98 |
| #87 Revisar o CI | Build do back-end e do front-end no CI | #99 |
| #101 Cadastro de usuários | Cadastro com senha em hash | #102 |
| #104 Login com JWT | Login, emissão e validação do token | #105 |
| #103 Remodelar o banco e o back-end | Fluxo de artigo virou projeto; listagem e detalhe públicos na API; submissão autenticada com autor vindo do token | #107 |
| #85 Planejamento da Sprint 2 | Este documento (seções 1 a 4) | #108 |
| #106 Páginas de Login, Cadastro e Header | Páginas no front-end e formulário de submissão adaptado | #109 |
| #86 Testes das novas features | Testes de unidade e HTTP com banco real (cadastro, login, publicação) e testes do front-end | #110 |
| #89 Registro de riscos | Revisão dos riscos e R08 a R11 | #115 |
| #88 Métricas da Sprint 2 | Fichas M-01 a M-08 | #119 |
| #90, #91, #92, #93 e #95 README | Execução e testes, estado atual, métricas e contribuições | #114, #116, #118 e #120 |
| #96 Release | Tag `v0.2.0` no merge da `entrega-6` (PR #121) | — |

A #106 foi fechada às 15h36 de 01/10, antes de o build do PR #109 ser corrigido (dependência `react-router-dom`, commit `a7e5037`). A entrega só ficou integrada com o merge do #109.

### 5.3 Issues parciais ou replanejadas

| Issue | Situação no marco | O que aconteceu depois |
|---|---|---|
| #94 Padrões de projeto | Não feita. Nenhum padrão OO foi documentado na sprint (R10). | Fechada em 23/10, na Sprint 3, com o `docs/PADROES-DE-PROJETO.md` e a reengenharia do armazenamento (#131, PR #147). |
| #100 Credenciais no GitHub Secrets | Não feita. Senha do MongoDB e segredo do JWT fixos (R08). | Fechada em 22/10 sem resolver; as credenciais saíram do código no #156 (PR #158, 09/11). |
| #20 Listagem pública | Parcial: listagem e detalhe só na API, dentro da #103. Sem tela. | Galeria e página de detalhes entregues nas Sprints 3 e 4. |
| #19, #21 e #22 (PDF, busca e visualização) | Fora da sprint: escritas para artigos em PDF. | Fechadas como não planejadas em 10/11; substituídas pelo modelo de projetos (imagens, rota pública de leitura de imagens na Sprint 4). |

Também ficou uma falha no que foi entregue: as rotas de atualizar e excluir conta exigiam login, mas não conferiam se a conta era do usuário logado (achado A3). Os testes de autorização da #173 (PR #183) mostraram a falha, corrigida no PR #176 (11/11).

## 6. Coleta das métricas

### 6.1 Valores observados ao final da Sprint 2

Valores de cada ficha em [`docs/metricas/`](../metricas/).

| Métrica | Sprint 1 | Sprint 2 | Fonte |
|---|---:|---:|---|
| M-01 NCLOC | 1.055 | 1.933 (registrado 1.962; ver revisão na ficha) | `scripts/medir_ncloc.py` no commit `a7d0228` |
| M-02 Maior complexidade ciclomática | 3–4 | 4 (`JwtAuthenticationFilter`) | Análise manual |
| M-03 Cobertura de testes | 64,20% | 77,08% | JaCoCo e Vitest |
| M-04 CBO interno total | 7 | 31 (27 classes) | Imports no commit `a7d0228` |
| M-05 Taxa de retrabalho | ~29% a 40% | ~43% (3 de 7 PRs); 21% (3 de 14) contando todos os PRs da `entrega-6` | PRs #105, #107 e #109 |
| M-06 Densidade de defeitos | 0,95/KLOC | 0,52/KLOC (1 defeito / 1,938 KLOC) | Defeitos registrados |
| M-07 Variação de cronograma | 0 | -1 | Issues e marco |
| M-08 Variação de escopo | 100% (1 de 1) | 50% (6 de 12) | Milestone Entrega 6 |

### 6.2 Comparação com o esperado

O baseline (entrega 3) definiu as fórmulas, mas não fixou valores esperados. Por isso a comparação é com a Sprint 1 e com o que a mudança de escopo fazia esperar:

- **Tamanho e acoplamento (M-01, M-04) cresceram muito**, como era esperado: autenticação, contas e o novo modelo de projeto. O CBO passou de 7 para 31, mas a maior classe (`ProjetoService`, CBO 5) segue pequena.
- **Complexidade (M-02) ficou estável**: mais classes, mas sem métodos com muitas decisões.
- **Qualidade (M-03, M-06) melhorou**: cobertura de 64% para 77% e densidade de defeitos de 0,95 para 0,52/KLOC.
- **Processo (M-05, M-07, M-08) piorou**: mais retrabalho, atraso e escopo funcional decidido depois da baseline. As três têm a mesma causa: a mudança de tema em 23/09, a oito dias do prazo.

### 6.3 Análise: planejado x executado

- **Planejado:** os 12 itens da baseline eram de suporte (planejamento, testes, CI, métricas, riscos, README e release). **Executado:** 11 deles foram entregues no marco; o #94 (padrões) não.
- **Adicionado depois da baseline:** 6 itens (#97, #100, #101, #103, #104 e #106), todo o escopo funcional. 5 foram entregues; o #100 não.
- **Não reestimado:** os itens novos entraram sem estimativa (seção 3). Isso, somado à concentração de trabalho em 01/10, explica o VC = -1 e o merge final só em 02/10.
- **Lição para as próximas sprints:** fechar escopo e estimativa no início, e tratar os entregáveis exigidos pelo enunciado (como os padrões OO) como issues com responsável desde o planejamento. Na Sprint 3, a #94 e a arquitetura tiveram issue própria e foram entregues (R10 mitigado).

## 7. Contribuições individuais

Levantadas a partir dos commits e dos PRs da `entrega-6`, com dados até 01/10/2026.

| Integrante | Papel (Entrega 1) | Contribuição na Sprint 2 | Evidência |
|---|---|---|---|
| Pedro Henrique Bernhardt Valete | DBA | Docker Compose completo; build no CI; remodelagem do banco e do back-end (projetos, autor do projeto); planejamento da Sprint 2; registro de riscos; README (execução e testes, estado atual, métricas); correção do `react-router-dom` no PR do front-end; métricas M-05 e M-08 | PRs #98, #99, #107, #108, #114, #115, #116, #118 e #119; commit no PR #109 |
| Bernardo Vieira de Souza | Arquiteto de Software / Scrum Master | Métricas M-01 e M-04 | PR #119 |
| Marcos Júnior Lemes Ferreira | DevOps/Infra | Cadastro de usuários; login com token JWT; métrica M-02 | PRs #102, #105 e #119 |
| Juliano Tavares da Silva | Engenheiro de Qualidade | Testes automatizados do back-end e do front-end; métricas M-03 e M-06 | PRs #110 (commits do Juliano) e #119 |
| Gabriel Ferreira de Souza da Silva | Front-end | Páginas de Login, Cadastro e Header e formulário de submissão de projeto; métrica M-07 | PRs #109 e #119 |

## 8. Marco da sprint

- Release: [`v0.2.0`](https://github.com/IFSC-ES2/es2-2026_2-equipe-4/releases/tag/v0.2.0), no merge `0ee474a`.
- PR da entrega: #121 (`entrega-6 → main`), aberto em 01/10 às 23h03 e integrado em 02/10 às 00h16, depois do prazo de 01/10. A release foi publicada em 02/10 às 13h41.
- Entregue: cadastro, login com JWT, submissão autenticada com autor vindo do token, listagem e detalhe públicos pela API, páginas de Login, Cadastro e submissão, Docker Compose completo e CI com build e testes.
- Limitações no marco: sem tela pública de listagem e busca; sem padrões OO documentados; credenciais fixas na configuração; contas sem verificação de dono; upload sem validação de tipo e sem rota de leitura de imagem.
- Pendências levadas adiante: #94, #100, #20 (tela) e #19, #21 e #22 (reescrever para o novo modelo). A situação de cada uma está na seção 5.3.

Relacionado: [`BASELINE.md`](../BASELINE.md) / [`ESTIMATIVAS.md`](../ESTIMATIVAS.md) / [`riscos.md`](../riscos.md) / [`fluxo-de-trabalho.md`](../fluxo-de-trabalho.md) / [`sprint-1.md`](sprint-1.md) / issue #85
