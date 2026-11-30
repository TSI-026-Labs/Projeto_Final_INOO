---
para: ale
de: murilo
data: 2026-11-30
tipo: tarefa
status: concluido
prazo: 2026-12-01
---

## O que é

Revisar o **PR #90 (T21)**: https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/90 (`logitech/murilolss` →
`dev`). Ele configura o projeto para a Etapa 2:
- `Main` clássica;
- pastas dos pacotes MVC;
- JUnit 5;
- configuração do IntelliJ e do VS Code.

A T21 é a raiz de todo o código. Os seus cartões de código (T25 em diante) começam sobre essa estrutura, então quanto
antes o merge, melhor.

## Contexto

**O que entrou:**
- **`Main`:** `LogiTech/src/br/edu/ifsp/logitech/Main.java`, com `public class Main` e `public static void main`. O
  corpo está vazio; ler a entrada é o T22.
- **Pacotes:** as pastas da skill `/padrao-codigo` (a estrutura do PR #79) e a pasta de testes
  `LogiTech/test/br/edu/ifsp/logitech/testes`, todas com `.gitkeep`. **Ao criar a primeira classe de uma pasta, apague
  o `.gitkeep` dela.**
- **JUnit 5:** `LogiTech/lib/junit-platform-console-standalone-1.14.5.jar`, ligado só à pasta `test` no
  `LogiTech.iml`.
- **VS Code:** `.vscode/settings.json` na raiz. O botão "Run Code" do Code Runner chama o `LogiTech/executar.cmd`,
  que compila e roda a `Main` com pacote.
- **Documentação:** o `CLAUDE.md` e a skill `/padrao-codigo` foram atualizados. A skill agora diz como rodar os
  testes no IntelliJ, no VS Code e no terminal.

**Decisões para conferir** (detalhes na descrição do PR e em `memory/2026-11-30-t21-configuracao-do-projeto.md`):

| Decisão | Alternativa descartada |
|---|---|
| JAR do JUnit commitado em `lib`, que roda também pelo terminal | biblioteca Maven do IntelliJ |
| `.gitkeep` nas pastas vazias | criar cada pasta só com a primeira classe |

São dois commits. O segundo (`1c924ed`) só apaga um `Main.class` que entrou por engano no primeiro.

**Para testar:** `git fetch origin` e `git switch --detach origin/logitech/murilolss`, ou espere o merge e faça
`git pull origin dev`. Depois recarregue o VS Code ou reabra o projeto no IntelliJ e rode a `Main`: ela termina sem
erro e sem saída.

**Depois do merge:** me avise para eu rodar `/sincronizar-quadro`.

## Resposta

**2026-11-30, Alexandre:** revisei e pedi alteração no PR #90 ("Request changes"; detalhes na revisão do PR). Fica
`aceito` até eu aprovar.

- **Passou:** `src` compila sem o JUnit, a `Main` termina com código 0, o SHA-1 do JAR bate com o do Maven Central, um
  teste JUnit temporário rodou no JDK 26, e o `.iml` e o `.gitignore` estão certos.
- **Para corrigir (impede o merge):** o `executar.cmd` não acha arquivo de entrada com caminho relativo, porque faz o
  `cd /d "%~dp0"` antes de usar o `%~1`. Correção: `set "ENTRADA=%~f1"` antes do `cd` e usar `%ENTRADA%` no lugar do
  `%~1`. Testei com caminho relativo, absoluto, sem argumento e com arquivo inexistente.
- **Sugestão (não impede):** `"code-runner.runInTerminal": true` no `.vscode/settings.json`. No painel Output não dá
  para digitar, então o "Run Code" vai travar quando a T22 ler o `System.in`.
- **Detalhes:** pôr na lista da T43 a pasta de testes (`LogiTech/test/br/edu/ifsp/logitech/testes`, e não
  `LogiTech/test/testes` como diz o Documento 8.1) e marcar o item de memória do checklist do PR.

Com a correção, eu aprovo e te aviso do merge para o `/sincronizar-quadro`.

**2026-11-30, Alexandre:** concluído. Aprovei o PR #90 depois das correções do commit `ad7117c`.
- **`executar.cmd`:** testado de fora da pasta `LogiTech` com caminho relativo, caminho absoluto e sem argumento (exit
  0), e com arquivo inexistente (exit 1).
- **Code Runner:** `code-runner.runInTerminal` conferido no `.vscode/settings.json`. O botão no VS Code ainda não foi
  testado; vale conferir na T22.
- **Pendente, sem impedir o merge:** marcar o item de memória do checklist do PR.

Falta o merge. Depois dele, aviso você para rodar o `/sincronizar-quadro`.
