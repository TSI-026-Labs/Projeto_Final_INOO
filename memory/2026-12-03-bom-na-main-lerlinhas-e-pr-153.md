---
data: 2026-12-03
autor: Alexandre Santos
assunto: BOM na Main.lerLinhas e PR #153
---

## Resumo

O Alexandre atualizou a `logitech/alexsant22` com a `dev` (fast-forward até `aa5cc8d`) e conferiu a inbox. Não havia
recado pendente em `inbox/ale/`. Em `inbox/grupo/` havia dois:

- **Infinity:** os três já tinham votado. Falta o Murilo marcar como concluído.
- **BOM:** faltava o voto do próprio Alexandre.

Ele votou na **B** (ignorar o BOM), e o voto foi direto para a `dev` (commit `c21b17a`, exceção da inbox). Com os três
votos na B, o código foi alterado:

- **`Main.lerLinhas`:** tira o BOM (U+FEFF) do começo da primeira linha. Usa a constante
  `private static final String BOM = "\uFEFF"`, com `startsWith` e `substring`. As outras linhas continuam guardadas
  como vieram.
- **`MainTest`:** 4 testes novos.
  - `tiraBomDaPrimeiraLinha`
  - `primeiraLinhaSoComBomViraLinhaEmBranco`: a linha continua contando como LINHA1.
  - `naoMexeEmBomForaDaPrimeiraLinha`
  - `baseComBomTemPrimeiraEncomendaValida`: passa pelo `ProcessadorDeLote` e confere
    `VALIDA;1;1445,00;23,33;31,00` e `RELATORIO;1445,00;23,33;31,00;1;0`.
- **Conferência:**
  - 166 testes passando.
  - O `lote/entrada.txt` sai idêntico à `lote/saida_esperada.txt`.
  - Um arquivo real salvo com BOM (bytes `EF BB BF`, CRLF) tem as duas encomendas válidas.
- **`docs/COMO_EXECUTAR.md`:**
  - **Seção 1:** o `Get-Content` continua desaconselhado, mas por outro motivo. Testado no PowerShell 5.1 com o lote de
    exemplo, todos os resultados saem certos. A única diferença no `fc` é o BOM que o `>` do PowerShell grava na saída.
  - **Seção 6:** a base pode estar em UTF-8 com ou sem BOM.
- **Recado do BOM:** passou a `concluido`, com uma resposta de fechamento. Vai junto no PR, para só fechar quando o
  código entrar.

Tudo foi no commit `90c9af2` e no
[PR #153](https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/153) ("Main.lerLinhas ignora o BOM no início
da base", `logitech/alexsant22` → `dev`), com reviewers `lilianeperim-ifsp` e `murilolss`. O recado
`inbox/murilo/2026-12-03-de-ale-sincronizar-quadro-pr-153.md` foi para a `dev` (commit `6cba816`).

## Decisões tomadas

- **BOM ignorado na `Main.lerLinhas` (opção B do recado, votos dos três).**
  - **Por quê:** a banca pode não reparar no aviso do `COMO_EXECUTAR.md`, e a mudança não altera nada numa base sem
    BOM. A leitura do arquivo é o lugar do detalhe de codificação, e o `InterpretadorDeLinha` não precisa conhecê-lo.
  - **Alternativas descartadas:**
    - Opção A, deixar como está e só avisar no `COMO_EXECUTAR.md`. Seguia a RN 10 ao pé da letra, mas uma base secreta
      com BOM faria a primeira encomenda e o `RELATORIO` saírem errados no stress test.
    - Tirar o BOM no `InterpretadorDeLinha`, que passaria a lidar com um detalhe da leitura do arquivo.
- **Só a primeira linha.** Um U+FEFF no meio do arquivo não é BOM e fica como veio (teste
  `naoMexeEmBomForaDaPrimeiraLinha`). Alternativa descartada: tirar o U+FEFF de todas as linhas, o que criaria uma regra
  maior que o caso decidido.
- **Constante `private`.** Os testes usam o literal `"\uFEFF"`, para conferir o comportamento sem depender da
  constante. Alternativa descartada: `public static final`, que exporia na `Main` um detalhe que ninguém mais usa.
- **Recado do BOM fechado no próprio PR (opção B do Alexandre),** e não direto na `dev`. Assim ele só fecha quando o
  código entra.
- **Mudança de rumo para o T43 ("Do projeto ao código").** A nota "Como rodar o lote no Windows (teste de
  2026-11-27)", no fim da seção 7 do Documento de Projeto, diz que uma base com BOM tem a primeira linha rejeitada por
  `formato invalido` (itens 1 e 3). Com o PR #153, a `Main.lerLinhas` passa a tirar o BOM, e a primeira linha é
  aceita. É uma regra de leitura que o enunciado não tem (RN 10 fala só em `trim` e `parseInt`). O Documento não foi
  editado: a mudança fica para o T43.

## Erros e rejeições da IA

- **Erro (processo), repetição do caso registrado pela Liliane no mesmo dia.** Para compilar e rodar os testes pelo
  terminal, o Claude rodou `rm -rf out out-test` na pasta `LogiTech` e, depois do teste com o PowerShell,
  `Remove-Item -Recurse -Force out`. A `LogiTech/out/vscode` é a saída do compilador do VS Code
  (`java.project.outputPath` no `.vscode/settings.json`) e foi apagada junto. O próprio Claude percebeu ao abrir o
  `docs/relatorio_ia_notas.md` para esta memória e ler a linha da Liliane. Ao conferir, a `LogiTech/out` não existia
  mais. **Correção:** rodar "Java: Rebuild Projects" no VS Code para recriar a `out/vscode`. Compilar pelo terminal só
  em `out-terminal` e `out-test`, e nunca apagar a `out`. Reforça a proposta da Liliane de pôr esse comando na
  `/padrao-codigo`.
- **Erro (processo).** Depois de dizer que o recado do BOM seria fechado "depois do merge", o Claude tentou enviar o
  fechamento direto para a `dev`, antes de haver PR. O modo automático do Claude Code bloqueou o push. O Claude voltou
  para a branch sem commitar e deu duas opções ao Alexandre, que escolheu levar o fechamento junto no PR #153.

## Pendências

- **Revisão do PR #153** pela Liliane e pelo Murilo.
- **`startsWith` e `substring`:** o grupo decide se aceita esses métodos de `String`, que não aparecem nos slides. O
  código já usa `trim` e `split`, que também não aparecem.
- **Recado do Infinity:** os três votaram em "imprimir como está", e falta o Murilo marcar como concluído.
- **T43:** incluir a mudança de rumo do BOM.

## Próximos passos

- **Alexandre:** rodar "Java: Rebuild Projects" no VS Code e acompanhar a revisão do PR #153.
- **Depois do merge:** avisar o Murilo para rodar o `/sincronizar-quadro`.
- **Depois:** abrir o PR da `dev` para a `main`, já que o recado do BOM pedia a decisão antes dele.
