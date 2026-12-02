# Avaliação da Entrega 9 - Release Candidate

## Identificação

- Equipe: es2-2026_2-equipe-4
- Projeto: PublicaIFSC — vitrine de projetos universitários
- Entrega: 9 - Release Candidate
- Repositório confirmado pela configuração: `IFSC-ES2/es2-2026_2-equipe-4`
- Pull request avaliado: [#226](https://github.com/IFSC-ES2/es2-2026_2-equipe-4/pull/226), `entrega-9` → `main`.
- Versão avaliada: `79f7251`, merge do PR #226 em 18/11/2026 às 23h35 (UTC−3); HEAD da branch `entrega-9` em `97cc6f3`.
- Prazo: 18/11/2026.
- Release esperada: `v1.0.0-rc.1`

## Documentos Consultados

- `README.md`, `USO-IA.md`, `.github/PULL_REQUEST_TEMPLATE.md` e `.github/workflows/ci.yml`.
- `docs/entregas/release-candidate.md`, `docs/RETROSPECTIVA.md`, `docs/ACEITACAO.md` e `docs/DEPLOY.md`.
- `docs/ARQUITETURA.md`, `docs/REENGENHARIA.md`, `docs/PADROES-DE-PROJETO.md`, `docs/adr/ADR-0001.md` a `ADR-0005.md` e diagramas.
- `docs/qualidade.md`, `docs/riscos.md`, `docs/METRICAS.md` e fichas de métricas.
- `docs/fluxo-de-trabalho.md`, `docs/dod.md`, `docs/sprints/sprint-3.md` e `docs/sprints/sprint-4.md`.
- Documentação de rotas em `src/backend/docs/`.
- `docker-compose.yml`, `.env.example`, Dockerfiles e código/testes em `src/backend/` e `src/frontend/`.
- PR #226, checks do GitHub Actions, rulesets e [release `v1.0.0-rc.1`](https://github.com/IFSC-ES2/es2-2026_2-equipe-4/releases/tag/v1.0.0-rc.1).

## 1. Descrição — Resumo da Entrega

O MVP é uma vitrine de projetos universitários do IFSC: visitantes consultam projetos sem login; estudantes e professores cadastrados publicam trabalhos com título, resumo, autores, tema, tecnologias, imagens e links (`README.md:1–18, 129–135`). A RC entrega também galeria pública paginada, filtro por tema, página de detalhes, imagens padrão, troca de imagem, edição e exclusão pelo autor.

A equipe entregou uma versão funcional e identificável, com Render/MongoDB Atlas, execução local via Docker Compose, autenticação JWT, GridFS, testes, CI em PRs e na `main` e release `v1.0.0-rc.1`. Busca textual, backup automatizado e monitoramento permanecem como limitações declaradas. Persistem validação incompleta na edição e no upload pelo backend, edição de metadados e imagem não atômica e divergências documentais de seed e arquitetura. Integração e release ocorreram dentro do prazo.

## 2. Itens Obrigatórios da Entrega

### 2.1 Revisão final e retrospectiva do projeto

- **Atendido:** `docs/RETROSPECTIVA.md` e `docs/entregas/release-candidate.md` consolidam o produto entregue, as limitações e as mudanças em relação às sprints anteriores, com retrospectiva sobre processo e qualidade.
- **Parcialmente atendido:** documentos de arquitetura e qualidade mantêm o escopo antigo de artigos e itens dados como pendentes, o que enfraquece a comparação entre planejado e entregue (A5).

### 2.2 MVP completo e integrado

- **Atendido:** publicação autenticada, galeria, filtro, detalhes, imagens, edição/troca e exclusão pelo autor estão implementados no frontend e no backend e integrados no fluxo principal.
- **Parcialmente atendido:** a edição aceita campos obrigatórios vazios e não é atômica (A1, A2).

#### A1 — Edição não aplica validação completa dos campos

- **Categoria:** qualidade de implementação.
- **Relevância:** média.
- **Evidência:** `ProjetoController.java:51–56` recebe o projeto sem `@Valid`; `ProjetoService.java:75–95` valida somente o título. Resumo, autores, tecnologias e tema podem ser apagados ou persistidos vazios na edição.
- **Impacto:** dados inválidos podem ser aceitos em uma operação autenticada do MVP.
- **Recomendação:** usar DTO de atualização com Bean Validation, testar campos obrigatórios e alinhar o contrato de erro.

#### A2 — Edição de metadados e imagem não é atômica

- **Categoria:** qualidade técnica e consistência.
- **Relevância:** média.
- **Evidência:** `Enviar.jsx:199–239` executa primeiro a atualização dos dados e depois a troca da imagem em requisição separada.
- **Impacto:** falha na segunda chamada deixa o projeto parcialmente atualizado, sem compensação.
- **Recomendação:** definir semântica explícita de atualização parcial, implementar compensação quando aplicável e testar falhas entre as etapas.

### 2.3 Hardening do sistema

- **Atendido:** há testes de autenticação, autorização, publicação, upload, GridFS, imagens, edição e exclusão; sessão expirada e validação de imagens no frontend foram tratadas; limitações conhecidas estão na release.
- **Parcialmente atendido:** a validação de arquivos existe apenas no frontend (A3).

#### A3 — Validação de arquivo inconsistente entre frontend e backend

- **Categoria:** segurança e hardening.
- **Severidade:** média; cenário identificado por análise estática, sem exploração.
- **Evidência:** a release documenta validação de tipo no frontend, mas a API não aplica equivalente no backend; o limite de tamanho existe, mas um cliente pode chamar a rota diretamente.
- **Impacto:** arquivos inválidos podem ser enviados fora da interface e armazenados no GridFS.
- **Recomendação:** validar MIME, extensão e conteúdo no backend e cobrir o endpoint HTTP com casos válidos e inválidos.

### 2.4 Integração contínua obrigatória

- **Atendido:** `.github/workflows/ci.yml` executa em pull requests para `main` e `entrega-*` e em push na `main`, com testes e build de backend e frontend, lint de Markdown, links internos, documentos obrigatórios e validação do Compose. Os oito checks passaram no PR #226 e o run de push em `79f7251` terminou com sucesso. O ruleset `protecao-branches-entrega` exige os oito checks.
- **Parcialmente atendido:** a política de checks da branch de entrega não é estrita (A7). Não foi possível reproduzir localmente testes e builds sem instalar dependências; os checks remotos são a evidência de execução.

### 2.5 Testes de aceitação

- **Atendido:** `docs/ACEITACAO.md` define 18 casos, com 17 aprovados e um aprovado com ressalva.
- **Parcialmente atendido:** não há logs, capturas ou scripts versionados detalhando a execução dos 18 casos, e a validação de chamadas diretas à API não é coberta (A3).

### 2.6 Ambiente de execução acessível

- **Atendido:** em 23/11/2026, `https://publicaifsc.onrender.com/` respondeu HTTP 200, e a API `https://publicaifsc-api.onrender.com/api/v1/projetos` respondeu HTTP 200 após a inicialização do serviço. `docs/DEPLOY.md` documenta Render, Atlas, variáveis, Compose local com volume persistente para MongoDB, validação e limitações.
- **Parcialmente atendido:** a configuração do seed no `.env.example` diverge da documentação (A4), e a primeira requisição à API excedeu 40 segundos por causa da inicialização sob demanda do Render.

#### A4 — Configuração do seed diverge da documentação

- **Categoria:** configuração e reprodutibilidade.
- **Relevância:** média.
- **Evidência:** `README.md:47` e `docs/DEPLOY.md:28,137–139` dizem que o seed fica desligado; `.env.example:7` define `APP_SEED_PROJETOS_ENABLED=True`; o CI copia esse exemplo (`.github/workflows/ci.yml:150–153`).
- **Impacto:** um ambiente criado a partir do exemplo pode iniciar com projetos fictícios quando a documentação promete banco vazio.
- **Recomendação:** escolher um padrão único e alinhar `.env.example`, README, DEPLOY, CI e release.

### 2.7 Revisão final da documentação

- **Atendido:** README, deploy, arquitetura, ADRs, padrões OO, métricas, riscos e `USO-IA.md` estão presentes e foram atualizados na janela.
- **Parcialmente atendido:** arquitetura e qualidade não refletem integralmente a RC, e `USO-IA.md` mantém caminhos históricos (A5).

#### A5 — Arquitetura e documentação não refletem integralmente a RC

- **Categoria:** documentação e arquitetura.
- **Relevância:** média.
- **Evidência:** `docs/ARQUITETURA.md` afirma que listagem, detalhes e leitura de imagens estavam pendentes, apesar das rotas em `main.jsx` e `ProjetoController.java`; `docs/qualidade.md` mantém referências ao escopo antigo de artigos/PDFs.
- **Impacto:** a defesa e a manutenção podem partir de uma descrição incorreta do sistema.
- **Recomendação:** separar histórico e estado atual, atualizar diagramas e ADRs e remover referências obsoletas.

### 2.8 Preparação para apresentação final

- **Atendido:** a release e `docs/entregas/release-candidate.md` identificam a versão, o ambiente e as limitações; a galeria pública permite demonstração sem login.
- **Parcialmente atendido:** não há roteiro de demonstração com cenário e usuário de teste tão explícito quanto o esperado, e o comportamento do seed é ambíguo (A4).

### 2.9 Fluxo de trabalho evidenciado no repositório

- **Atendido:** branches temáticas → `entrega-9` → PR #226 → `main`, com aprovação, oito checks verdes e merge commit. A API confirmou o ruleset `protecao-branches-entrega` para `entrega-*`, com PR, uma aprovação e oito checks, e proteção da `main` com PR, aprovação e checks obrigatórios.
- **Parcialmente atendido:** a revisão final foi resumida a “ok” e a integração ficou concentrada no fechamento (A6); a proteção da branch de entrega é menos rigorosa que a governança documentada (A7).

#### A6 — Processo correto, mas concentrado e com revisão superficial

- **Categoria:** processo GitHub e colaboração.
- **Relevância:** média.
- **Evidência:** PR #226 foi aberto às 23h25, aprovado às 23h34 com “ok” e integrado às 23h35 de 18/11 (UTC−3); a release foi publicada às 23h44. Não há comentários técnicos substanciais nem exigência de nova aprovação após o último push.
- **Impacto:** o fluxo formal foi cumprido, mas o tempo reduzido limita revisão, testes exploratórios e correção de regressões.
- **Recomendação:** antecipar integração e revisão, registrar comentários técnicos e exigir aprovação válida após alterações finais.

#### A7 — Proteção da branch de entrega menos rigorosa que a governança documentada

- **Categoria:** processo GitHub.
- **Relevância:** baixa.
- **Evidência:** no ruleset `protecao-branches-entrega`, `strict_required_status_checks_policy` é `false`; a regra não exige resolução de threads nem aprovação após o último push.
- **Impacto:** a branch da entrega pode integrar checks sem atualização estrita da base.
- **Recomendação:** alinhar ruleset e documentação, ativando a política estrita e os requisitos de revisão adequados.

### 2.10 Release Candidate

- **Atendido:** a release `v1.0.0-rc.1`, marcada como pré-release, aponta para `79f7251` e foi publicada às 23h44 de 18/11, dentro do prazo. As notas descrevem o MVP entregue, correções e melhorias, limitações conhecidas e onde testar (site e API).

### 2.11 Registro de contribuição individual

- **Atendido:** `docs/entregas/release-candidate.md`, seção “Contribuição individual”, registra as atividades por integrante, referenciada pela retrospectiva.
- **Parcialmente atendido:** a autoria observável de implementação é desigual em relação ao declarado para alguns integrantes.

#### Análise das Contribuições Individuais

Notas de contribuição são distintas da nota coletiva. Foram consideradas relevância, oportunidade, periodicidade, responsabilidades, integração, revisões e comunicação rastreável; não são calculadas por contagem bruta de commits.

- **Bernardo Vieira de Souza:** principal atuação no frontend, com paginação, sessão expirada, validação de imagens, edição e exclusão. Contribuição tecnicamente relevante, concentrada em 17–18/11.

- **Gabriel Ferreira de Souza da Silva:** participou de revisões, aprovações e refinamento do frontend, mas com pouca autoria de implementação própria observável na RC.

- **Juliano Tavares da Silva:** trabalhou em testes, validações, ESLint, CI e aceitação. Contribuição forte para qualidade e integração, concentrada no fechamento.

- **Marcos Júnior Lemes Ferreira:** trabalhou em arquitetura, ADRs, padrões, README, retrospectiva e documentação. Contribuição relevante, porém predominantemente documental e concentrada em 18/11; a arquitetura não foi reconciliada com a RC (A5).

- **Pedro Henrique Bernhardt Valete:** trabalhou em deploy e API, documentação de ambiente, edição no backend, CI, integração e release. Atuação ampla, mas concentrada no prazo.

**Colaboração e limites:** a concentração em 17–18/11 é fato rastreável para todos os integrantes; não foi presumido prejuízo específico a dependências além da redução do tempo de revisão e integração.

## 3. Critérios de Avaliação (10 pts)

### Nota da Entrega

| Critério                                                         |   Máximo |    Nota |
| ---------------------------------------------------------------- | -------: | ------: |
| Revisão final e retrospectiva, com escopo comparado ao planejado |      1,0 |     0,9 |
| MVP completo, integrado e demonstrável                           |      2,0 |     1,8 |
| Hardening, correções e limitações documentadas                   |      1,0 |     0,7 |
| CI em PRs e no ramo principal, com testes e checks               |      1,5 |     1,4 |
| Testes de aceitação definidos, associados e executados           |      1,5 |     1,1 |
| Ambiente acessível ou reprodutível, com instruções e credenciais |      1,0 |     0,8 |
| Documentação final revisada                                      |      1,0 |     0,7 |
| Fluxo de trabalho, checks, merge e release `v1.0.0-rc.1`         |      1,0 |     0,8 |
| **Total**                                                        | **10,0** | **8,2** |

### Justificativa da Nota

**Nota coletiva: 8,2/10,0.** A equipe entregou um MVP substancialmente completo, com autenticação, publicação, galeria, detalhes, imagens, edição e exclusão, CI em PRs e na `main` com oito checks obrigatórios, ambiente publicado acessível, execução local reproduzível, documentação e release pré-release dentro do prazo, com tag no merge.

Os descontos decorrem da validação incompleta na edição (A1), da edição não atômica (A2), da validação de arquivos apenas no frontend (A3), da divergência de configuração do seed (A4), da documentação de arquitetura e qualidade desatualizada (A5), da aceitação sem evidências de execução versionadas e de uma integração final concentrada, com revisão superficial e ruleset não estrito (A6, A7).

### Notas Individuais

Escala 0–10, considerando conteúdo, relevância, aderência às responsabilidades, periodicidade/oportunidade, integração, revisão, comunicação e apoio aos colegas; não são proporcionais à contagem de commits.

| Integrante                        | Nota individual | Justificativa resumida                                                                            |
| --------------------------------- | --------------: | ------------------------------------------------------------------------------------------------- |
| Bernardo Vieira de Souza          |         **9,1** | Frontend, paginação, sessão, validação de imagens, edição e exclusão; concentrado em 17–18/11.    |
| Gabriel Ferreira de Souza da Silva |        **7,8** | Revisões, aprovações e refinamento do frontend; pouca autoria de implementação observável.         |
| Juliano Tavares da Silva          |         **9,3** | Testes, validações, ESLint, CI e aceitação; contribuição forte para qualidade, concentrada.        |
| Marcos Júnior Lemes Ferreira      |         **8,4** | Arquitetura, ADRs, padrões, README e retrospectiva; predominantemente documental e concentrada.    |
| Pedro Henrique Bernhardt Valete   |         **9,0** | Deploy, API, edição no backend, CI, integração e release; atuação ampla, concentrada no prazo.     |

### Notas Compostas por Integrante

A nota composta da Entrega 9 combina 30% da nota coletiva e 70% da contribuição individual, com peso 10 para a entrega, em continuidade ao registro das Entregas 5–8. A média parcial está registrada em `NOTAS.md`.

`nota composta = (nota coletiva × 0,30) + (nota individual × 0,70)`

| Integrante                         | Coletiva | Individual |                              Cálculo | Nota composta |
| ---------------------------------- | -------: | ---------: | -----------------------------------: | ------------: |
| Bernardo Vieira de Souza           |      8,2 |        9,1 | `(8,2 × 0,30) + (9,1 × 0,70) = 8,83` |       **8,8** |
| Gabriel Ferreira de Souza da Silva |      8,2 |        7,8 | `(8,2 × 0,30) + (7,8 × 0,70) = 7,92` |       **7,9** |
| Juliano Tavares da Silva           |      8,2 |        9,3 | `(8,2 × 0,30) + (9,3 × 0,70) = 8,97` |       **9,0** |
| Marcos Júnior Lemes Ferreira       |      8,2 |        8,4 | `(8,2 × 0,30) + (8,4 × 0,70) = 8,34` |       **8,3** |
| Pedro Henrique Bernhardt Valete    |      8,2 |        9,0 | `(8,2 × 0,30) + (9,0 × 0,70) = 8,76` |       **8,8** |

## 4. Observações

### Observações sobre Uso de IA

`USO-IA.md` registra uso de Claude, ChatGPT, Codex, Copilot e outras ferramentas para frontend, backend, GridFS, JWT, testes, CI, métricas, deploy e documentação. Os registros de 17–18/11 citam artefatos existentes e são compatíveis com as alterações observadas, como paginação, sessão expirada, imagens, edição, exclusão, testes, métricas e documentação.

Há limitações: registros históricos citam caminhos antigos (`src/backend/artigos`, `main.py`, `docker-compose.yaml`), algumas entradas são genéricas ou sem data/PR e a validação nem sempre é reproduzível.

**Conclusão explícita:** `USO-IA.md` é **majoritariamente compatível** com os artefatos da Entrega 9, mas parcialmente divergente em rastreabilidade e na atualização dos caminhos históricos. Os registros da Entrega 9 cumprem o mínimo do protocolo; não foi encontrada evidência suficiente de uso de IA não declarado. As imprecisões foram consideradas no critério documental.

### Recomendações para a Equipe

- Aplicar validação completa no backend para edição e tipo de arquivo.
- Definir e testar uma estratégia consistente para edição de metadados e imagem quando uma etapa falhar.
- Alinhar seed, `.env.example`, README, DEPLOY e CI.
- Atualizar arquitetura, qualidade, ADRs e métricas para refletir o PublicaIFSC atual.
- Versionar evidências reproduzíveis dos testes de aceitação e preparar roteiro de demonstração com cenário e usuário de teste.
- Manter o ambiente publicado acessível até a apresentação final, considerando a inicialização sob demanda do Render.
- Antecipar a integração final e tornar revisões e rulesets mais rigorosos.
