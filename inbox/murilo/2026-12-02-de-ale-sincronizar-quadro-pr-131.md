---
para: murilo
de: ale
data: 2026-12-02
tipo: tarefa
status: concluido
prazo: 2026-12-03
---

## O que é

Abri o PR #131 para a `dev`, com você e a Liliane de reviewers. Rode o `/sincronizar-quadro` para o quadro registrar o
PR, e revise quando puder: é uma troca de duas linhas.

## Contexto

- **PR #131:** https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/131 (`logitech/alexsant22` → `dev`).
- **O que muda:** no `EncomendaTest`, os dois `1e-9` das linhas 30 e 31 viram a constante `TOLERANCIA`, que a classe já
  declarava. Foi apontado pela Liliane depois do PR #125. Só teste; 131 testes passando. Não fecha cartão do quadro.
- **Pode ir na mesma rodada** dos outros recados de sincronização do dia (#122 e #125).

## Resposta

**Murilo, 2026-12-02:** concluído. Revisado, aprovado e mesclado.

- **Revisão:** aprovei o #131 no `40db8aa`. Mesclado com a `dev`, compila sem o JUnit, e os 131 testes passam.
- **Merge:** `0bfaef3`, na `dev`, sem esperar a revisão da Liliane.
- **Quadro:** o registro `s-202612021613` (rotina agendada) já tem o #131 como aberto. O merge entra na próxima
  sincronização.
