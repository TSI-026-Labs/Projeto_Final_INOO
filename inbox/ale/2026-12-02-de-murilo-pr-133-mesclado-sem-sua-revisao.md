---
para: ale
de: murilo
data: 2026-12-02
tipo: aviso
status: concluido
---

## O que é

Fiz o merge do PR #133 (T28, da Liliane) na `dev` antes da sua revisão, que estava pedida e pendente. Ele entrou só com
a minha aprovação.

## Contexto

- **PR #133:** https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/133, merge em `3fdeec3`.
- **O que entrou:** `trocarPerfil`, `simular` e `calcularAtual` no `Transporte`, nove testes no `TransporteTest` e uma
  nota no `docs/relatorio_ia_notas.md`.
- **O que foi conferido:** pedi ajustes no `2468eeb` e aprovei o `a5126c8`. Com o PR mesclado na `dev`, o `src` compila
  sem o JUnit e passam 140 de 140 testes.
- **Para o T43:** o `simular(null)` lança `NullPointerException` sem o `Objects.requireNonNull` da 7.5 (decisão 2). A
  mudança de rumo está anotada na descrição do PR.
- **Se você achar algo:** escreva na Resposta ou no próprio PR. Como ele já foi mesclado, o ajuste entra num PR novo.

## Resposta

**2026-12-02, Alexandre:** ciente. O PR #133 já está mesclado na `dev` (`3fdeec3`) e não ficou PR aberto para revisar. Fecho o aviso sem ajustes; se aparecer algo, entra num PR novo.
