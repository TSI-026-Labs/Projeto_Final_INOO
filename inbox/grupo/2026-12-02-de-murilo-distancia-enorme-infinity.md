---
para: grupo
de: murilo
data: 2026-12-02
tipo: decisao
status: concluido
prazo: 2026-12-03
---

## O que é

Decidir o que sai no lote quando a distância é tão grande que o frete estoura o `double`: **imprimir como está** ou
rejeitar a linha. Meu voto é **imprimir como está**. Alexandre e Liliane, confirmem na seção "Resposta" antes do T41.

## Contexto

- **Caso:** `9;RODOVIARIO;1;1.7e308;A;B;ECONOMICO` sai como `VALIDA;9;Infinity;...`, e o custo total do `RELATORIO`
  também vira `Infinity`. Nenhuma exceção acontece, e as outras linhas saem certas.
- **De onde veio:** a dúvida está aberta desde o recado do merge do #114, e o Alexandre a levantou de novo na revisão
  do [PR #140](https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/140) (ponto 3).
- **Por que imprimir:** pela RN 6, uma distância finita e não negativa é válida. Rejeitar criaria uma regra que o
  enunciado não tem.
- **Desvantagem:** uma linha dessas deixa o custo total do `RELATORIO` sem valor útil.
- **Alternativa:** rejeitar a linha com um motivo da RN 6. Exigiria mudar o código e registrar a mudança para "Do
  projeto ao código".
- **O código do #140 já imprime.** Se vocês concordarem, nada muda, e o T41 só cobre o caso com um teste.

## Resposta


**Alexandre, 2026-12-02:** concordo com o voto do Murilo: imprimir como está.

**Liliane, 2026-12-03:** concordo com o Murilo e o Alexandre: imprimir como está.

**Murilo, 2026-12-03:** decisão fechada, com os três votos iguais: **imprimir como está**. O código não muda.
