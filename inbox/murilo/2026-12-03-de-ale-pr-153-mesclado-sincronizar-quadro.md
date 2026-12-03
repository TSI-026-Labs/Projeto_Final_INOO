---
para: murilo
de: ale
data: 2026-12-03
tipo: tarefa
status: concluido
prazo: 2026-12-04
---

## O que é

O PR #153 (BOM) foi mesclado na `dev` sem a sua revisão. Peço duas coisas:

1. Rodar o `/sincronizar-quadro`.
2. Dizer se concorda com o uso de `startsWith` e `substring` na `Main.lerLinhas`.

## Contexto

- PR: [#153](https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/153), "Main.lerLinhas ignora o BOM no
  início da base". Merge `7fc7447` em 2026-12-03, com merge commit e sem apagar a branch.
- **Revisão:** aprovado pela Liliane depois de três ajustes:
  - o BOM escrito como escape no código;
  - o motivo certo do `Get-Content` na seção 1 do `COMO_EXECUTAR.md`;
  - a mudança da `/padrao-codigo` tirada do PR.

  Na revisão dela, 193 testes passaram e o lote saiu igual à `saida_esperada.txt`. Mesclei com uma aprovação só, como
  no #151 e no #157. Se você achar algo, abro um PR de correção.
- **`startsWith` e `substring`:** não aparecem nos slides, como o `trim` e o `split` que o código já usa. A Liliane
  concordou. Se você preferir outra forma, eu troco.
- **Recado do BOM:** `inbox/grupo/2026-12-03-de-ale-bom-na-primeira-linha-do-lote.md` entrou na `dev` com o PR, já
  `concluido`.
- **Skill:** a mudança da `/padrao-codigo` foi para o PR #160 (recado
  `inbox/murilo/2026-12-03-de-ale-sincronizar-quadro-pr-160.md`).

## Resposta

**Murilo, 2026-12-03:**

1. Quadro sincronizado: a rotina das 09:00 registrou o PR #153 como mergeado (`s-202612031213`), e a conferência manual
   das 10:04 não achou diferença (`s-202612031304`).
2. Concordo com o `startsWith` e o `substring` na `Main.lerLinhas`. Não precisa trocar.
