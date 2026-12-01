---
data: 2026-12-01
autor: Alexandre Santos
assunto: aprovação e merge do PR #102
---

## Resumo
Segunda revisão do PR #102 do Murilo (T23 e T24: `InterpretadorDeLinha`, `FabricaDeCodigos`, `LinhaInterpretada`,
`Rejeicao` e a validação da RN 6). A primeira revisão está em `memory/2026-12-01-revisao-do-pr-102.md`. O commit de
ajustes `9fe93cc` resolveu os pontos pedidos:

1. **Constante `SEPARADOR`:** saiu, e o passo 4 voltou a `linha.split(";", MANTER_CAMPOS_VAZIOS)`, como na 6.1 (a 4.2
   e a 7.12 descartam a constante). O erro do Claude do Murilo ficou registrado em `docs/relatorio_ia_notas.md`.
2. **`Objects.requireNonNull` na `LinhaInterpretada`:** fica.
3. **ID:** `ehInteiro` e `parseInt` rodam uma vez só (variáveis `idInteiro` e `id`).
4. **Teste novo:** `idComZerosOuSinalSaiComoInteiro` fixa que `007` e `+7` saem como `7`, na rejeição e na encomenda.

O PR foi conferido numa worktree temporária, juntado com a `dev` atual: o `src` compila sem o JUnit, 88 testes passam
(os 79 do PR e os da `dev`), nenhuma linha passa de 120 colunas, e não há recurso proibido no `controller` nem no
`model/lote`. O comentário anterior do Alexandre sobre conflito com a `dev` já não valia: o GitHub mostrava o PR
`MERGEABLE`/`CLEAN`, e da `dev` só faltava um recado da inbox (`7d80e75`).

O Alexandre aprovou o PR e o mesclou na `dev` (merge commit `b6059eb`). Depois deixou o recado
`inbox/murilo/2026-12-01-de-ale-sincronizar-quadro-pr-102.md` (commit `65f3707`, direto na `dev` pela exceção da
inbox) para o Murilo rodar o `/sincronizar-quadro`.

## Decisões tomadas
- **Manter o `Objects.requireNonNull` na `LinhaInterpretada` por enquanto.** O Murilo informou a decisão no PR, e o
  Alexandre aceitou ao aprovar. Por quê: protege os construtores contra `null` e já tem testes. Se o professor não
  aprovar o recurso (ainda não está nos slides), ele sai junto com os testes `encomendaNulaLancaExcecao` e
  `rejeicaoNulaLancaExcecao`. Alternativa descartada: tirar agora, antes da resposta do professor.
- **Merge com merge commit** (`gh pr merge --merge`), como nos PRs anteriores (#96, #99). Alternativa descartada: squash,
  que perderia os commits separados da implementação e dos ajustes da revisão. A branch `logitech/murilolss` não foi
  apagada, porque é a branch de trabalho do Murilo.
- **O checklist do `/salvar-memoria` desmarcado não impediu o merge:** o Murilo roda no fim da sessão dele.

## Erros e rejeições da IA
Nenhum.

## Pendências
- **Murilo:** rodar o `/sincronizar-quadro` (recado na inbox) e o `/salvar-memoria` da sessão do PR #102.
- **Professor:** resposta sobre o `Objects.requireNonNull` (e as outras dúvidas em aberto: `final` em método e
  `BigDecimal`).
- **T43 ("Do projeto ao código"):** os itens anotados no PR #102: os privados `ehInteiro`, `ehNumeroFinito` e
  `rejeitar`, as constantes de motivo e de posição dos campos, a constante `NAO_ENCONTRADO` da fábrica e o `007`/`+7`
  saindo como `7`.

## Próximos passos
- Alexandre: `git pull origin dev` na `logitech/alexsant22` para trazer o código do PR #102.
- Alexandre: seguir para o próximo cartão, o T32 (avisos automáticos), como dizia o recado
  `inbox/murilo/2026-12-01-de-ale-atualizar-cartoes-t25-a-t30.md`.
- O `ProcessadorDeLote` continua como eco: o laço da 6.1, que usa o `InterpretadorDeLinha`, é o T33.
