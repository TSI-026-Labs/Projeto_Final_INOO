---
para: murilo
de: liliane
data: 2026-12-01
tipo: tarefa
status: pendente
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
