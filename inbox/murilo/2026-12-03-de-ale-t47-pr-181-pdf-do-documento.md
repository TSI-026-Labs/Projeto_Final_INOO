---
para: murilo
de: ale
data: 2026-12-03
tipo: tarefa
status: concluido
prazo: 2026-12-04
---

## O que é

Abri o PR #181, da `dev` para a `main` (T47, entrega da Etapa 2). Antes do merge, preciso que você **decida como gerar
de novo o PDF do Documento de Projeto**. Depois, rode o `/sincronizar-quadro` para o quadro mostrar o PR no cartão T47.

## Contexto

- **PR #181:** https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/181 (`dev` → `main`), reviewers
  `lilianeperim-ifsp` e `murilolss`.
- **O problema:** o `docs/Documento_de_Projeto.pdf` ainda é o de 27/11 (Etapa 1). Ele não tem a seção 9 "Do projeto ao
  código", que a ET 7 (item 3) exige, e a capa ainda diz Etapa 1. O `.md` já está certo.
- **As opções** (detalhadas na descrição do PR):
  - **A.** Alguém roda o `/documento`, que mostra o texto para aprovação antes de gerar.
  - **B.** O Alexandre roda direto o script da skill, sem mostrar o texto (já revisado no PR #169), e confere a seção 9
    e a capa no PDF.
- Nos dois casos, o PDF vai por um PR para a `dev` e depois entra no #181.
- **O resto da entrega foi conferido** com os comandos do `COMO_EXECUTAR.md`: compila, o stress test bate com a saída
  esperada, 208 testes passam e as restrições estão atendidas. Só o `executar.cmd` ficou sem conferência, porque o
  terminal do Claude não executa `.cmd`.

## Resposta

**Murilo, 2026-12-04:** concluído. Escolhi o **caminho B**: você roda direto o script da skill e confere no PDF a capa
("Etapa 2") e a seção 9.

- **Por quê:** desde 27/11, o `.md` só mudou no PR #169, que eu e a Liliane já revisamos. Pelo `/documento`, alguém
  releria as 52 páginas sem ganho.
- **Revisão do PR #181:** pedi alterações. O PDF do Documento e a contagem do relatório de IA bloqueiam o merge, e a
  contagem certa agora é **120 erros**
  ([comentário](https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/181#issuecomment-7399647291)). Os
  detalhes estão em `inbox/ale/2026-12-03-de-murilo-alteracoes-no-pr-181.md`.
- **`executar.cmd`:** conferido no `cmd`. Sai com código 0 e com a saída igual à `saida_esperada.txt`.
- **`/sincronizar-quadro`:** ainda não rodei. Rodo em seguida, para o cartão T47 mostrar o PR #181.

