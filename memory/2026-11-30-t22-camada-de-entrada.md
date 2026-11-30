---
data: 2026-11-30
autor: Murilo Leandro
assunto: T22, camada de entrada (Main lê o System.in)
---

## Resumo

O Murilo fez a T22: a `Main` passou a ler o `System.in`, seguindo o passo 1 da 6.1 e a 2.2.6 do Documento.

- **Inbox no início:** nada pendente em `inbox/murilo/`. Em `inbox/grupo/`, só a revisão cruzada da Etapa 1, que
  aguarda a Liliane.
- **Plano:** feito em modo de planejamento. Como o `ProcessadorDeLote` ainda não existia, foi preciso decidir o que a
  `Main` faria com a lista (ver "Decisões").
- **Código (skill `/padrao-codigo` carregada antes):**
  - `Main` (`br.edu.ifsp.logitech`): `public static List<String> lerLinhas(Scanner entrada)` lê com
    `hasNextLine`/`nextLine` e guarda cada linha como veio, inclusive as em branco, que contam na numeração
    `LINHA<n>` (RN 11). O `trim` fica para o `InterpretadorDeLinha`. O `main` cria o `Scanner` sobre o `System.in`,
    chama `new ProcessadorDeLote().processar(linhas)` e imprime cada linha devolvida.
  - `controller/ProcessadorDeLote`: esqueleto. O `processar(linhas)` devolve `new ArrayList<>(linhas)` (eco), com um
    comentário dizendo que o T23/T33 troca pelo laço da 6.1.
  - `test/.../testes/MainTest`: 7 testes da leitura (ordem, linhas em branco e só com espaços, sem `trim`, entrada
    vazia, última linha sem `\n`, `\n` final sem linha extra, acentos).
  - Saíram os `.gitkeep` de `controller` e de `testes`.
- **Conferência:**
  - Terminal, com os 3 comandos da skill: 7 testes passaram.
  - `executar.cmd` com arquivo UTF-8 sem BOM de 3 linhas (uma em branco, com acentos): eco correto, exit 0.
  - Arquivo vazio pelo `cmd /c java ... < vazio.txt`: nenhuma saída, exit 0.
  - VS Code: testes verdes, depois da correção descrita em "Erros".
  - Botão "Run Code": o Murilo testou pelo teclado (Ctrl+Z e Enter). Isso fecha a pendência que vinha da T21.
- **Acentos na saída:** a leitura entende o "ã" (UTF-8, `stdin.encoding = UTF-8`). Com a saída redirecionada, o Java
  escreve em Cp1252 (`stdout.encoding = Cp1252`), então o arquivo de saída não fica idêntico ao de entrada. Isso não
  afeta o lote, porque a saída da RN 11 não tem acentos (7.13 do Documento).
- **Git:**
  - Commits `ed2b0ae` (código da T22) e `fb874f8` (nota no relatório de IA) na `logitech/murilolss`.
  - **PR #93** para a `dev`, com o Alexandre de reviewer:
    https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/93
  - Sem recado na inbox, porque o autor do PR é o Murilo.
- **`/sincronizar-quadro`:** gravou o PR #93 (aberto) e o registro `s-202611302346`, e apagou a sincronização mais
  antiga (`s-202611260013`) para manter as 30 mais recentes. O cartão T22 está em "A fazer", então não foi ligado ao PR.

## Decisões tomadas

- **`ProcessadorDeLote` criado já na T22, como esqueleto que devolve as linhas (eco).**
  - **Por quê:** a `Main` fica na forma final do Documento (lê, chama o processador e imprime) e não precisa mudar de
    novo. O T23/T33 só preenche o `processar`.
  - **Alternativa descartada:** um eco provisório dentro da própria `Main`, sem classe nova. O T33 teria que alterar a
    `Main` depois.
- **A leitura fica em `public static List<String> lerLinhas(Scanner)`, na `Main`.**
  - **Por quê:** o JUnit testa a leitura com `new Scanner("...")`, sem trocar o `System.in`.
  - **Alternativa descartada:** deixar só o `main` e testar com `System.setIn`/`System.setOut`. A `Main` ficaria
    idêntica ao catálogo, mas o teste seria mais difícil de explicar na defesa.
  - **Para o "Do projeto ao código" (T43):** o catálogo 2.2.6 lista só o `main(String[] args)` na `Main`.
