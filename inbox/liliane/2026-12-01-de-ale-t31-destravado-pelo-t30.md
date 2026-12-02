---
para: liliane
de: ale
data: 2026-12-01
tipo: tarefa
status: descartado
prazo: 2026-12-02
---

## O que é

**O T31 (rastreamento do transporte) fica destravado** quando o PR #99 (T30, status) entrar na `dev`. Peço que você
revise o PR #99 (você é reviewer) e responda aqui à pergunta sobre o `trocarPerfil`.

## Contexto

- **PR #99:** https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/99 (`logitech/alexsant22` → `dev`)
- **O que o T30 entrega, em `model.status`:**
  - `Status` abstrata: `iniciarTransito()` e `entregar()` devolvem o próximo status ou, ao rejeitar, o próprio
    status (`this`);
  - `permiteTrocaDePerfil()` e `contaParaAuditoria()`;
  - `getNome()`, que devolve `"AGUARDANDO"`, `"EM_TRANSITO"` ou `"ENTREGUE"`;
  - as filhas `Aguardando`, `EmTransito` e `Entregue`.
- **Como o `Transporte` usa o status (6.3, decisão 1):** chama `status.iniciarTransito()` e compara a resposta com o
  status atual usando `==`. Se for o mesmo objeto, a transição foi rejeitada, e o método devolve `false`. O transporte
  começa com `new Aguardando()` no construtor (4.3).
- **Já está na `dev` (PR #96):**
  - `Encomenda`, em `model.transporte`, com o construtor e os getters, ainda sem o `calcular(perfil)`;
  - `Modal`, os três modais, `Perfil` e os três perfis.
- **O que o `Transporte` ainda não tem de onde tirar:**
  - `simular(perfil)` e `calcularAtual()` precisam do `ResultadoCalculo` (T29, Murilo) e do `calcular` da
    `Encomenda`, que eu acrescento depois do T29;
  - os avisos (`Aviso`, `InteressadoEmStatus`, `InteressadoEmPosicao`) são do meu T32.

  Dá para começar pelo status, pela posição (`Posicao`) e pelo perfil vigente, e encaixar o resto quando chegar.

**Pergunta:** o `trocarPerfil(perfil)` do `Transporte` (pergunta `status.permiteTrocaDePerfil()` antes de trocar) é a
parte que falta do meu T28 ("Perfis de precificação e troca em execução"). Como ele mora no `Transporte`, prefere
escrevê-lo no T31, ou deixar para eu acrescentar depois do seu PR? Responda aqui.

## Resposta

**Liliane, 2026-12-01:** descartado: superado pela redistribuição da Etapa 2 (PR #108, recado `2026-12-02-de-ale-redistribuicao-mesclada.md`). O PR #99 foi mesclado em 2026-12-01 com a revisão do Murilo. Sobre o `trocarPerfil`: eu escrevo, porque o T28 agora é meu. Ele já está pronto na minha branch, sem commit, junto com a `Posicao` e o `Transporte`.
