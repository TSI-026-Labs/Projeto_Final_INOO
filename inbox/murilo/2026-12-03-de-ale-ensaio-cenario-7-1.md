---
para: murilo
de: ale
data: 2026-12-03
tipo: tarefa
status: pendente
prazo: 2026-12-04
---

## O que é

No ensaio do T45, o seu cenário é o **7.1, modal ferroviário**. Cronometre a implementação ao vivo, do zero até a
linha `VALIDA` sair certa, e anote o tempo real na tabela da seção 5 do roteiro.

## Contexto

- **Roteiro:** `docs/roteiro_do_ensaio.md`, no PR #171
  ([link do arquivo](https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/blob/logitech/alexsant22/docs/roteiro_do_ensaio.md)).
  A seção 2 diz o que preparar antes de ligar o cronômetro, e a 4, o passo a passo da 7.1.
- **Como fazer:** do jeito que você sugeriu na revisão do #169. Duplicar o `Rodoviario` como `Ferroviario` (Ctrl+C e
  Ctrl+V no painel Project), trocar os seis valores, pôr a linha do `FERROVIARIO` na `FabricaDeCodigos` (com o
  `import`, Alt+Enter), compilar e rodar.
- **Saída esperada,** com os valores do roteiro: `VALIDA;10;722,50;32,50;10,00`.
- **Estimativa pela 7.13:** cerca de 3 min 30 s duplicando, contra cerca de 5 min 10 s digitando do zero com as
  constantes. Se der tempo, cronometre também do zero, para sabermos a diferença real.
- **No fim:** desfazer tudo (Git > Rollback e apagar o `Ferroviario` e o `ensaio.txt`, que são arquivos novos). O
  ensaio não é commitado.
- **Os outros:** eu ensaio a 7.4 (SMS por região), e a Liliane, a 7.7 (CANCELADO).

## Resposta

