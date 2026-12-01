# Registro de Riscos — TASK 40

Este documento apresenta os riscos identificados para o projeto, suas probabilidades de ocorrência, impactos esperados e as respectivas estratégias de mitigação e contingência.

## 1. Riscos que podem ocorrer

| ID | Risco | Descrição | Causa | Consequência / Impacto Esperado | Probabilidade | Impacto | Prioridade | Estratégia de Mitigação | Responsável |
|----|-------|-----------|-------|----------------------------------|:---:|:---:|:---:|--------------------------|-------------|
| R01 | Escopo muito pequeno do MVP | As funcionalidades definidas no MVP podem ser simples demais. O escopo inicial foi pensado para ser prático e rápido de desenvolver, sem muita complexidade. | O escopo do MVP pode ser desenvolvido de forma muito rápida após as configurações iniciais. | Necessidade de adicionar novas features para complementar o projeto. | Média | Alto | Alta | Manter o documento de escopo do MVP como referência única. Qualquer nova funcionalidade deve passar por uma avaliação formal antes de ser aceita. | Marcos Júnior |
| R02 | Subestimação do tempo de entrega de cada feature | Devido à complexidade de algumas ferramentas, determinadas funcionalidades podem não ser desenvolvidas a tempo ou serem entregues sem os devidos testes. | Algumas ferramentas ou bibliotecas podem ter sua complexidade subestimada. | Comprometimento do cronograma geral e possível perda de nota por atraso na entrega. | Média | Alto | Alta | Estimar as tarefas em conjunto e adicionar uma margem de segurança ao cronograma. | Bernardo Vieira |
| R03 | Sobrecarga ou indisponibilidade de integrante da equipe | Um ou mais membros da equipe podem ficar impossibilitados de contribuir, por motivos pessoais, acadêmicos ou profissionais, durante determinado período. | Tarefas ou conhecimentos concentrados em poucas pessoas. | Perda de conhecimento sobre partes do sistema e possível atraso no desenvolvimento. | Baixa | Alto | Média | Documentar decisões técnicas e distribuir o conhecimento entre os integrantes. | Bernardo Vieira |
| R04 | Dificuldade técnica com Spring Boot, MongoDB e demais tecnologias escolhidas | A equipe pode enfrentar dificuldades de aprendizado ou implementação utilizando Java, Spring Boot e MongoDB, por serem tecnologias pouco dominadas por parte do grupo. | Curva de aprendizado dos frameworks e falta de experiência prévia de alguns integrantes com Spring e outras tecnologias. | Atraso na implementação de funcionalidades e desenvolvimento de código com baixa qualidade ou manutenibilidade. | Média | Médio | Média | Reservar tempo para estudo direcionado das tecnologias nas primeiras sprints e utilizar projetos anteriores como referência. | Pedro Valete |
| R05 | Falhas na revisão por pares | O fluxo central do sistema (submissão → armazenamento -> disponibilidade) pode apresentar bugs ou inconsistências de estado. | Complexidade da lógica de negócio e possíveis falhas na implementação do fluxo. | A funcionalidade principal do sistema pode não funcionar corretamente, comprometendo a entrega. | Média | Alto | Alta | Escrever testes automatizados focados nesse fluxo e validar o funcionamento com casos de uso reais antes de cada entrega. | Juliano Tavares |
| R06 | Perda ou corrupção de arquivos PDF armazenados | Arquivos de artigos submetidos podem ser perdidos, corrompidos ou associados ao artigo ou autor errado. | Falta de validação no upload e ausência de backup do armazenamento local. | Perda de dados de submissões e prejuízo à credibilidade do sistema. | Baixa | Médio | Baixa | Validar tipo e tamanho do arquivo no upload e manter backups periódicos durante o desenvolvimento e os testes. | Pedro Valete |
| R07 | Dificuldade de integração entre as tecnologias | Pode haver alta complexidade na integração entre os componentes do sistema, especialmente entre o MongoDB e a API desenvolvida com Spring Boot. | Falhas na conteinerização e na comunicação entre os diferentes componentes do sistema. | A dificuldade de integração pode aumentar a curva de aprendizado e gerar atrasos no desenvolvimento e na implementação das funcionalidades. | Baixa | Médio | Baixa | Analisar projetos desenvolvidos anteriormente pelos integrantes da equipe, estudar a documentação oficial das tecnologias e utilizar ferramentas de IA/LLMs como apoio durante o desenvolvimento. | Marcos Júnior |

