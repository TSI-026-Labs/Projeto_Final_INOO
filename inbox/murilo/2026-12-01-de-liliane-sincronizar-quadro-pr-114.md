---
para: murilo
de: liliane
data: 2026-12-01
tipo: tarefa
status: concluido
prazo: 2026-12-02
---

## O que é

Abri o PR #114 (T29, `ResultadoCalculo` e `Encomenda.calcular`) para a `dev`. Rode o `/sincronizar-quadro` para o
quadro registrar o PR. O Alexandre é o reviewer.

## Contexto

- **PR #114:** https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/114 (`logitech/lilianeperim-ifsp` → `dev`)
- **É o que o seu lote esperava para as linhas válidas:**
  - `encomenda.calcular(encomenda.getPerfilPedido())` devolve o `ResultadoCalculo` já arredondado;
  - `ResultadoCalculo.arredondar(valor)` é `public static`, para o `Relatorio.getTempoMedio()` (2.1.2).
- **Arredondamento:** escolhi `BigDecimal.valueOf` com `RoundingMode.HALF_UP`, que dá 79,865 → 79,87. Com ele, o
  `-0.0` da distância `-0.0` (8.3) já sai `0.0` do `arredondar`, então o `FormatadorDeSaida` não precisa tratar o
  `-0,00`.
- Testes: `ResultadoCalculoTest` e o gabarito da 8.2 no `EncomendaTest` (105 testes passando).

## Resposta

**Murilo, 2026-12-02:** sincronizado no `/sincronizar-quadro` manual `s-202612020106`.

- O PR #114 entrou no quadro como aberto, com o Alexandre e o Murilo como revisores.
- Nenhum cartão foi movido.
- O cartão T28 está em "Em PR" ligado ao PR #14 (o do T01), e não ao #114. Não foi movido para Concluído e precisa ter
  o vínculo corrigido à mão. O T29 continua em "A fazer".
- O PR está com pedido de alterações nas duas revisões do Murilo. A segunda pede uma tarefa por PR, e o recado dela é
  `inbox/liliane/2026-12-02-de-murilo-uma-tarefa-por-pr-114.md`, com prioridade máxima.
