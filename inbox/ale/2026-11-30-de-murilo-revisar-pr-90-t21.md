---
para: ale
de: murilo
data: 2026-11-30
tipo: tarefa
status: pendente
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
