---
data: 2026-11-30
autor: Murilo Leandro
assunto: T21 — configuração do projeto (Main clássica, pacotes MVC, JUnit 5, IntelliJ e VS Code)
---

## Resumo
O Murilo começou a Etapa 2 pela T21, que é a raiz de todo o código. O Claude planejou em modo de plano e depois
executou.

**O que foi feito:**
- **`Main` clássica:** a `LogiTech/src/Main.java` do template do IntelliJ saiu e entrou a
  `LogiTech/src/br/edu/ifsp/logitech/Main.java`, com `public class Main` e `public static void main(String[] args)`. O
  corpo está vazio, porque ler o `System.in` é o T22.
- **Pastas dos pacotes MVC:** as da skill `/padrao-codigo` e a `LogiTech/test/br/edu/ifsp/logitech/testes`, todas com
  `.gitkeep`.
- **JUnit 5:** `LogiTech/lib/junit-platform-console-standalone-1.14.5.jar`, com o SHA-1 conferido com o do Maven Central.
- **IntelliJ:** o `LogiTech.iml` ganhou a pasta `test` como pasta de testes e o JAR com `scope="TEST"`.
- **VS Code:** `.vscode/settings.json` na raiz, com `src`, `test` e o JAR no projeto Java.
- **`LogiTech/executar.cmd`:** compila e roda a `Main` com pacote e aceita um arquivo de entrada opcional. O botão
  "Run Code" do Code Runner chama esse script.
- **`.gitignore` do `LogiTech`:** `out-test/` e `*.class`.
- **`CLAUDE.md` e skill `/padrao-codigo`:**
  - estrutura nova;
  - como rodar os testes no IntelliJ, no VS Code e no terminal;
  - o JUnit saiu de "em aberto com o professor".

**Verificação:**
- `javac` só do `src`, sem o JUnit: compila sem erro.
- A `Main` roda com código de saída 0.
- Teste JUnit temporário, fora do repositório: passou com a asserção certa e falhou com a errada.
- `executar.cmd` testado no cmd e no PowerShell 5.1.
- O Murilo confirmou que a `Main` roda no IntelliJ e no ▶ do VS Code.

**PR #90** (`logitech/murilolss` → `dev`, reviewer Alexandre), com dois commits:
- `2a93997`: a configuração;
- `1c924ed`: remove um `Main.class` commitado por engano.

O Murilo rodou `/sincronizar-quadro`: o #90 entrou no quadro (`s-202611301639`).

## Decisões tomadas
- **JUnit 5 com o professor já avisado.** O Murilo confirmou que o professor foi avisado, e a T21 seguiu sem esperar
  resposta. Se o professor vetar, entra a alternativa da 8.1 (classe com `main` + `confere`).
- **JUnit como JAR commitado em `LogiTech/lib`** (o `junit-platform-console-standalone`).
  - Por quê: funciona sem internet nos IntelliJs e VS Codes dos 3 e roda os testes pelo terminal
    (`java -jar lib/... execute`). Assim, o Claude de cada integrante consegue conferir os testes.
  - Alternativa descartada: biblioteca Maven do IntelliJ (`.idea/libraries`), que baixa o JAR para o `~/.m2` mas não
    roda pelo terminal nem no VS Code.
- **Pastas dos pacotes criadas já no T21, com `.gitkeep`.**
  - Por quê: os 3 veem a estrutura MVC antes da primeira classe.
  - Alternativa descartada: criar cada pasta só com a primeira classe dela.
- **Estrutura de pacotes:** a da skill `/padrao-codigo`, confirmada pelo Murilo com um print (`model.calculo` com
  `interfaces`, `model.transporte`, `model.status`, `model.aviso` com `interfaces`, `model.lote`, `view`,
  `controller`).
- **VS Code como segundo IDE do grupo**, configurado em `.vscode/settings.json` na raiz do repositório, que é a pasta
  que o VS Code abre.
  - Limite: sem Maven/Gradle, o VS Code não separa "test" de "main", então o JUnit fica visível também no `src`.
  - Quem garante que o `src` não depende do JUnit é o `javac` só do `src` e o `scope="TEST"` do IntelliJ.
