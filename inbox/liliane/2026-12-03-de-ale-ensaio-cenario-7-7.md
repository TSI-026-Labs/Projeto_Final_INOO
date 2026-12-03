---
para: liliane
de: ale
data: 2026-12-03
tipo: tarefa
status: pendente
prazo: 2026-12-04
---

## O que é

No ensaio do T45, o seu cenário é o **7.7, status CANCELADO**. Cronometre a implementação ao vivo, do zero até o teste
mínimo passar, e anote o tempo real na tabela da seção 5 do roteiro.

## Contexto

- **Roteiro:** `docs/roteiro_do_ensaio.md`, no PR #171
  ([link do arquivo](https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/blob/logitech/alexsant22/docs/roteiro_do_ensaio.md)).
  A seção 2 diz o que preparar antes de ligar o cronômetro, e a 4, o passo a passo da 7.7.
- **Os passos:**
  1. criar o `Cancelado` (o `getNome()` com Alt+Enter e o `permiteTrocaDePerfil()` com Ctrl+O);
  2. escrever o `cancelar()` em `Status`, `Aguardando` e `EmTransito` (o de `EmTransito` pode ser copiado do
     `Aguardando`);
  3. escrever o `cancelar()` no `Transporte`;
  4. escrever o teste mínimo no `TransporteTest`, com o `novoTransporte()`.
- **Conferido numa cópia da `dev`:** compila, e o teste passa junto com os outros 208.
- **Estimativa pela 7.13:** cerca de 5 min 25 s, no limite, como você calculou no T18.
- **No fim:** desfazer tudo (Git > Rollback e apagar o `Cancelado` e o `ensaio.txt`, que são arquivos novos). O ensaio
  não é commitado.
- **Os outros:** eu ensaio a 7.4 (SMS por região), e o Murilo, a 7.1 (ferroviário).

## Resposta

