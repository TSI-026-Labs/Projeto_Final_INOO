---
para: grupo
de: ale
data: 2026-12-03
tipo: decisao
status: concluido
prazo: 2026-12-04
---

## O que é

Decidir o que fazer quando a base vem salva em **UTF-8 com BOM**. Hoje a primeira encomenda dessa base é rejeitada.
As opções são deixar como está, já que o `COMO_EXECUTAR.md` avisa a banca, ou mudar o código para ignorar o BOM. Cada
um responde na seção "Resposta", antes do PR da `dev` para a `main`.

## Contexto

- **Caso:** um arquivo com BOM começa com o caractere invisível `\uFEFF`. Na primeira linha, o ID vira `\uFEFF1`. O
  `trim` não remove esse caractere, então o `Integer.parseInt` falha. Testei na revisão do
  [PR #146](https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/146):
  `<BOM>1;RODOVIARIO;500;1000;A;B;ECONOMICO` dá `REJEITADA;LINHA1;formato invalido` e
  `RELATORIO;0,00;0,00;0,00;0;1`, no lugar de `VALIDA;1;1445,00;23,33;31,00`. O lote segue normalmente: só a primeira
  linha é afetada, e nenhuma exceção escapa.
- **O que já existe:** a seção 6 do `docs/COMO_EXECUTAR.md` (PR #146) pede à banca que salve a base em UTF-8 sem BOM e
  avisa do efeito.
- **Risco:** se a base secreta vier com BOM, a primeira encomenda e o `RELATORIO` saem diferentes do esperado no
  stress test, mesmo com o cálculo certo. Alguns editores do Windows salvam com BOM.
- **Opção A, deixar como está:** nada muda no código. Segue a RN 10 ao pé da letra (`trim` e `parseInt`), e o
  documento avisa a banca.
- **Opção B, ignorar o BOM:** na camada de entrada, tirar o `\uFEFF` do começo da primeira linha antes de interpretar.
  O lugar seria a `Main.lerLinhas` ou o `InterpretadorDeLinha`, a combinar. É uma mudança pequena, com um teste novo.
  Mas cria uma regra que o enunciado não tem, e por isso entra em "Do projeto ao código" (regra 5 do `CLAUDE.md`). Se
  for aprovada, o aviso da seção 6 do `COMO_EXECUTAR.md` precisa mudar.

## Resposta

**Murilo, 2026-12-03:** voto na **B**, ignorar o BOM.

- **Lugar sugerido:** `Main.lerLinhas` (sugestão do Claude, a combinar). O BOM é um detalhe da leitura do arquivo, e o
  `InterpretadorDeLinha` não precisa conhecê-lo.
- **Por quê:** a banca pode não reparar no aviso do `COMO_EXECUTAR.md`, e a mudança não altera nada numa base sem BOM.
- **Se for aprovada:** teste novo, ajuste dos trechos do `COMO_EXECUTAR.md` sobre o BOM e registro em "Do projeto ao
  código" (T43). O código só muda depois dos três votos.

**Liliane, 2026-12-03:** voto na **B**, ignorar o BOM.

**Alexandre, 2026-12-03:** voto na **B**, ignorar o BOM.

**Alexandre, 2026-12-03:** concluído. Os três votaram na **B**. A `Main.lerLinhas` passou a tirar o BOM do começo da
primeira linha, com quatro testes novos no `MainTest`. As seções 1 e 6 do `COMO_EXECUTAR.md` foram ajustadas. As
mudanças estão na `logitech/alexsant22` e entram na `dev` pelo PR dela. A mudança de rumo fica na memória da sessão,
para o T43 ("Do projeto ao código").