- **Botão "Run Code" (Code Runner) do VS Code reconfigurado no projeto.**
  - O Code Runner do Murilo rodava `cd $dir && javac $fileName && java $fileNameWithoutExt`, que quebra com pacote
    (`wrong name: br/edu/ifsp/logitech/Main`).
  - Agora o `.vscode/settings.json` o aponta para `cmd /c "$workspaceRoot\LogiTech\executar.cmd"`. O `cmd /c` faz o
    mesmo comando funcionar no cmd e no PowerShell. Todos usam Windows 11, segundo o Murilo.
  - Alternativa descartada: usar só o "Run" da extensão Java e deixar o Code Runner como está. Foi a recomendação do
    Claude, rejeitada pelo Murilo.
- **Rodar com `< entrada.txt` pelo VS Code** fica para o T41/T42, junto do `COMO_EXECUTAR.md`. O `executar.cmd` já
  aceita o arquivo como argumento.
- **Para "Do projeto ao código" (T43):** JUnit em `LogiTech/lib`, VS Code como segundo IDE (com o `executar.cmd`), e
  o pacote de testes `br.edu.ifsp.logitech.testes` (já registrado na memória de 27/11).

## Erros e rejeições da IA
- **Erro (processo):** no commit da T21, o Claude incluiu `LogiTech/src/br/edu/ifsp/logitech/Main.class`.
  - O arquivo tinha sido gerado pelo primeiro ▶ do Code Runner, que compilava dentro do `src`.
  - O `git status` só mostrava `?? LogiTech/src/`, e o Claude não conferiu o conteúdo da pasta antes do `git add`.
  - Percebeu na lista do próprio commit, já depois do push, e corrigiu com um commit novo (`1c924ed`), sem force push,
    acrescentando `*.class` ao `.gitignore`.
- **Erro (planejamento):** o plano dava o VS Code por configurado só com o `settings.json` da extensão Java. Ao listar
  as extensões, o Claude filtrou por "java|redhat" e não viu o Code Runner instalado, que é o ▶ que o Murilo usa.
  - O Murilo percebeu ao rodar e colar o erro `wrong name`.
  - O Claude explicou a causa e, a pedido, reconfigurou o botão com o `executar.cmd`.
- **Erro (processo):** no `/sincronizar-quadro`, o script de comparação do Claude tratou o Approve das 20:56:51 do
  Murilo no PR #82 como aprovação válida. A regra da skill conta a **última** avaliação, e a última foi um Comment.
  - Percebeu antes de gravar, ao conferir a sequência de avaliações com o `gh`.
  - Só o PR #90 foi gravado, e o #82 continuou sem aprovação no quadro.
- **Rejeição:** o Claude recomendou não reconfigurar o Code Runner no projeto, porque o comando depende do terminal de
  cada um. Sugeriu usar o "Run" da extensão Java e mexer só no `settings.json` de usuário. O Murilo pediu para
  reconfigurar, já que todos usam Windows 11. A solução com `cmd /c` + `executar.cmd` foi testada no cmd e no
  PowerShell 5.1.

## Pendências
- **Revisão do PR #90 pelo Alexandre.** Depois do merge, o Murilo roda `/sincronizar-quadro`.
- **Cartão da T21 no quadro:** está em "Em andamento", e a skill só liga PR a cartão em "Em PR". O Murilo move o
  cartão (e pode preencher o PR `90`).
- **Revisão cruzada da Etapa 1 (T20):** falta a resposta da Liliane
  (`inbox/grupo/2026-11-27-de-murilo-revisao-cruzada-etapa-1.md`).
- **Continuam em aberto com o professor:**
  - `final` em método (2.1.1);
  - `BigDecimal` com `HALF_UP` (2.1.2);
  - `Objects.requireNonNull` (3.7 e 7.5);
  - `File` com `FileNotFoundException` (7.6).
- **Para a T43 ("Do projeto ao código"):** o Documento 8.1 ainda diz pacote `testes` e pasta `LogiTech/test/testes`,
  e não cita o JAR em `lib` nem o VS Code.

## Próximos passos
- Depois do merge do #90, os outros dois fazem `git pull origin dev`, recarregam o VS Code ou reabrem o IntelliJ e
  rodam a `Main` uma vez para conferir.
- **T22 (Murilo):** camada de entrada, ler o `System.in` para uma `List<String>`, seguindo a skill `/padrao-codigo`.
  Com isso o ▶ passa a esperar a entrada pelo teclado (Ctrl+Z e Enter encerram).
- Os cartões de código do Alexandre (T25 em diante) podem começar sobre a estrutura nova: cada classe nova vai na
  pasta do pacote, e o `.gitkeep` da pasta sai.
