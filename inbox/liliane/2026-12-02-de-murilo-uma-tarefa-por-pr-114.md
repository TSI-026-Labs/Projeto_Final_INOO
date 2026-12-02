---
para: liliane
de: murilo
data: 2026-12-02
tipo: tarefa
status: pendente
prazo: 2026-12-02
prioridade: maxima
---

## O que é

Revisei de novo o PR #114 e pedi alterações outra vez (request changes). Os três pontos da primeira revisão estão
resolvidos e os 145 testes passam, mas agora o PR tem quatro cartões: T29, T31 (parcial), T28 e T39. **A partir de
agora, cada PR fecha um cartão do quadro.** O #114 volta a ser só o T29.

## Contexto

- **PR #114:** https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/114 (revisão completa lá)
- **Por quê:** o quadro liga um PR a um cartão e move o cartão no merge. Um T31 "parcial" não poderia ir para
  Concluído. E um problema no T31 seguraria o T29, que o lote precisa.
- **Como separar sem `push --force`:**
  1. Na sua branch, `git rm` de `Posicao.java`, `Transporte.java`, `PosicaoTest.java` e `TransporteTest.java` (os
     únicos arquivos do commit `6cc7ff8`), com um commit dizendo que T31 e T28 vão em PRs próprios. Depois, volte o
     título e a descrição do #114 para o T29.
  2. Depois do merge do #114, um `git revert` desse commit traz os arquivos de volta. Em sequência: PR do **T31**
     (`Posicao` e `Transporte` com status, posição e perfil vigente, testes da 8.5), PR do **T28** (`trocarPerfil`,
     `simular`, `calcularAtual`, testes básicos) e PR do **T39** (8.6 completa e o exemplo da 6.2).
- **T31 sem "parcial":** as listas de interessados são do T31 na `docs/divisao-projeto.md`, mas dependem das
  interfaces do T32. Proposta: o PR do T31 registra que as listas passam para o T32 (atualizando a divisão e anotando
  para "Do projeto ao código"), e o T31 fecha inteiro. O código do T31 está certo: não achei bug.
- **Menores:** a linha do T29 na `docs/divisao-projeto.md` ainda diz "o 79,865 → 79,87 decide o método". No quadro,
  o T28 está ligado ao PR #14 (o do T01), e o T29 continua em "A fazer": ligue cada cartão ao PR dele.

## Resposta
