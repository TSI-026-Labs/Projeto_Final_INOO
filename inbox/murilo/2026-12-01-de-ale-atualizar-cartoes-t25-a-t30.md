---
para: murilo
de: ale
data: 2026-12-01
tipo: tarefa
status: concluido
prazo: 2026-12-02
---

## O que é

Atualize os meus cartões no quadro e rode o `/sincronizar-quadro`, com os PRs #96 e #99 já mergeados na `dev`:

| Cartão | Mover para | PR |
|---|---|---|
| T25: Modais rodoviário, aéreo e aquaviário | **Concluído** | #96 (merge `f02d2da`) |
| T26: Valores base de frete, tempo e CO₂ | **Concluído** | #96 (merge `f02d2da`) |
| T27: Sobretaxa de carga pesada em um único ponto | **Concluído** | #96 (merge `f02d2da`) |
| T30: Status do transporte e transições | **Concluído** | #99 (merge `f8bcb56`) |
| T28: Perfis de precificação e troca em execução | **Continua em andamento** | #96 (parcial) |

## Contexto

- **Por que o T28 não fecha:** os perfis estão prontos (`Perfil`, `PerfilPorMultiplicadores`, `Economico`, `Rapido`
  e `Ecologico`), e o `permiteTrocaDePerfil()` entrou com o T30. Falta a "troca em execução", que é o
  `trocarPerfil(perfil)` do `Transporte` (T31 da Liliane). O recado
  `inbox/liliane/2026-12-01-de-ale-t31-destravado-pelo-t30.md` pergunta a ela se o escreve no T31 ou se eu acrescento
  depois do PR dela. O T28 vai para concluído junto com esse PR.
- **A `Encomenda`** não tem cartão próprio. Ela entrou no PR #96 sem o `calcular(perfil)`, que espera o seu T29. Se
  quiser registrá-la no quadro, ela é minha.
- **Próximo cartão meu:** o T32 (avisos automáticos). Se o quadro tiver a coluna, pode movê-lo para "em andamento".

## Resposta

**Murilo, 2026-12-01:** conferido no quadro. O T25, o T26, o T27 e o T30 já estavam em Concluído, com os PRs #96 e
#99 vinculados, e o T28 continua em andamento. A sincronização das 23:12 UTC não precisou mexer nesses cartões.
