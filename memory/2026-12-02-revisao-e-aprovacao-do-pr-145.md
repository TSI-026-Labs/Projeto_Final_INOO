---
data: 2026-12-02
autor: Alexandre Santos
assunto: revisão e aprovação do PR #145
---

## Resumo

Continuação da sessão registrada em `memory/2026-12-02-revisao-e-aprovacao-do-pr-144.md`. O Alexandre atualizou a
`logitech/alexsant22` com a `dev` (fast-forward até `454fee1`), que trouxe o merge do PR #144 (T37, gabarito das três
encomendas no `RelatorioTest`) e a memória do Murilo sobre o T41 (`memory/2026-12-02-t41-stress-test-e-pr-145.md`).

Em seguida revisou e aprovou no GitHub o [PR #145](https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/145)
do Murilo ("T41: testes da 8.4 e lote com entrada e saída esperada", `logitech/murilolss` → `dev`). O PR não mexe no
`LogiTech/src`. Ele traz:

- três testes novos no `ProcessadorDeLoteTest` (`linhasEmBrancoContamNoNumeroDaLinha`,
  `loteSoComInvalidasDeTodosOsMotivos`, `distanciaGrandeSaiSemSeparadorDeMilhar`), da tabela da 8.4;
- o nível do lote da 8.1: `LogiTech/lote/entrada.txt` (51 linhas: 16 válidas, 32 rejeitadas, 3 em branco) e
  `LogiTech/lote/saida_esperada.txt`, para comparar com `fc`/`diff` a saída de
  `java -cp out br.edu.ifsp.logitech.Main < lote/entrada.txt`;
- `LogiTech/lote/*.txt text` no `.gitattributes`.

O que a revisão conferiu:

- **Rejeitadas:** motivo de cada uma pela RN 6 (ordem da validação) e pelas regras de leitura da RN 10, cobrindo as
  tabelas da 8.3 (um caso por motivo, ordem, bordas de formato e de valor). O `LINHA<n>` conta as linhas em branco
  7, 8 e 41 (RN 11).
- **Válidas:** as 10 fora do gabarito foram recalculadas à mão pelas RN 3 e RN 4, sem usar o código do grupo (aéreo de
  5000 kg = 11191,95 / 7,52 / 30,10; distância `-0.0` = 3,40 / 2,50 / 0,00; `1e3`, `10d`/`10f`, `0x1p3`, `trim`,
  origem igual ao destino e as três de 1.000.000 km).
- **Relatório:** 4226144,34 / 4443,26 / 2546549,51 / 16 / 32, com a média 71092,09 / 16 = 4443,2556.
- **Execução** numa cópia da branch do PR: o `src` compila sem o JUnit, os 162 testes passam (159 + 3), a saída da
  `Main` é idêntica byte a byte à esperada (CRLF nas duas, `fc` sem diferença) e a entrada vazia dá só
  `RELATORIO;0,00;0,00;0,00;0;0`.

## Decisões tomadas

- **Aprovar o PR #145 sem pedir mudança.** Por quê: os valores esperados conferem com a RN e com as seções 8.3 e 8.4
  do Documento de Projeto, e o lote passa pela `Main` com o `<`, que é como a banca roda. Alternativa descartada: pedir
  um teste JUnit próprio para o caso `5;AEREO` da 8.4. Não é necessário: a linha 10 do lote (`10;AEREO` →
  `REJEITADA;10;formato invalido`) já cobre o caso.
- **`.gitattributes` com `text` aceito como está.** Com o atributo `text`, o checkout usa o fim de linha do sistema
  (CRLF no Windows, LF no Linux), igual ao `println`, e o `fc` e o `diff` funcionam nos dois. Alternativa descartada:
  fixar `eol=crlf` ou `eol=lf`, que quebraria a comparação num dos sistemas.

## Erros e rejeições da IA

Nenhum.

## Pendências

- **PR #145:** aprovado e aberto, esperando o merge. Depois do merge, o Murilo roda `/sincronizar-quadro` (o PR é dele,
  então não houve recado na inbox).
- **Recado do `Infinity`** (`inbox/grupo/2026-12-02-de-murilo-distancia-enorme-infinity.md`): falta a resposta da
  Liliane até 03/12. O teste da distância `1.7e308` ficou fora do #145 até essa resposta.
- **Pasta `LogiTech/lote/`:** não está no Documento de Projeto; o Murilo anotou para "Do projeto ao código" (T43).

## Próximos passos

- Depois do merge do #145, rodar `/atualizar-branch` para trazer o T41 para a `logitech/alexsant22`.
- Acompanhar a resposta da Liliane sobre o `Infinity` e revisar o teste dele, se entrar num PR novo.
