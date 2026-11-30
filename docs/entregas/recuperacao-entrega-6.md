# Recuperação da Entrega 6 — Bernardo Vieira de Souza

Pedido de revisão da nota individual da Entrega 6 (Sprint 2), que foi **3,5**.

A avaliação ([`avaliacao/ENTREGA-6.md`](../../avaliacao/ENTREGA-6.md)) registrou que, no papel de
**Arquiteto de Software / Scrum Master**, minha contribuição na Sprint 2 se limitou às métricas
M-01 e M-04. Ela não encontrou ADRs, padrões de projeto, coordenação ou revisão de PRs da minha
parte. Concordo com essa leitura do período: na Sprint 2 minha participação foi pequena.

Este documento reúne duas coisas:

1. o que fiz **nesta recuperação (30/11/2026)** para fechar as pendências da Entrega 6 que são
   do meu papel;
2. o que fiz **nas sprints seguintes** que responde a achados da avaliação.

Nada aqui é apresentado como entregue dentro do prazo da Entrega 6. Tudo que é posterior a
01/10/2026 está datado.

## 1. Feito nesta recuperação (30/11/2026)

| Achado | Pendência | O que foi feito |
|---|---|---|
| A2 — planejamento e fechamento incompletos | `docs/sprints/sprint-2.md` com "A preencher" nas seções 5.2, 5.3, 6 e 8 | Seções preenchidas: issues concluídas com os PRs, parciais e replanejadas com o destino de cada uma, métricas da Sprint 2 comparadas à Sprint 1, análise planejado × executado e marco. Uma nota no topo da seção 5 diz que o fechamento é retroativo. |
| A9 — métricas sem fonte nem corte | M-01 sem commit de corte; M-01 (1.962) e M-06 (1,938 KLOC) divergiam | Criado o [`scripts/medir_ncloc.py`](../../scripts/medir_ncloc.py), que mede o NCLOC em qualquer commit. No corte `a7d0228`, arquivos, linhas totais e linhas em branco batem com o registrado; os comentários eram 33, não 4. O NCLOC correto é **1.933**; no merge `0ee474a` é 1.939, próximo do valor da M-06. O script também foi conferido nos cortes das Sprints 1, 3, 4 e 5 (diferenças de 1 a 2 linhas). A revisão está na [M-01](../metricas/M-01.md), sem apagar o valor original. A [M-04](../metricas/M-04.md) foi conferida no mesmo commit (CBO 31 confirmado) e ganhou o comando de conferência. |
| A10 — riscos sem responsável | R02 e R03 com `[Nome do integrante]`; R08 a R14 com "A definir"; R05 e R10 desatualizados | Responsáveis propostos pelo papel de cada integrante e registrados na seção 8 de [`riscos.md`](../riscos.md), com confirmação da equipe na revisão do PR. R05 e R10 corrigidos. |
| A14 — restos do modelo de artigos no código | `"Artigos API"` em `ConfiguracaoController.java`; bloco comentado `ifsc.edu.artigos` em `WebConfig.java`; `spring.application.name=artigos` na documentação da API | `/info` passa a responder `"PublicaIFSC API"`; bloco comentado removido; documentação da API atualizada. |
| A12 — documentação desatualizada | DoD citava a `entrega-2`; fluxo de trabalho citava a `entrega-4` e "3 checks"; guias de rota divergiam (`/auth/` × `/auth/status`, "todas as rotas protegidas" × GETs públicos) e citavam página de teste removida | DoD e fluxo de trabalho valem para qualquer `entrega-N`; o fluxo lista os 8 checks do CI e registra que o ruleset da `entrega-*` exige os 8 (conferido pela API em 30/11). Guias de rota alinhados ao código: rotas públicas, `403` para conta de outro usuário, formato de erro e `JWT_SECRET` obrigatório. |
| A1 / A14 — artefatos de definição do produto | Inception, qualidade e estimativas ainda descreviam o MVP de artigos/PDF sem login | Notas na Inception junto das frases sobre autenticação, aviso de escopo no `qualidade.md` e nota no `ESTIMATIVAS.md` dizendo que os itens da Sprint 2 não foram reestimados. |
| A5 — upload sem política de tipo | O servidor gravava qualquer arquivo não vazio, com o tipo declarado pelo cliente | O `ArmazenamentoArquivoService` reconhece o formato pelos primeiros bytes (PNG, JPEG, WEBP, GIF e AVIF, os mesmos do front-end), rejeita o resto com `400` e grava o tipo detectado, não o declarado. Testes de unidade cobrem a rejeição e a detecção. |

## 2. Feito nas sprints seguintes

Trabalho meu, posterior à Entrega 6, que responde a achados da avaliação:

| Achado da Entrega 6 | Entrega | Quando |
|---|---|---|
| A14 — mudança de produto sem ADR | ADR-0004 (vitrine de projetos) e ADR-0005 (login com JWT e consulta pública), revisão e consolidação das ADRs (PR #143, #130) | Sprint 3, 23/10 |
| A8 / papel de arquiteto | Documentação da arquitetura real do MVP em `docs/ARQUITETURA.md` (PR #144, #129) | Sprint 3, 23/10 |
| A8 / A5 — padrão e responsabilidade do armazenamento | Reengenharia: extração do `ArmazenamentoArquivoService`, com teste de upload e medição antes/depois (PR #147, #131) | Sprint 3, 23/10 |
| A7 — validação dos testes e do CI | Registro da validação dos testes e do CI (PR #148, #132) | Sprint 3, 23/10 |
| A5 — sem rota de leitura de imagem | Rota pública `GET /projetos/imagens/{id}` e página de detalhe do projeto (PR #177, #172) | Sprint 4, 11/11 |
| A6 — listagem só na API | Galeria além da primeira página (PR #204) | Sprint 5, 18/11 |
| A5 — upload sem validação | Validação das imagens antes do envio e reaproveitamento de uploads já concluídos (PR #205) | Sprint 5, 18/11 |
| Mesmo princípio do A3 (verificação de dono), aplicado aos projetos | Exclusão de projeto só pelo autor, no back-end e na interface (PRs #212 e #213); edição dos próprios projetos (PR #220) | Sprint 5, 18/11 |

Nas Entregas 7 e 8 também revisei PRs de colegas, como o planejamento da Sprint 3 (#141) e os
testes da Entrega 8 (#183), o que a avaliação da Entrega 6 não encontrou.

A correção da verificação de dono das **contas** (achado A3) foi feita pelo Marcos (PR #176) e
a remoção das credenciais do código (achado A4) também (PR #158). Não estão listadas como
trabalho meu.

## 3. O que continua pendente

- **R06:** backup do volume do MongoDB. A validação do tipo foi feita nesta recuperação.
- **A5 (restante):** os ids de imagem enviados nos metadados não são conferidos (existência e
  dono), e uploads não usados não são apagados se a gravação do projeto falhar.
- **R14:** a proteção da `main` não pôde ser conferida, porque exige permissão de
  administrador. O ruleset da `entrega-*` já exige os 8 checks.

## 4. Como conferir

- Branch e PR desta recuperação: `recuperacao-entrega-6`.
- M-01: `python scripts/medir_ncloc.py a7d0228` e `python scripts/medir_ncloc.py 0ee474a`.
- Commits e PRs citados: `gh pr view <número>` ou o histórico do repositório.
