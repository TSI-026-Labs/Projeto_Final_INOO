---
data: 2026-12-04
autor: lilianeperim-ifsp
assunto: teste do COMO_EXECUTAR no conteúdo do PR #181
---

## Resumo
A Liliane pediu para testar o programa "a partir da main", seguindo o `docs/COMO_EXECUTAR.md`. A `origin/main` ainda
está no commit `b4703a4` (merge do PR #82, 27/11, Etapa 1): tem só o `LogiTech/src/Main.java` do template do IntelliJ,
sem o código do LogiTech, sem `lote/`, `test/`, `lib/` e sem o próprio `COMO_EXECUTAR.md`. O código só chega à `main`
com o PR #181 (T47, dev → main), que continua aberto com status "alterações solicitadas".

Por isso o teste foi feito numa cópia limpa (`git archive`) do commit `9a1bb9e` (`origin/dev`, cabeça do PR #181),
fora do repositório, simulando a banca, com os comandos do guia rodados no `cmd`:

- §1: `javac` compilou sem erros; a execução com `lote\entrada.txt` rodou.
- §4: `fc` contra `lote\saida_esperada.txt` sem nenhuma diferença; última linha
  `RELATORIO;4226144,34;4443,26;2546549,51;16;32`; entrada vazia dá `RELATORIO;0,00;0,00;0,00;0;0`.
- Atalho `executar.cmd lote\entrada.txt`: mesma saída.
- §5: JUnit com 208 testes, 208 passaram, 0 falharam.
- Não testadas: §2 (Linux/macOS) e §3 (IntelliJ), por falta do ambiente.

A saída completa do lote (16 válidas, 32 rejeitadas, 3 linhas em branco ignoradas) foi mostrada à Liliane. Também foi
atualizada a `dev` local dela (fast-forward de 15 commits, sem conflito).

## Decisões tomadas
- Testar o conteúdo do PR #181 em vez da `main`, porque a `main` ainda não tem o código. Alternativa descartada: rodar a
  `main` como está, que só executaria o template "Hello and welcome!" e não testaria nada do LogiTech.
- Atualizar a `dev` local com `git pull --ff-only origin dev` em vez da `/atualizar-branch`, que só roda em branch
  `logitech/<usuario>` (a Liliane estava na `dev` e pediu isso explicitamente).

## Erros e rejeições da IA
Nenhum

## Pendências
- PR #181 (dev → main) ainda aberto, com alterações solicitadas; sem ele a `main` não tem o programa.
- Recados pendentes na inbox da Liliane: `2026-12-03-de-ale-ensaio-cenario-7-7.md` e `2026-12-03-de-ale-t44-no-pr-171.md`.

## Próximos passos
- Depois do merge do PR #181, repetir o teste direto na `main` (`git switch main`, `git pull`) seguindo o
  `COMO_EXECUTAR.md`, de preferência também no IntelliJ (§3).
- Tratar os dois recados pendentes do Alexandre.
