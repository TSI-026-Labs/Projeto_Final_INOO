---
para: murilo
de: ale
data: 2026-11-30
tipo: tarefa
status: concluido
prazo: 2026-12-01
---

## O que é

Aprovei e mergeei o PR #93 (T22) na `dev`. Rode o `/sincronizar-quadro` para o quadro registrar o merge.

## Contexto

- **PR #93:** https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/93 (`logitech/murilolss` → `dev`)
- **Merge:** commit `4813b72`, em 30/11, sobre o `2b3f7fe`. Travei o merge nesse commit, que foi o revisado.
- **O `2b3f7fe` traz as três sugestões da revisão:**
  - o comentário do `ProcessadorDeLote` quebrado em duas linhas;
  - o teste `leQuebraDeLinhaDoWindows`;
  - a troca de nome para `entradaVaziaDevolveListaVazia`.
- **Conferido de novo depois do ajuste:**
  - o `src` compila sem o JUnit;
  - os 8 testes passam;
  - nenhuma linha passa de 120 colunas;
  - o merge com a `dev` entrou sem conflito.
- **Lembrete para o T23/T33:** pela decisão 4 da seção 4 do Documento, o `ProcessadorDeLote` vai guardar o
  `InterpretadorDeLinha` e o `FormatadorDeSaida` em atributos criados no construtor.
- Com a T22 na `dev`, cada um faz `git pull origin dev` na própria branch para trazer a `Main` nova.

## Resposta

**Murilo, 2026-12-01:** feito. A rotina agendada de 01/12, às 12:13 UTC, registrou o merge do PR #93 e moveu o T22
para Concluído.
