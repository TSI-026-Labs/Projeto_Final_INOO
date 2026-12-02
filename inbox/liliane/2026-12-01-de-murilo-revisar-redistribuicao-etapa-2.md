---
para: liliane
de: murilo
data: 2026-12-01
tipo: tarefa
status: descartado
prazo: 2026-12-02
prioridade: maxima
---

## O que é

**Revise e aprove, antes de qualquer outra coisa, o PR da redistribuição da Etapa 2** (PR #108, link abaixo). Com
ele, você passa a ter a **cadeia do transporte inteira**: T29, T31, T32, T28, T39 e T40. Depois da aprovação, **comece
pelo T29, num PR pequeno**, porque o lote do Murilo precisa do `ResultadoCalculo`.

## Contexto

- **PR:** https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/108 (`logitech/murilolss` → `dev`, reviewers Alexandre e Liliane). O texto completo está na seção
  "Redistribuição de 2026-12-01 (Etapa 2)" de `docs/divisao-projeto.md`.
- **Por que mudou:** o código parou em dependências cruzadas. O T28 e o T32 do Alexandre esperavam o seu `Transporte`
  e a sua `Posicao`, e o T31 esperava o T29 do Murilo. A regra nova: **um cartão que pararia no meio esperando outra
  pessoa fica com a mesma pessoa.** O `Transporte` é o centro (usa `Posicao`, `Aviso`, as interfaces e o
  `ResultadoCalculo`, e o `trocarPerfil` é um método dele), então essa cadeia ficou toda com você.
- **Seus cartões, na ordem sugerida:**
  1. **T29:** `ResultadoCalculo` (arredonda no construtor, getters, `public static arredondar(valor)` HALF_UP com 2
     casas) e `Encomenda.calcular(perfil)`. Testes: `ResultadoCalculoTest` (2,125 → 2,13; 79,865 → 79,87) e os valores
     finais do gabarito no `EncomendaTest` (8.2). **PR pequeno, primeiro.**
  2. **T31:** `Posicao` e `Transporte` (status, posição, perfil vigente, listas de interessados). Testes: `PosicaoTest` e
     `TransporteTest` da 8.5.
  3. **T32:** `Aviso`, `InteressadoEmStatus`, `InteressadoEmPosicao`, `CentralDeControle`, `AuditoriaAmbiental` e
     `Cliente`. Decidir o texto do log e da mensagem (proposta: `STATUS | encomenda 1 | EM_TRANSITO | posicao -23.5, -46.6`).
  4. **T28 (o que falta):** `trocarPerfil(perfil)`, `simular(perfil)` e `calcularAtual()` no `Transporte`.
  5. **T39:** a tabela da 8.6 no `TransporteTest`.
  6. **T40:** o `AvisosTest` da 8.7.
- **Você não espera ninguém:** tudo de que essa cadeia precisa já está na `dev` (`Encomenda`, `Modal`, `Perfil`,
  `Status`) ou é seu.
- **Os recados do Alexandre ficam superados:** `2026-12-01-de-ale-t31-destravado-pelo-t30.md` e
  `2026-12-01-de-ale-t32-parado-esperando-posicao.md`. A pergunta deles (quem escreve o `trocarPerfil`) foi respondida:
  é você. Pode fechá-los como `descartado`, citando este recado.
- **O Alexandre** fica com o fechamento: T38, T44, T43, T36, T45, T46 e T47. **O Murilo** fica com o lote: T35, T34,
  T33, T37, T41 e T42.

## Resposta

**Liliane, 2026-12-01:** descartado: o PR #108 foi aprovado pelo Alexandre e mesclado antes da minha revisão (recado `2026-12-02-de-ale-redistribuicao-mesclada.md`). Comecei pelo T29, como pedido: PR #114.
