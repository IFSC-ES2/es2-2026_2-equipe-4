# Registro de uso de inteligência artificial

Conforme o *Protocolo de uso de inteligência artificial* da disciplina.

## Declaração de responsabilidade

> Declaramos que as ferramentas de inteligência artificial utilizadas neste projeto
> serviram como apoio ao desenvolvimento. Todo código, documentação, decisão técnica e
> artefato entregue foi revisado, compreendido e validado pela equipe, que assume
> integral responsabilidade acadêmica e técnica pelo trabalho.

## Registros

- Data: 06/08/2026
  Ferramenta: Claude
  Uso: apoio na criação dos templates
  Artefato: templates de issues e pull request
  Validação: pesquisa em documentos do github

- Data: 14/08/2026
Ferramenta: Claude
Uso: apoio na atualização do README.md.
Artefato: README.md
Validação: conferência manual do conteúdo adicionado e dos links referenciados

- Data: 26/08/2026
Ferramenta: Claude
Uso: apoio na criação e estudos para configuração dos checks obrigatórios (CI)
Artefato: ci.yml
Validação: sintaxe e flags conferidas na documentação do Github Actions e do lychee

- Data: 27/08/2026
Ferramenta: Claude
Uso: auxílio na formatação e estrutura em Markdown no arquivo de estimativas
Artefato: ESTIMATIVAS.md
Validação: visualização e validação manual da estrutura construída

- Data: 27/08/2026
Ferramenta: Generative Pre-trained Transformer (GPT)
Uso: Organização do MarkDown
Artefato: BASELINE.md
Validação: Leitura e pequenas correções feitas

- Data: 27/08/2026
Ferramenta: ChatGPT
Uso: apoio organização e documentação das métricas de produto, processo e projeto
Artefato: Fichas M-01.md a M-08.md em docs/metricas/
Validação: Conferência das métricas, fórmulas, classificações e interpretações com o material da disciplina e revisão manual dos documentos

- Data: 03/09/2026
Ferramente: Generative Pre-trained Transformer (GPT)
Uso: Organização do MarkDown - organização das tabelas
Artefato: riscos.md
Validação: Leitura e pequenas correções feitas 

- Data: 03/09/2026  
  Ferramenta: Claude
  Uso: apoio na seleção das regras do markdownlint e na construção do job de lint do CI
  Artefato: ci.yml e .markdownlint.jsonc
  Validação: a primeira execução local do linter avisou mais de 300 violações, com a grande maioria sendo de estilização.
  Optei por desativar esse conjunto padrão e ativar apenas as regras que pegam Markdown quebrado, tendo cada regra escolhida conferida
  na documentação do markdownlint e validado localmente.

- Data: 03/09/2026  
  Ferramenta: Claude
  Uso: apoio na definição dos critérios de qualidade do projeto (ajuda a relacionar os itens prioritários com os riscos).
  Artefato: docs/qualidade.md
  Validação: Conferi linha a linha o mapeamento risco → atributo de qualidade contra a tabela original de riscos, e verifiquei que as métricas citadas (ex.: complexidade ciclomática, acoplamento, densidade de defeitos) correspondem exatamente às já definidas nas métricas, sem duplicação. Também revisei a terminologia usada frente ao modelo ISO/IEC 25010.

- Data: 03/09/2026
  Ferramenta: Claude
  Uso: apoio na estrutura do documento de fluxo de trabalho
  Artefato: fluxo-de-trabalho.md
  Validação: cada tópico foi conferido no documento da entrega 4 e validado visualmente

