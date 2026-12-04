---
data: 2026-12-03
autor: Alexandre Santos
assunto: revisão do PR #146 e recado do BOM
---

## Resumo

Continuação de `memory/2026-12-02-revisao-e-aprovacao-do-pr-145.md`. O Alexandre deu push da `logitech/alexsant22`
(só commits vindos da `dev`, sem PR) e a atualizou de novo com a `dev` (fast-forward até `bacc60c`). Chegaram o merge
do PR #145 (T41: `LogiTech/lote/entrada.txt`, `saida_esperada.txt`, 3 testes no `ProcessadorDeLoteTest` e a linha do
`.gitattributes`) e a memória do Murilo sobre o T42 (`memory/2026-12-03-t42-como-executar-e-pr-146.md`).

Depois revisou e aprovou no GitHub o [PR #146](https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/146) do
Murilo ("T42: COMO_EXECUTAR.md", `logitech/murilolss` → `dev`), que só cria o `docs/COMO_EXECUTAR.md`, sem código
Java. Na revisão, os comandos do documento foram rodados como estão escritos, num clone limpo da branch, numa pasta com
espaço no nome:

- seção 1 (compilar com `javac -encoding UTF-8 -sourcepath src -d out src\...\Main.java` e executar com
  `java -cp out br.edu.ifsp.logitech.Main < lote\entrada.txt`) pelo `cmd /c` e o `executar.cmd`: `fc` sem diferença;
- seção 2 (Linux/macOS) pelo Git Bash: `diff` sem saída;
- seção 5 (testes com `-sourcepath src` e o JAR do JUnit) pelo PowerShell, pelo `cmd` e pelo Git Bash: 162 testes,
  `0 tests failed`;
- entrada com BOM: a primeira linha sai `REJEITADA;LINHA1;formato invalido`, como a seção 6 avisa.

O documento atende ao item 1 das especificações técnicas (versão do JDK, classe principal e comandos exatos), e o
`modais.txt` na raiz de `LogiTech/` segue o cenário 7.6 do Documento de Projeto.

Na revisão apareceu um risco fora do PR: se a base secreta vier em UTF-8 com BOM, o `\uFEFF` fica no ID da primeira
linha, o `trim` não o remove, o `Integer.parseInt` falha e a primeira encomenda é rejeitada. A pedido do Alexandre, foi
aberto o recado `inbox/grupo/2026-12-03-de-ale-bom-na-primeira-linha-do-lote.md` (commit `d294b55`, direto na `dev`)
para o grupo decidir.

## Decisões tomadas

- **Aprovar o PR #146 sem pedir mudança.** Por quê: todos os comandos funcionam como escritos no `cmd`, no PowerShell e
  no Git Bash, e o documento já avisa a banca sobre o BOM e o `Get-Content`. Alternativa descartada: segurar o PR até
  o grupo decidir o BOM. O documento está certo para o código atual; se a opção B for aprovada, só a seção 6 muda.
- **Levar o BOM ao grupo em vez de propor código direto.** Por quê: ignorar o BOM cria uma regra que a RN 10 não tem
  e precisa entrar em "Do projeto ao código" (regra 5 do `CLAUDE.md`), então é decisão dos três. O recado traz a
  opção A (deixar como está, com o aviso do `COMO_EXECUTAR.md`) e a opção B (tirar o `\uFEFF` do começo da primeira
  linha na `Main.lerLinhas` ou no `InterpretadorDeLinha`, com um teste novo). O Alexandre ainda não votou.

## Erros e rejeições da IA

Nenhum.

## Pendências

- **PR #146:** aprovado e aberto, esperando o merge. Depois do merge, o Murilo roda `/sincronizar-quadro`.
- **Recado do BOM** (`inbox/grupo/2026-12-03-de-ale-bom-na-primeira-linha-do-lote.md`): falta a resposta dos três,
  inclusive o voto do Alexandre, até 04/12, antes do PR da `dev` para a `main`.
- **Recado do `Infinity`** (`inbox/grupo/2026-12-02-de-murilo-distancia-enorme-infinity.md`): falta a resposta da
  Liliane; o prazo era 03/12.
- **Linux e macOS** continuam sem teste real dos comandos do `COMO_EXECUTAR.md` (só Git Bash no Windows).

## Próximos passos

- Responder o recado do BOM com o voto do Alexandre.
- Depois do merge do #146, rodar `/atualizar-branch` e conferir se há PR novo para revisar.
