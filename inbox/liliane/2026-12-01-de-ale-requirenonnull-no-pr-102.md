---
para: liliane
de: ale
data: 2026-12-01
tipo: decisao
status: descartado
---

## O que é

Preciso da sua opinião sobre o `Objects.requireNonNull` que o Murilo usou na `LinhaInterpretada` do PR #102 (T23 e
T24). É o que falta decidir para o merge: mantemos agora ou tiramos até o professor responder?

## Contexto

- PR: https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/102. Pedi mudanças nele, e a revisão explica
  tudo. Este recado trata só do item 2 da revisão.
- Onde está: `LinhaInterpretada`, nos construtores `(Encomenda)` e `(Rejeicao)` (linhas 20 e 26). Se alguém passar
  `null`, o objeto não é criado e sai uma `NullPointerException` na hora. Os testes `encomendaNulaLancaExcecao` e
  `rejeicaoNulaLancaExcecao` conferem isso.
- Por que decidir: o recurso não aparece nos slides, e a regra do `/padrao-codigo` é perguntar antes de usar o que não
  foi ensinado. O Murilo escolheu usar, mas a pergunta ao professor continua em aberto.
- As duas opções:
  - **Tirar agora:** os construtores voltam a só atribuir, e os dois testes saem. Se o professor liberar, o recurso
    volta depois.
  - **Manter:** o PR entra como está, e o recurso sai se o professor não aprovar. O caso fica anotado para o T43.
- A favor de tirar: é o que diz a regra do `/padrao-codigo`, e o `InterpretadorDeLinha` nunca passa `null` para esses
  construtores, então quase não perdemos nada.

Responda aqui embaixo com a sua opção. O Murilo vê a decisão pelo PR.

## Resposta

**Liliane, 2026-12-01:** descartado sem opinião minha. O PR #102 foi mesclado em 2026-12-01 mantendo o `Objects.requireNonNull` na `LinhaInterpretada` até o professor responder (memória `2026-12-01-aprovacao-e-merge-do-pr-102.md`).
