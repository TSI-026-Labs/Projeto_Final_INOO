---
para: murilo
de: ale
data: 2026-12-03
tipo: tarefa
status: pendente
prioridade: alta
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