- Data: 12/09/2026
  Ferramenta: Claude
  Uso: Nomeclatura de métodos da API em SpringBoot, e configurações para rotas inválidas. Desenvolvimento de DTO para agilizar o desenvolvimento.
  Artefatos: src/backend/artigos/src/main/java/ifsc/edu/artigos/dtos/* e src/backend/artigos/src/main/resources/application.properties
  Validação: A API foi inicializada com sucesso, as partes desenvolvida com IA foram testadas via requisições usando curl.

- Data: 14/09/2026
  Ferramenta: Claude
  Uso: Configuração rápida de um container e configuração necessaria para conectar com a API.
  Artefats: src/backend/artigos/src/main/resources/application.properties e docker-compose.yml
  Validação: A API foi inicializada corretamente, e um integrante da equipe, com experiência nessa área do desenvolvimento, realizou a revisão.
  
- Data: 14/09/2026
  Ferramenta: ChatGPT
  Uso: Apoio na implementação de um drag and drop dropzone.
  Artefato: Enviar.jsx
  Validação: Código revisado e adaptado.

- Data: 14/09/2026
  Ferramenta: Claude
  Uso: Apoio na persistência dos metadados no MongoDB, ajuda na correção de dependências e da property de conexão
  Artefatos: build.gradle, application.properties, ArquivoMetadadoDTO.java e ArquivoService.java
  Validação: Testado via Postman, podendo observar os dados persistindo depois de reiniciar a aplicação, com cada artigo recebendo ID único

- Data: 15/09/2026
  Ferramenta: Codex (GPT-5)
  Uso: Apoio na estruturação do formulário de submissão, validação dos campos e revisão do layout responsivo.
  Artefatos: Front-end/index.html, Front-end/src/Enviar.jsx, Front-end/src/Enviar.css e Front-end/src/index.css
  Validação: Código revisado pela equipe, lint e build executados com sucesso e layout conferido em tamanhos de desktop e celular.

- Data: 15/09/2026
  Ferramenta: Claude
  Uso: Ajuda nos estudos de configuração do CORS no Spring
  Artefatos: WebConfig.java
  Validação: Implementação do CORS no nosso backend, permitindo requisições da porta padrão do Vite (5173), e testando via fetch no navegador

- Data: 16/09/2026
  Ferramenta: Gemini
  Uso: apoio na inclusão de testes com Gradle no CI e criação dos testes unitários do backend
  Artefatos: ci.yml, ArquivoServiceTest.java e ArtigosApplicationTests.java
  Validação: execução dos testes via Gradle (`./gradlew test`) e validação da pipeline no GitHub Actions

- Ferramenta: ChatGPT
  Uso: Apoio na implementação da ponte (API) entre o Backend e Frontend.
  Artefato: Enviar.jsx
  Validação: Código revisado e adaptado.

  
- Data: 17/09/2026
  Ferramenta: ChatGPT
  Uso: Desenvolvimento do script que baixa os arquivos do banco usando Python
  Artefato: main.py
  Validação: Testado e revisado

- Data: 17/09/2026
  Ferramenta: Codex (OpenAI)
  Uso: Apoio na definição do escopo, coleta e documentação das métricas M-01 (NCLOC) e M-04 (CBO interno).
  Artefatos: docs/metricas/M-01.md e docs/metricas/M-04.md
  Validação: Conferência das contagens de linhas e das dependências internas por tipo no código-fonte; verificação com `git diff --check`.
  Ferramenta: Claude
  Uso: Apoio na formatação do README atualizado
  Artefato: README.md
  Validação: Revisado visualmente e validado

- Data: 17/09/2026
  Ferramente: Claude
  Uso: Formatação e ajuda na finalização da documentação da Sprint 1
  Artefato: sprint-1.mds
  Validação: Revisado visualmente e checado no Github

- Data: 22/09/2026
  Ferramenta: Claude
  Uso: Apoio na criação dos Dockerfile e ajuda na correção de problemas ao longo do processo
  Artefato: docker-compose.yml, src/backend/artigos/Dockerfile, src/frontend/Dockerfile, src/backend/artigos/.dockerignore, src/backend/artigos/build.gradle
  Validação: Após ajuda nas correções, foi revisado e testado ao vivo a aplicação por inteira, enviando um artigo de teste

- Data: 28/09/2026
  Ferramenta: Claude
  Uso: Desenvolvimento do script em python para realização dos testes manuais
  Artefato: testes-manuais-python/*
  Validação: Revisados e executados.
  
- Data: 28/09/2026
  Ferramenta: copilot  
  Uso: Desenvolvimento da path de criação de contas, ajustados erros de conexões e erros de importações das classes e ajuda na lógica de alguns endpoints
  Artefato: ../../backend/artigos/src/main/java/accountcreation/*
  Validação: Revisados e executados.
  Observação: O package de cadastro foi reaproveitado de outro projeto, sendo necessario somente a correção de integração para esse projeto e alteração do banco para mango.

- Data: 29/09/2026
  Ferramenta: codex  
  Uso: integração dos sistema, conf=iguração do JWT e corrigir erros;
  Artefato: ../../backend/artigos/src/main/java/accountcreation/* & ../../backend/artigos/src/main/java/login/* (Ele alterar algumas linhas detro desses package, em alguns alterou 1 ou 2 linhas, mas de modo geral ele fez uma revisão nos dois package por está dando alguns erros de integrações, e configurações)
  Validação: Revisados e executados.
  Observação: O package de login, assim como o cadastro, foi reaproveitado de outro projeto, sendo necessario somente a correção de integração para esse projeto e alteração do banco para mango.

- Data: 01/10/2026
  Ferramenta: Claude
  Uso: apoio na alteração de nomes de pastas e caminhos de arquivos pelo projeto todo
  Artefato: todos arquivos que continham "artigos"
  Validação: revisado e testado com build para o projeto

- Data: 01/10/2026
  Ferramenta: ChatGPT
  Uso: Apoio na implenetação da ponte (API) de Login e Cadastro.
  Artefato: Login.jsx e Cadastro.jsx
  Validação: Código revisado e adaptado.
  
  - Data: 01/10/2026
  Ferramenta: Claude
  Uso: apoio na criação da documentação da Sprint 2
  Artefato: docs/sprints/sprint-2.md
  Validação: revisado manualmente

 - Data: 01/10/2026
  Ferramenta: ChatGPT
  Uso: Auxílio na revisão, e estrutura do .md
  Artefato: docs/metricas/M-02.md
  Validação: revisado manualmente

 - Data: 19/10/2026
  Ferramenta: copilot 
  Uso: Documentação e injeção de projetos
  Artefato: src/backend/docs/rotas-publicas-de-listagem-de-projetos.md  
  docker-compose.yml (esperar o container iniciar)
  src/backend/projeto/src/test/java/ifsc/edu/projetos/listagens/* - Elaboração total
  src/backend/projeto/src/main/java/ifsc/edu/projetos/listagens/* - Ajuda na lógica e desenvolvimento
  Validação: revisado manualmente

  - Data: 20/10/2026
  Ferramenta: ChatGPT
  Uso: Auxilio na implementação da Vitrine de Projetos
  Artefato: src/frontend/components/MapaProjetos/MapaProjetos.jsx
  Validação: revisado manualmente e adaptado.

- Data: 22/10/2026
  Ferramenta: ChatGPT
  Uso: Apoio na dos testes do frontend; orientação na interpretação de falhas e atualização dos testes de cadastro, login, submissão e do fluxo simulado de login seguido de envio de projeto.
  Artefatos: src/frontend/src/pages/Cadastro/Cadastro.test.jsx, src/frontend/src/pages/Login/Login.test.jsx, src/frontend/src/pages/Submissao/Enviar.test.jsx, src/frontend/src/Enviar.contract.test.jsx e src/frontend/src/pages/Cadastro/Cadastro.jsx.
  Validação: Comparação dos testes com o comportamento das telas e da API; execução via Vitest com aprovação dos 3 testes de cadastro, 3 de login e 7 de submissão; As alterações nos testes foram realizadas pelo integrante.
  - Data: 22/10/2026
  Ferramenta: Claude
  Uso: Apoio no planejamento da Sprint 3
  Artefato: docs/sprints/sprint-3.md
  Validação: Validado visualmente e de acordo com o backlog

- Data: 22/10/2026
  Ferramenta: Codex
  Uso: Apoio na separação do armazenamento de arquivos, testes e medição da issue #131.
  Artefatos: ProjetoService.java, ArmazenamentoArquivoService.java, testes de serviços e upload, scripts/medir_armazenamento.py e docs/REENGENHARIA.md.
  Validação: 13 testes passaram antes e 21 depois, com JDK 25.0.2 e Gradle 9.7.1. Medição executada nas duas versões. Testes com banco real não executados; revisão da equipe pendente.
  
- Data: 22/10/2026 
  Uso: Apoio na documentação da arquitetura real do MVP e nos diagramas da issue #129.
  Artefatos: docs/ARQUITETURA.md, docs/diagramas/contexto.md, docs/diagramas/conteineres.md e link no README.md.
  Validação: Conferência por leitura do código e checagem dos links locais. Aplicação não executada; revisão da equipe e conferência após a refatoração #131 pendentes.

- Data: 22/10/2026
  Ferramenta: Codex (OpenAI)
  Uso: Apoio na revisão dos ADRs existentes e redação das decisões sobre projetos e JWT.
  Artefatos: docs/adr/ADR-0001.md a ADR-0005.md e links do README.md.
  Validação: Confronto com código, configuração e histórico da entrega-7; verificação de links internos e `git diff --check`.
  
  - Data: 23/10/2026
  Ferramenta: ChatGPT
  Uso: Apoio na análise do CI e dos testes da Sprint 3 (#132), explicação de mocks e do MemoryRouter, orientação inicial dos testes essenciais das páginas Projetos e Sobre. Auxílio na redução do escopo dos testes e na priorização das pendências por entrega, sem alterar a configuração do CI.
  Artefatos: src/frontend/src/pages/Projetos/Projetos.test.tsx e src/frontend/src/pages/Sobre/Sobre.test.jsx.
  Validação: Comparação dos testes com o comportamento dos componentes; execução de `npm run test -- --run`, com aprovação dos 2 testes do frontend, incluindo 7 de Projetos e 5 de Sobre.

- Data: 09/11/2026
  Ferramenta: Claude
  Uso: Ajuda para os comandos que deveriam ser executados no containers e comandos a serem colocados no docker-compose para usar o .env
  Artefatos: docker-compose.yaml
  Validação: Toda a aplicação foi iniciado mais de 3x para validar o funcionamento de todos as partes.

- Data: 09/11/2026
  Ferramenta: ChatGPT
  Uso: Ajuda para melhoramente/atualização da aparencia do site/frontend.
  Artefatos: Enviar.css
  Validação: revisado manualmente e adaptado.

- Data: 10/11/2026
  Ferramenta: Claude
  Uso: Apoio na resolução do código de troca de imagem do projeto
  Artefatos: ProjetoService.java, ProjetoController.java, GlobalExceptionHandler.java, application.properties e src/frontend/public/imagens-padrao/
  Validação: código rodado e testado, vendo o resultado das imagens nos projetos

- Data: 10/11/2026
  Ferramenta: Claude
  Uso: Apoio na implementação da página de detalhes do projeto, da rota de leitura das imagens e do registro de erros no log (#172).
  Artefatos: src/frontend/src/pages/ProjetoDetalhe/, Projetos.jsx, ProjetoController.java e GlobalExceptionHandler.java
  Validação: página conferida no navegador e testes do front-end executados

- Data: 11/11/2026
  Ferramenta: Claude
  Uso: Apoio no preenchimento das fichas M-05 e M-08 da Sprint 4 (levantamento de PRs)
  Artefatos: docs/metricas/M-05.md e docs/metricas/M-08.md
  Validação: Contagens conferidas com os PRs e issues do GitHub
  
  - Data: 11/11/2026
  Ferramenta: Claude
  Uso: Apoio na atualização do README para a Entrega 8 (#167): conferência das rotas e do estado do produto no código e redação.
  Artefatos: README.md
  Validação: Funcionalidades e limitações conferidas com as rotas da API, as páginas do front-end e as issues; markdownlint e links sem erros.
  
  - Data: 11/11/2026
  Ferramenta: Claude
  Uso: Apoio no fechamento e nas contribuições individuais da Sprint 4 (#168): levantamento de issues, PRs, commits e revisões no GitHub e redação.
  Artefatos: docs/sprints/sprint-4.md
  Validação: Dados conferidos com as páginas das issues e dos PRs; markdownlint e links sem erros.
  
  - Data: 11/11/2026
  Ferramenta: Claude
  Uso: Apoio na revisão dos riscos e da qualidade da Sprint 4
  Artefatos: docs/riscos.md e docs/qualidade.md
  Validação: Afirmações conferidas com o código, os PRs, as issues e as métricas

  - Data: 17/11/2026
  Ferramenta: Claude
  Uso: Apoio na documentação do ambiente de execução, com o enxugamento do passo a passo do Render
  Artefatos: docs/DEPLOY.md, README.md e docs/riscos.md
  Validação: URLs, variáveis e configurações conferidas com os serviços publicados e o código
- Data: 17/11/2026
  Ferramenta: Codex
  Uso: Implementação da paginação da galeria e dos testes de carregamento e recuperação de falha (#195).
  Artefatos: `Projetos.jsx` e `Projetos.test.tsx`.
  Validação: Build e 45 testes do frontend passaram.

- Data: 17/11/2026
  Ferramenta: Codex
  Uso: Remoção da exclusão sem suporte da galeria e ajuste do teste da #193.
  Artefatos: `Projetos.jsx` e `Projetos.test.tsx`.
  Validação: Build e 43 testes do frontend passaram.

- Data: 17/11/2026
  Ferramenta: Codex
  Uso: Atualização do título da aba e criação do favicon do PublicaIFSC (#198).
  Artefatos: `src/frontend/index.html` e `src/frontend/public/favicon-publicaifsc.svg`.
  Validação: Build do frontend e verificação do título e do SVG na página inicial e em uma rota interna no preview de produção.

- Data: 17/11/2026
  Ferramenta: Codex
  Uso: Implementação do encerramento da sessão expirada e do redirecionamento após `401` na submissão (#194).
  Artefatos: Sessão, cabeçalho, login e submissão do frontend, com os respectivos testes.
  Validação: Build e 46 testes do frontend passaram. O lint dos arquivos alterados passou.

- Data: 17/11/2026
  Ferramenta: Codex
  Uso: Validação de imagens, mensagens de erro e reaproveitamento de uploads na submissão (#196).
  Artefatos: Página de submissão, estilos e testes do frontend.
  Validação: Build, testes do frontend e ESLint da submissão passaram.

- Data: 18/11/2026
  Ferramenta: Codex
  Uso: Implementação da rota de exclusão de projetos pelo autor e proteção contra recriação durante a troca de imagem (#211).
  Artefatos: Controller, serviço, repositório, tratamento de erros e testes do backend de projetos.
  Validação: Os 55 testes do backend passaram com Java 25 e MongoDB 8.



- Data: 16/11/2026
  Ferramenta: Codex (OpenAI)
  Uso: O modelo leu os detalhes da entrega `ES2-projeto-9.pdf` e avaliou diversos aspectos do projeto para verificar se o trabalho realizado estava de acordo com os requisitos solicitados pelo professor. Além disso, produziu alguns arquivos como resultado dessa análise abrangente de todo o projeto.
  Artefatos: README.md, docs/ARQUITETURA.md, docs/diagramas/, docs/RETROSPECTIVA.md, docs/PADROES-DE-PROJETO.md, 
  Validação: Revisado por um membro da equipe e testado em Markdown.



  - Data: 18/11/2026
  Ferramenta: Codex (OpenAI)
  Uso: Reconciliação da documentação da Entrega 9 com a implantação publicada em 17/11; atualização dos ambientes Render/Atlas e do histórico de riscos e decisões.
  Artefatos: README.md, docs/DEPLOY.md, docs/ARQUITETURA.md, docs/diagramas/conteineres.md, docs/entregas/release-candidate.md
  Validação: Conferência com a documentação de deploy em `origin/entrega-9`, busca por afirmações desatualizadas e `git diff --check`;

- Data: 18/11/2026
  Ferramenta: Codex
  Uso: Implementação do botão Apagar na galeria para o autor do projeto, com identificação pela sessão e confirmação da exclusão (#210).
  Artefatos: Página e testes da galeria, rota de autenticação, documentação e testes do backend.
  Validação: Build e 60 testes do frontend passaram. Os 50 testes do backend passaram, assim como os testes HTTP de autenticação e exclusão em uma cópia local com o PR #212.

- Data: 18/11/2026
  Ferramenta: Claude
  Uso: Apoio na implementação da rota de edição dos dados do projeto pelo autor no backend
  Artefatos: `ProjetoController.java`, `ProjetoService.java`
  Validação: Compilação do backend e teste manual na API local

- Data: 18/11/2026
  Ferramenta: Codex
  Uso: Implementação das melhorias de QA do MVP (#201), com validações de publicação e login, testes de imagens e gestão da conta, índice único de e-mail e verificações no CI.
  Artefatos: Código e testes em `src/backend/projetos` e `src/frontend`, além de `.github/workflows/ci.yml`.
  Validação: 59 testes do backend passaram com MongoDB 8 isolado e 65 testes do frontend passaram. ESLint, builds e verificações HTTP do Docker Compose passaram localmente.

- Data: 18/11/2026
  Ferramenta: Codex
  Uso: Implementação do formulário de edição e das ações do autor no detalhe do projeto (#217).
  Artefatos: Galeria, detalhe, formulário de submissão e adaptações nos testes existentes do frontend.
  Validação: Build, ESLint e os 65 testes existentes do frontend passaram. A suíte do backend passou com MongoDB 8.

- Data: 18/11/2026
  Ferramenta: Codex
  Uso: Remoção do texto do mapa de projetos e dos links sem destino no rodapé (#216).
  Artefatos: `MapaProjetos.jsx`, `MapaProjetos.css` e `Footer.jsx`.
  Validação: Build e ESLint do frontend passaram.

- Data: 18/11/2026
  Ferramenta: Claude
  Uso: Apoio no preenchimento das fichas M-05 e M-08 da Sprint 5
  Artefatos: docs/metricas/M-05.md e docs/metricas/M-08.md
  Validação: Contagens conferidas com os PRs mergeados na entrega-9 e as datas de criação das issues no GitHub

- Data: 18/11/2026
  Ferramenta: Claude
  Uso: Apoio no preenchimento das fichas M-01 e M-04 da Sprint 5
  Artefatos: docs/metricas/M-01.md e docs/metricas/M-04.md
  Validação: Método de contagem reproduziu os valores da Sprint 4 (3.776 NCLOC e CBO 40) antes de ser aplicado ao código da entrega-9
  Ferramenta: Codex
  Uso: Apoio na documentação dos 18 casos de aceitação do MVP (#214), na revisão dos vínculos com as issues e no registro da aprovação dos quatro casos de edição.
  Artefato: [docs/ACEITACAO.md](docs/ACEITACAO.md).
  Validação: Status e totais conferidos com os resultados da execução manual informados pelo responsável. Vínculos verificados nos critérios das issues e nos PRs correspondentes.
  Ferramenta: Claude
  Uso: Apoio na atualização da release candidate, da retrospectiva e do README e no levantamento da contribuição individual da Entrega 9 (#215).
  Artefatos: docs/entregas/release-candidate.md, docs/RETROSPECTIVA.md e README.md
  Validação: PRs, autores, revisores e issues conferidos no GitHub, comportamento da galeria conferido no código

- Data: 30/11/2026
  Ferramenta: Claude
  Uso: Apoio na recuperação da Entrega 6: fechamento retroativo da Sprint 2, revisão da M-01 com script de contagem, conferência da M-04, responsáveis dos riscos e remoção dos restos do modelo de artigos.
  Artefatos: docs/entregas/recuperacao-entrega-6.md, docs/sprints/sprint-2.md, docs/riscos.md, docs/metricas/M-01.md, docs/metricas/M-04.md, scripts/medir_ncloc.py, ConfiguracaoController.java, WebConfig.java e src/backend/docs/rotas_padroes_da_api.md
  Validação: O script reproduziu as linhas totais e em branco registradas na Sprint 2 no commit a7d0228; issues, PRs e datas conferidos no GitHub; backend compilado; script conferido com os valores registrados nas Sprints 1 a 5; responsáveis dos riscos propostos pelo Scrum Master, a confirmar pela equipe na revisão do PR

- Data: 30/11/2026
  Ferramenta: Claude
  Uso: Apoio na segunda parte da recuperação da Entrega 6: atualização do DoD, do fluxo de trabalho e dos guias de rotas, notas de escopo na Inception, qualidade e estimativas, e validação no servidor do tipo das imagens enviadas.
  Artefatos: docs/dod.md, docs/fluxo-de-trabalho.md, src/backend/docs/rotas-login.md, src/backend/docs/rotas-de-criacao-de-contas.md, docs/inception.md, docs/qualidade.md, docs/ESTIMATIVAS.md, ArmazenamentoArquivoService.java e os testes ArmazenamentoArquivoServiceTest e ProjetoUploadControllerTest
  Validação: Rotas e códigos de resposta conferidos no código (Authorization, AccountController e GlobalExceptionHandler); checks do ruleset conferidos pela API do GitHub; testes de unidade do upload e do ProjetoService passaram localmente (25 testes); os testes de integração com MongoDB ficam para o CI
