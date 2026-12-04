---
data: 2026-12-02
autor: Alexandre Santos
assunto: T38, testes de borda da validação
---

## Resumo
A `logitech/alexsant22` foi atualizada com a `dev` (`/atualizar-branch`, fast-forward até `1d4b4c3`, só uma memória
nova), e a inbox do Alexandre e a do grupo estavam sem pendentes. Depois foi feito o T38: as tabelas da seção 8.3 do
Documento de Projeto e os "Casos de borda do fluxo" da 6.1 foram conferidos, caso a caso, contra o
`InterpretadorDeLinhaTest` e o `FabricaDeCodigosTest`. Quase tudo já estava coberto pelo T23/T24 do Murilo.

Só o `InterpretadorDeLinhaTest` mudou:
- **Caso novo `idNaoInteiroSaiLinhaN`:** `x;RODOVIARIO;10;10;A;B;ECONOMICO` (6.1) dá `LINHA3;formato invalido`. Antes, o
  "x" só aparecia na linha com todos os problemas (`x;ZZZ;-1;-1;;;ECONOMICO`).
- **Mais valores da `Encomenda`:** no teste do `trim`, também peso, distância, modal (frete base 1700 do gabarito) e
  perfil (fator 0,85), sem `instanceof`; no da distância zero, também o peso 2000.
- **`confereRejeicao` sobrecarregada com o número físico:** os testes de `LINHA<n>` que já existiam (`x;ZZZ;...` e
  `abc`) passaram a usá-la e agora conferem também `ehValida()` e `ehEmBranco()`.

Os 141 testes passam. Commit `0ed0f89`, PR [#138](https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/138)
para a `dev`, com a Liliane e o Murilo como revisores. O recado para o Murilo sincronizar o quadro foi para a `dev`
(`ba60e42`, `inbox/murilo/2026-12-02-de-ale-sincronizar-quadro-pr-138.md`).

## Decisões tomadas
- **`FabricaDeCodigosTest` sem mudança:** todos os itens da 8.3 sobre a fábrica (seis códigos, vazio, minúsculas,
  desconhecidos, classe certa pelo cálculo e `IllegalArgumentException` no `criar*`) já estavam cobertos.
  Alternativa descartada: acrescentar casos fora da 8.3 (ex.: código com espaço), que não estão no Documento.
- **Escopo no nível do interpretador:** as linhas completas de saída da 8.3 e da 6.1 (`VALIDA;7;267,75;...`, a
  distância `-0.0` saindo `0,00`) ficam no T34 e no T41, como combinado no PR #108. Alternativa descartada: testar a
  saída formatada aqui, o que faria o T38 depender do T35 de novo.
- **Ajustar testes existentes do Murilo** (os dois de `LINHA<n>`) para passarem pela `confereRejeicao`, em vez de só
  acrescentar casos. Proposto pelo Claude e aceito pelo Alexandre ao pedir o commit. Alternativa descartada: deixar
  esses testes como estavam, sem conferir `ehValida()` e `ehEmBranco()`.

## Erros e rejeições da IA
Nenhum.

## Pendências
- **Revisão do PR #138** pela Liliane e pelo Murilo.
- **Murilo:** rodar `/sincronizar-quadro` para o PR #138 (recado na inbox dele).
- **T34/T41 (Murilo):** cobrir as linhas completas de saída da 8.3 e da 6.1, inclusive o `-0,00` que deve sair `0,00`.

## Próximos passos
- Acompanhar a revisão do PR #138 e fazer os ajustes pedidos.
- Seguir com os outros cartões do Alexandre: T44 (relatório de uso de IA) e T43 ("Do projeto ao código"), depois T36,
  T45, T46 e T47. Entrega da Etapa 2 em 04/12.