- **Sem tratamento de BOM na leitura.** A 7.13 do Documento já decide que o `entrada.txt` é salvo sem BOM e que o lote
  não roda com o `Get-Content`.
- **Sem teste do eco do `ProcessadorDeLote`,** porque ele é provisório. Os testes dele vêm no T23/T33.

## Erros e rejeições da IA

- **Erro (processo): pasta `out/vscode` apagada.**
  - **O que aconteceu:** para rodar os testes pelo terminal, o Claude apagou a pasta `LogiTech/out` inteira, sem lembrar
    que a `LogiTech/out/vscode` é a saída do compilador do VS Code (`java.project.outputPath`).
  - **Como foi percebido:** o `Main.class` sumiu, a compilação incremental do VS Code não percebeu e recompilou só o
    `MainTest`. O "Run Test" falhou com "Unresolved compilation problem: Main cannot be resolved", embora o terminal
    compilasse. O Murilo mostrou o erro duas vezes. Na primeira, o Claude atribuiu o problema a uma execução antiga, sem
    investigar.
  - **Correção:** ao listar a `out`, o Claude achou só o `MainTest.class` em `out/vscode`. O "Java: Force Java
    Compilation → Full" resolveu.
  - **Regra daqui em diante:** apagar só o que o próprio comando gera.
  - **Registro:** a linha deste caso está no `docs/relatorio_ia_notas.md` do PR #93 (commit `fb874f8`).
- **Erro (processo): leitura errada do `git rev-list`.**
  - **O que aconteceu:** na primeira resposta, o Claude disse que a branch estava 4 commits atrás da `dev`. O
    `--left-right --count` mostrava o contrário: 4 commits a mais (merges) e 0 a menos.
  - **Como foi percebido:** o próprio Claude percebeu na mesma resposta e corrigiu antes de qualquer ação.
- **Erro (processo): ordem dos revisores no `/sincronizar-quadro`.**
  - **O que aconteceu:** o script de comparação tratava `revisoresPedidos` como lista ordenada. Por isso marcou os
    PRs #9, #10, #16, #85 e #87 como alterados, quando só a ordem dos nomes tinha mudado.
  - **Como foi percebido:** o Claude conferiu as diferenças antes de gravar.
  - **Correção:** gravou só o PR #93, o único novo.

Nenhuma rejeição nesta sessão: o Murilo aceitou as duas recomendações do plano.

## Pendências

- **Alexandre:** revisar o PR #93.
- **Murilo:** mover o cartão T22 para "Em PR" no quadro. A próxima sincronização liga o cartão ao #93, que é o único
  PR aberto dele.
- **T43 ("Do projeto ao código"):**
  - o `lerLinhas(Scanner)` na `Main`;
  - o `ProcessadorDeLote` nascido na T22 como esqueleto;
  - a pasta de testes `LogiTech/test/br/edu/ifsp/logitech/testes`, que já estava pendente.
- **T41/T42:** saber que a saída redirecionada sai em Cp1252. Não afeta o gabarito, porque a saída não tem acentos.
- **Liliane:** responder a revisão cruzada da Etapa 1 (`inbox/grupo/2026-11-27-de-murilo-revisao-cruzada-etapa-1.md`).
- **Ainda em aberto com o professor:** `final` no método da fórmula de `Modal` (2.1.1) e `BigDecimal` com
  `RoundingMode.HALF_UP` (2.1.2).

## Próximos passos

- Depois do merge do #93, rodar o `/sincronizar-quadro` para mover a T22 para "Concluído".
- **T23 (Murilo):** `InterpretadorDeLinha`, `LinhaInterpretada`, `FabricaDeCodigos`, `CodigoDeModal` e `CodigoDePerfil`
  no `controller`, pela 6.1 e pela 2.2.6.
  - Depende de `Modal` e `Perfil` (cartões do Alexandre, T25 em diante). Combinar a ordem com ele pela inbox.
- Se o VS Code voltar a mostrar "Unresolved compilation problem" com o terminal compilando: "Java: Force Java
  Compilation → Full".