> **Observação:** os riscos cobrem as principais naturezas exigidas: **escopo** (R01), **prazo** (R02), **equipe** (R03), **tecnologia** (R04 e R07) e **qualidade/processo** (R05 e R06).

## 2. Análise

### 2.1 Critério de classificação

| Nível | Probabilidade | Impacto |
|-------|----------------|---------|
| **Baixa/Baixo** | Evento pouco provável de ocorrer durante o projeto. | Impacto pontual, resolvível sem comprometer as entregas. |
| **Média/Médio** | Pode ocorrer em alguma sprint, com chance razoável. | Pode comprometer uma entrega ou funcionalidade, mas é recuperável. |
| **Alta/Alto** | Muito provável de ocorrer em algum momento do projeto. | Pode comprometer o cronograma geral ou o MVP como um todo. |

A **prioridade** é derivada do cruzamento entre probabilidade e impacto, conforme a matriz abaixo, não sendo atribuída de forma arbitrária.

### 2.2 Matriz de riscos

| Probabilidade \ Impacto | Baixo | Médio | Alto |
|---|:---:|:---:|:---:|
| **Alta** | Média | Alta | Alta |
| **Média** | Baixa | Média | **Alta** |
| **Baixa** | Baixa | Baixa | Média |

**Posicionamento dos riscos identificados:**

- **Alta prioridade:** R01, R02 e R05.
- **Média prioridade:** R03 e R04.
- **Baixa prioridade:** R06 e R07.

### 2.3 Riscos mais críticos no momento

Os riscos mais críticos nesta fase inicial do projeto são:

- **R02 - Subestimação do tempo de entrega de cada feature:** é o risco com maior potencial de impactar diretamente o cronograma e, consequentemente, a avaliação do projeto.
- **R04 - Dificuldade técnica com Spring Boot, MongoDB e demais tecnologias escolhidas:** por serem tecnologias importantes para o núcleo funcional do MVP, dificuldades de implementação podem comprometer a entrega como um todo.
- **R07 - Dificuldade de integração entre as tecnologias:** é um risco que pode gerar outros problemas, como atrasos na implementação (R02) e falhas no funcionamento do sistema (R05), caso não seja controlado desde o início.

### 2.4 Justificativa da prioridade atribuída

- **Alta:** atribuída aos riscos com probabilidade média ou alta combinada a impacto alto, pois são cenários que podem comprometer diretamente o cronograma da disciplina ou a entrega do MVP funcional.
- **Média:** atribuída a riscos com impacto relevante, mas que afetam partes específicas do sistema ou possuem menor probabilidade de ocorrência.
- **Baixa:** atribuída a riscos com baixa probabilidade e impacto mais contido, que podem ser monitorados sem exigir ações imediatas.

## 3. Plano de Resposta aos Riscos

### 3.1 Ações preventivas

| Risco | Ação preventiva |
|-------|------------------|
| R01 | Revisar o escopo do MVP no início de cada sprint. Caso haja tempo disponível, avaliar a inclusão de novas features que façam sentido para o projeto. |
| R02 | Estimar as tarefas em conjunto e adicionar uma margem de segurança ao cronograma. |
| R03 | Registrar decisões técnicas e distribuir as tarefas, evitando dependência de uma única pessoa. |
| R04 | Pesquisar na internet, consultar vídeos e utilizar ferramentas e projetos já desenvolvidos pelos membros da equipe como referência. |
| R05 | Definir casos de teste para o fluxo de revisão antes da implementação, utilizando cenários de uso, e realizar testes end-to-end a cada sprint. |
| R06 | Validar tipo e tamanho dos arquivos enviados e configurar uma rotina simples de backup do armazenamento. |
| R07 | Utilizar projetos anteriores dos membros como base e conteinerizar todo o projeto para facilitar sua reprodução em diferentes ambientes. |

### 3.2 Ações caso o risco se concretize (contingência)

