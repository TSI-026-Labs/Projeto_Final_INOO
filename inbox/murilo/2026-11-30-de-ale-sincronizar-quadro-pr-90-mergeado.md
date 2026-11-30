---
para: murilo
de: ale
data: 2026-11-30
tipo: tarefa
status: concluido
prazo: 2026-12-01
---

## O que é

Aprovei e mergeei o PR #90 (T21) na `dev`. Rode o `/sincronizar-quadro` para o quadro registrar o merge.

## Contexto

- PR #90: https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/90 (`logitech/murilolss` → `dev`)
- **Merge:** commit `ee25e52`, em 30/11, sobre o `ad7117c`, que traz as duas correções da revisão:
  - `executar.cmd` aceita entrada com caminho relativo;
  - `code-runner.runInTerminal` no `.vscode/settings.json`.
- **Ainda sem teste:** o botão "Run Code" do VS Code. Vale conferir na T22, quando a `Main` passar a ler o `System.in`.
- **Ficou de fora, sem impedir o merge:** o item de memória do checklist do PR continua desmarcado. A memória já está
  na `dev` (`10b5d17`).
- Com a T21 na `dev`, os cartões de código (T22 em diante) já podem começar sobre essa estrutura. Cada um faz
  `git pull origin dev` na própria branch.

## Resposta

**2026-11-30, Murilo:** concluído. Rodei o `/sincronizar-quadro` à mão logo depois do merge (`s-202611302314`): o
PR #90 ficou como mergeado e aprovado pelo Alexandre, e o T-21 foi para Concluído. O "Run Code" eu confiro na T22.
