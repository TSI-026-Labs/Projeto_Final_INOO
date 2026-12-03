---
data: 2026-12-03
autor: Alexandre Santos
assunto: BOM na Main.lerLinhas e PR #153 (continuação: out-terminal na /padrao-codigo)
---

## Resumo

Continuação de `memory/2026-12-03-bom-na-main-lerlinhas-e-pr-153.md`. Ao registrar naquela memória que o Claude tinha
apagado a `LogiTech/out/vscode` (quinta repetição do erro), o Alexandre pediu para pôr na `/padrao-codigo` o comando de
testes pelo terminal com a `out-terminal`, como a Liliane já tinha proposto.

- **`.claude/skills/padrao-codigo/SKILL.md`, seção "Rodar os testes" → "Terminal":**
  - Os comandos genéricos passam a compilar o `src` em `out-terminal`, no lugar de `out`.
  - Entrou uma versão pronta para o Git Bash, que monta a lista de arquivos com `find` e limpa antes só a
    `out-terminal` e a `out-test`.
  - Entrou um aviso em negrito: **nunca apagar a `LogiTech/out`**. A `out/vscode` é a saída do compilador do VS Code
    (`java.project.outputPath` no `.vscode/settings.json`), e apagá-la quebra o Test Explorer até o "Java: Rebuild
    Projects". O aviso cita os cinco casos do `docs/relatorio_ia_notas.md`.
  - A `out` continua só nos comandos da banca (`COMO_EXECUTAR.md` e `executar.cmd`), que compilam por cima sem apagar
    nada.
- **Conferência:** o comando do Git Bash rodou como está escrito na skill. Deu 166 testes e 0 falhas, e só a
  `out-terminal` e a `out-test` foram criadas e apagadas.
- **Commit e PR:** commit `ed09b77` na `logitech/alexsant22`, que entrou no
  [PR #153](https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/153) junto com o `90c9af2` (BOM). A
  descrição do PR ganhou:
  - um parágrafo sobre a skill;
  - o teste dos comandos novos;
  - a remissão à memória anterior (`27d02bd`);
  - os dois itens do checklist que faltavam marcados.

## Decisões tomadas

- **Comando com `out-terminal` dentro da `/padrao-codigo`.** A skill é carregada antes de qualquer código Java, e o
  aviso que estava só nas memórias (desde `memory/2026-12-01-t25-a-t28-modais-perfis-e-encomenda.md`) não evitou o
  erro. Alternativa descartada: deixar o aviso só nas memórias e no `relatorio_ia_notas.md`.
- **`out-terminal` fora do `.gitignore`.** O `*.class` que já está no `LogiTech/.gitignore` cobre o conteúdo dela.
  Alternativa descartada: acrescentar `out-terminal/` ao `.gitignore`, uma mudança a mais sem efeito.
- **A mudança da skill vai no PR #153,** decisão do Alexandre, e não num PR separado depois do merge. Assim ela chega
  ao grupo junto com a correção do BOM, sem esperar outro ciclo de revisão. Alternativa descartada: um PR só da skill,
  depois do merge do #153, que manteria o PR do BOM com um assunto só.

## Erros e rejeições da IA

Nenhum. O erro que motivou a mudança (apagar a `out/vscode`) já está na memória anterior e no
`docs/relatorio_ia_notas.md`.

## Pendências

- **Revisão do PR #153** pela Liliane e pelo Murilo. O PR agora tem dois assuntos: o BOM e a `/padrao-codigo`.
- **`startsWith` e `substring`:** o grupo decide se aceita esses métodos de `String` (ver a memória anterior).
- **VS Code do Alexandre:** rodar "Java: Rebuild Projects" para recriar a `LogiTech/out/vscode`.

## Próximos passos

- **Depois do merge do #153:** avisar o Murilo para rodar o `/sincronizar-quadro`. Daí em diante, todos compilam pelo
  terminal em `out-terminal`.
- **Alexandre:** ler o recado novo `inbox/ale/` sobre os ajustes do PR #151, que chegou à `dev` (`2bd47df`) durante
  esta sessão.