| Risco | Ação de contingência |
|-------|------------------------|
| R01 | Adicionar novas features que façam sentido para o projeto, desde que haja tempo disponível dentro da sprint. |
| R02 | Redistribuir as tarefas entre a equipe e, se necessário, reduzir o escopo da sprint atual para preservar o prazo de entrega. |
| R03 | Redistribuir as tarefas do integrante indisponível entre os demais membros e manter uma boa comunicação entre a equipe. |
| R04 | Utilizar projetos realizados anteriormente pelos membros da equipe como referência e pesquisar soluções para os problemas encontrados. |
| R05 | Isolar o bug por meio de testes direcionados e priorizar sua correção em relação ao desenvolvimento de novas funcionalidades. |
| R06 | Restaurar os arquivos a partir do backup mais recente e reforçar as validações realizadas durante o upload. |
| R07 | Começar pelo desenvolvimento da API e realizar a integração com o banco de dados antes de construir as demais partes do sistema sobre essa base. |

### 3.3 Acompanhamento ao longo do projeto

A equipe pretende realizar o acompanhamento dos riscos por meio das seguintes ações:

- **Revisão do registro de riscos a cada sprint:** verificar se algum risco teve sua probabilidade ou impacto alterados e identificar possíveis novos riscos.
- **Comunicação contínua entre os membros da equipe:** a cada novo desafio ou feature a ser implementada, os membros devem se comunicar para garantir o entendimento e o alinhamento entre as diferentes partes do projeto.
- **Atualização deste documento (`docs/riscos.md`):** realizar alterações sempre que houver alguma mudança relevante, mantendo o histórico das decisões tomadas em relação a cada risco.
- **Distribuição do conhecimento:** evitar que qualquer parte do projeto, mesmo que pequena, como uma única rota da API, fique sob responsabilidade exclusiva de um único integrante. O objetivo é garantir que, na ausência de um membro, pelo menos dois integrantes tenham conhecimento suficiente para desenvolver e dar manutenção em cada componente do projeto.

## 4. Revisão dos riscos na Sprint 2 (01/10/2026)

### 4.1 Riscos da entrega 4

