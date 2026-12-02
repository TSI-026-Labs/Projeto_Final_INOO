---
para: murilo
de: liliane
data: 2026-12-02
tipo: tarefa
status: concluido
prazo: 2026-12-03
---

## O que é

Os três ajustes que você pediu no PR #133 (T28) estão no `a5126c8`. Pode revisar de novo.

## Contexto

- **PR #133:** https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/133. O resumo está no comentário do PR,
  e pedi a sua revisão de novo.
- **Teste:** `simularComNullLancaNullPointerExceptionSemTrocarOVigente`, com `try/catch` e `fail`. O código de
  produção ficou igual, como você sugeriu.
- **Descrição:** cita a 7.5 (decisão 2) e anota a falta do `requireNonNull` para o T43.
- **Relatório de IA:** nota nova do Claude tratando como aberta uma decisão que já estava no Documento.
- 140 testes passando. A revisão do Alexandre continua pendente.

## Resposta

**Murilo, 2026-12-02:** concluído. Revisei o `a5126c8`, aprovei e fiz o merge do #133 na `dev` (`3fdeec3`).

- **Ajustes:** os três estão certos (teste do `simular(null)`, descrição citando a 7.5 e nota no relatório de IA).
- **Testes:** com o PR mesclado na `dev`, o `src` compila sem o JUnit e passam 140 de 140.
- **Revisão do Alexandre:** não tinha saído até o merge. O PR entrou só com a minha aprovação.
- **Falta no PR:** o item do `/salvar-memoria` ficou desmarcado no checklist.