| ID | Status | Prioridade | Evidência | Ação na Sprint 3 |
|----|--------|:---:|-----------|------------------|
| R01 | Concretizado | Alta | Mudança de tema em 23/09, a oito dias do prazo (6 itens adicionados, M-08 = 50%; retrabalho M-05 ≈ 43%). O README e o `docs/inception.md` ainda descrevem artigos. | Fechar o escopo do MVP no início da sprint e atualizar README e inception. |
| R02 | Concretizado | Alta | Escopo funcional definido só depois da baseline; em 01/10, 7 das 18 issues do milestone estavam fechadas. | Estimar os itens em conjunto antes de começar, com margem, incluindo os entregáveis da etapa. |
| R03 | Ativo | Média | Sem ocorrência. Conhecimento concentrado (JWT feito por uma pessoa) e sub-issues #91 a #95 sem responsável. | Atribuir responsáveis e fazer revisão cruzada dos PRs. |
| R04 | Concretizado | Média | Erro do `spring.mongodb.uri` (Sprint 1) e correções na integração de Spring Security e JWT (PR #105). | Registrar a decisão de autenticação em ADR e revisar em dupla as tecnologias novas. |
| R05 | Ativo (mitigado em parte) | Alta | O CI com build e testes (PR #99) já pegou um erro real. Faltam testes de cadastro e login (#86 aberta). | Concluir a #86, com teste de integração de login e envio de projeto (sucesso e 401). |
| R06 | Ativo (reformulado) | Média (era Baixa) | Os arquivos agora são imagens: sem limite de upload (padrão de 1 MB), sem rota de leitura e sem backup. | Configurar o limite com tratamento de erro, criar a rota de leitura e definir um backup. |
| R07 | Mitigado | Baixa | Problemas do Docker Compose (porta, jar, `.dockerignore`) corrigidos no PR #98. O CI não constrói as imagens. | Avaliar um job de CI de imagens, se o deploy exigir. |

### 4.2 Riscos novos

| ID | Risco | Probabilidade / Impacto | Prioridade | Mitigação | Responsável |
|----|-------|:---:|:---:|-----------|-------------|
| R08 | **Credenciais no repositório:** senha do MongoDB (`admin123`) no compose, no `application.properties`, no README e em scripts, e segredo do JWT com valor padrão fixo. O repositório é público. | Alta / Médio | Alta | Concluir a #100 (`.env` e GitHub Secrets), trocar a senha e exigir o `JWT_SECRET` por variável de ambiente. | Marcos Júnior |
| R09 | **Divergência de contrato entre front-end e back-end:** o modelo e as rotas do projeto mudaram sem contrato escrito; entre os PRs #107 e #109 o formulário ficou incompatível com a API. | Média / Médio | Média | Documentar o contrato (campos, rotas e erros) e avisar o front-end a cada mudança de modelo. | Gabriel Ferreira |
| R10 | **Padrões de projeto OO sem issue:** o enunciado da entrega 6 prevê padrões justificados e nenhuma issue do milestone os cobre. | Alta / Alto | Alta | Abrir a issue, escolher os padrões a partir de problemas reais do código e documentar com ADR. | Bernardo Vieira |
| R11 | **Vulnerabilidade em dependência:** o `npm audit` acusa 1 alta em `brace-expansion` (só ferramentas de desenvolvimento). | Baixa / Baixo | Baixa | `npm audit fix` em issue pequena, com build e testes antes do merge. | Gabriel Ferreira |

### 4.3 Riscos críticos agora

- **Alta:** R01, R02, R05, R08 e R10. **Média:** R03, R04, R06 e R09. **Baixa:** R07 e R11.
- A causa comum dos riscos altos é a mudança de escopo perto do prazo. Próxima revisão: ao final da Sprint 3.

## 5. Revisão dos riscos na Sprint 3 (22/10/2026)

Mesmos critérios das seções 2.1 e 2.2. Os responsáveis foram mantidos; os marcados "A definir" seguem pendentes de decisão do time.

### 5.1 Situação dos riscos

| ID | Status | Prioridade | Evidência | Ação na Sprint 4 |
|----|--------|:---:|-----------|------------------|
| R01 | Mitigado | Média | Escopo estável (M-08 ≈ 6%), restrito às páginas que já estavam em desenvolvimento. O `docs/inception.md` ainda descreve o escopo de artigos. | Manter o escopo fechado no planejamento e atualizar o inception. |
| R02 | Concretizado | Alta | A maior parte da documentação e da integração entrou nas últimas 24 horas antes do prazo (PRs #141 a #151, entre 22 e 23/10). | Distribuir os entregáveis com datas intermediárias na sprint. |
| R03 | Ativo | Média | Os cinco integrantes têm commits ou revisões na sprint, mas cinco dos oito PRs mergeados são de um mesmo integrante. | Um responsável por entregável e revisão cruzada. |
| R04 | Mitigado | Baixa | Sem dificuldade técnica nova; as decisões de escopo e de login com JWT estão nos ADRs 0004 e 0005. | Monitorar. |
| R05 | Mitigado em parte | Média | Cobertura de 83% (M-03), 26 testes de front-end e testes como checks obrigatórios. Os testes de integração com banco não rodaram na reengenharia. | Cobrir o upload de imagens com testes na Sprint 4. |
| R06 | Ativo | Média | Ainda sem limite de upload e sem rota de leitura de arquivo (#19 adiada). A reengenharia isolou o armazenamento no `ArmazenamentoArquivoService`, o que facilita a correção. | Implementar a #19. |
| R07 | Mitigado | Baixa | Docker Compose estável e CI com build e testes. | Monitorar. |
| R08 | Ativo | Alta | As credenciais continuam no `docker-compose.yml` e no `application.properties`, embora a #100 tenha sido fechada em 22/10. | Reabrir e concluir a #100. |
| R09 | Mitigado em parte | Média | As rotas públicas de listagem foram documentadas (`rotas-publicas-de-listagem-de-projetos.md`), mas o formato de erro da API continua duplicado. | Unificar o formato de erro. |
| R10 | Mitigado | Média | Arquitetura (#129), ADRs (#130) e reengenharia (#131) tiveram issue e PR próprios. | Planejar todos os entregáveis da etapa no início da sprint. |
| R11 | Ativo | Baixa | As dependências do front-end não foram atualizadas. | Issue pequena para `npm audit fix`. |

### 5.2 Risco novo

| ID | Risco | Probabilidade / Impacto | Prioridade | Mitigação | Responsável |
|----|-------|:---:|:---:|-----------|-------------|
| R12 | **Dados de exemplo na vitrine:** o `docker-compose.yml` liga `APP_SEED_PROJETOS_ENABLED`, que cria projetos fictícios quando o banco está vazio (`ListagensDataInitializer`). | Média / Médio | Média | Deixar o seed desligado por padrão e ligar só em desenvolvimento ou demonstração. | Pedro Valete |

## 6. Revisão dos riscos na Sprint 4 (11/11/2026)

Mesmos critérios das seções 2.1 e 2.2. Os responsáveis foram mantidos; os marcados "A definir" seguem pendentes de decisão do time.

### 6.1 Situação dos riscos

| ID | Status | Prob. / Impacto | Prioridade | Evidência | Ação na próxima etapa |
|----|--------|:---:|:---:|-----------|-----------------------|
| R01 | Ativo | Média / Médio | Média | O README e o aviso de escopo no `docs/inception.md` e no `docs/BASELINE.md` (#175) descrevem projetos. Itens funcionais entraram depois da baseline (M-08 = 50%): imagens, detalhe do projeto e galeria. | Fechar o escopo funcional no planejamento. |
| R02 | Ativo | Alta / Alto | Alta | O enunciado da entrega indica 5/11 e o milestone foi definido para 11/11; em 11/11 as issues de documentação e release (#159, #165 a #169) seguiam abertas. O VC registrado em M-07 é 0. | Datas intermediárias por entregável e confirmar o prazo no início da etapa. |
| R03 | Mitigado | Baixa / Médio | Baixa | Os cinco integrantes tiveram PR mergeado na `entrega-8`, no máximo 2 dos 7 PRs por pessoa (na Sprint 3 eram 5 de 8 de um mesmo integrante). | Manter a revisão cruzada. |
| R04 | Mitigado | Baixa / Médio | Baixa | O limite de upload exigiu ajuste de Spring e Tomcat (#178), resolvido no #179. Sem outra dificuldade técnica. | Monitorar. |
| R05 | Mitigado | Baixa / Alto | Média | 92 testes aprovados e cobertura de 84,63% ([M-03](metricas/M-03.md)). Os testes de autorização da #173 apontaram que um usuário alterava e excluía a conta de outro, corrigido no #176. | Manter os testes como checks obrigatórios. |
| R06 | Ativo | Média / Médio | Média | Limite de upload de 5 MB com resposta 413 (#178 e #179) e rota de leitura das imagens (#172). Ainda sem validação do tipo do arquivo no upload e sem backup. | Validar que o arquivo é imagem e definir backup do volume do MongoDB. |
| R07 | Mitigado | Baixa / Médio | Baixa | O CI passou a subir o `docker-compose.yml` com o `.env.example` e a testar em Mongo 8, igual ao compose (PR #180). | Monitorar. |
| R08 | Mitigado em parte | Média / Médio | Média | O #156 (PR #158) tirou as credenciais do código: o compose exige as variáveis `MONGO_ROOT_*` e `JWT_SECRET` do `.env` (ignorado pelo Git) e o `application.properties` exige o `JWT_SECRET`; o modelo é o `.env.example`. A senha antiga `admin123` segue no histórico do Git (repositório público) e como valor padrão de dois testes de integração. | Tirar o `admin123` dos testes e usar valores aleatórios no staging, nunca os do `.env.example`. |
| R09 | Mitigado em parte | Média / Médio | Média | O formato de erro da API segue duplicado: `ResponseErro` no tratador global e `{status, erro}` nos controllers. O novo 413 usa o primeiro. | Unificar o formato de erro. |
| R10 | Mitigado | Baixa / Médio | Baixa | Sem mudança: arquitetura, ADRs e reengenharia da Sprint 3 seguem entregues. | Monitorar. |
| R11 | Ativo | Baixa / Baixo | Baixa | As dependências do front-end não mudaram entre a `entrega-7` e a `entrega-8`. | `npm audit fix` em issue pequena. |
| R12 | Mitigado em parte | Baixa / Médio | Baixa | O compose desliga o seed por padrão (`:-false`), mas o `.env.example` liga (`True`) e o `docs/DEPLOY.md` diz que o padrão é desligado. | Alinhar o `.env.example` e o `DEPLOY.md`; se o staging usar o seed, registrar como dados de demonstração. |

### 6.2 Riscos novos

| ID | Risco | Probabilidade / Impacto | Prioridade | Mitigação | Responsável |
|----|-------|:---:|:---:|-----------|-------------|
| R13 | **Staging não configurado:** as issues #161 a #164 (staging, deploy automatizado, validação e `DEPLOY.md`) foram fechadas como não planejadas em 11/11. Depois, publicou o site e a API no Render e configurou o MongoDB Atlas; não há ambiente separado de staging. | Mitigado em parte / Médio | Média | Manter o ambiente publicado e o local documentados; planejar staging apenas se necessário. Detalhes em [DEPLOY.md](DEPLOY.md) e o histórico da decisão em [ADR-0007](adr/ADR-0007.md). | Marcos Júnior |
| R14 | **Pipeline sem todos os checks obrigatórios:** o ruleset da `entrega-*` exige 5 checks; `Docker (Compose)` e os dois builds não são obrigatórios, e a proteção da `main` não pôde ser conferida. | Ativo / Médio | Média | Tornar os checks relevantes obrigatórios nas regras do repositório e conferir a proteção da `main`; depende de permissão administrativa. | Pedro Valete |

## 7. Revisão documental para a Entrega 9 (16/11/2026; atualização em 18/11/2026)

Esta revisão registra o estado documental observado em 16/11. A atualização de
18/11 incorpora a publicação feita pela equipe em 17/11, documentada em
[DEPLOY.md](DEPLOY.md); não representa nova execução de pipeline nem validação
independente do ambiente remoto.

| ID | Estado revisto | Evidência e encaminhamento |
|---|---|---|
| R06 | Ativo | O limite de 5 MB e a leitura de imagens foram implementados. Validação do tipo real do arquivo e backup do volume seguem pendentes. |
| R08 | Mitigado em parte | Segredos exigidos por ambiente desde #156; `admin123` continua no histórico Git e em dois testes de integração. Remover dos testes e avaliar rotação histórica permanecem pendentes. |
| R12 | Ativo — inconsistência | `docker-compose.yml` usa falso como padrão, mas `.env.example` contém `APP_SEED_PROJETOS_ENABLED=True`; `DEPLOY.md` descreve seed desligado. A configuração e a documentação divergem. |
| R13 | Mitigado em parte | Há ambiente publicado no Render com MongoDB Atlas e instruções locais via Compose; staging, monitoramento e backup seguem ausentes. URLs e acesso de avaliação estão em [DEPLOY.md](DEPLOY.md). |
| R14 | Ativo | Não há evidência local de que os builds e o job Docker sejam checks obrigatórios; a proteção da `main` permanece sem confirmação. |

Os responsáveis ainda marcados como “A definir” dependem de decisão da equipe;
nenhuma atribuição individual foi inferida nesta revisão documental. R06, R08,
R12, R13 e R14 devem permanecer no acompanhamento até que haja evidência de
mitigação ou aceite formal.

## 8. Definição dos responsáveis (30/11/2026)

A avaliação da Entrega 6 (achado A10) apontou riscos sem responsável: R02 e R03 com
`[Nome do integrante]` e os riscos novos com "A definir". Os responsáveis foram propostos
por Bernardo Vieira (Scrum Master) a partir do papel de cada integrante e as tabelas acima
foram atualizadas. A confirmação da equipe fica registrada na revisão do PR desta mudança:

| Risco | Responsável | Motivo |
|---|---|---|
| R02 Prazo | Bernardo Vieira | Scrum Master: planejamento e acompanhamento do cronograma |
| R03 Equipe | Bernardo Vieira | Scrum Master: distribuição de tarefas e comunicação |
| R08 Credenciais | Marcos Júnior | DevOps/Infra e autor do cadastro e do JWT |
| R09 Contrato front-end/back-end | Gabriel Ferreira | Front-end, quem consome a API |
| R10 Padrões de projeto | Bernardo Vieira | Arquiteto de Software |
| R11 Dependência vulnerável | Gabriel Ferreira | Dependências do front-end |
| R12 Dados de exemplo | Pedro Valete | DBA |
| R13 Staging | Marcos Júnior | DevOps/Infra |
| R14 Checks obrigatórios | Pedro Valete | Configuração do CI |

Correções de registros anteriores:

- **R05 (seção 4.1):** o texto "faltam testes de cadastro e login" valia antes do PR #110.
  No marco da Entrega 6 já havia testes HTTP de cadastro, login e publicação com banco real.
- **R10:** mitigado na Sprint 3 (#94 fechada em 23/10, `docs/PADROES-DE-PROJETO.md`,
  ADRs 0004 a 0007 e reengenharia #131). Fica em monitoramento.
- **R06:** o servidor passou a validar o tipo real do arquivo pelos primeiros bytes (PNG, JPEG,
  WEBP, GIF e AVIF) e a gravar o tipo detectado. Falta o backup do volume do MongoDB.
- **R14:** em 30/11/2026, o ruleset da `entrega-*` exige os 8 checks do CI, incluindo os builds e
  o Docker (conferido pela API do GitHub). A proteção da `main` segue sem confirmação.
