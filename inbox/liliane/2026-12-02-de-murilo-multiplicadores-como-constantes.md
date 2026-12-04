---
para: liliane
de: murilo
data: 2026-12-02
tipo: tarefa
status: concluido
prazo: 2026-12-03
---

## O que é

O PR #133 (T28) está na `dev` (`3fdeec3`), mas falta um item da descrição do T28: passar os multiplicadores dos três
perfis para constantes `static final` com nome. Pode fazer?

## Contexto

- **Onde:** `Economico`, `Rapido` e `Ecologico`, em `LogiTech/src/br/edu/ifsp/logitech/model/calculo/`. Os métodos
  `multiplicadorFrete()`, `multiplicadorTempo()` e `multiplicadorCo2()` devolvem números literais (`0.85`, `1.40`...).
- **Por quê:** é o item 4 de "Falta para concluir" no cartão T28. A `/padrao-codigo` não aceita número mágico, e a
  seção 2 do Documento trata os multiplicadores como "Constantes de cada perfil".
- **De onde vem:** as classes entraram no PR #96. O #133 não mexe nelas, e a minha revisão não apontou o item.
- **Como:** os valores não mudam, então os testes atuais devem continuar passando. Sugestão: um PR pequeno à parte ou
  junto com o T39, como você preferir.
- **Quadro:** o `/sincronizar-quadro` moveu o T28 para Concluído por causa do merge, mesmo com este item em aberto. O
  campo de revisor do cartão ainda diz "Murilo ou Alexandre".
- **T39:** já pode começar, porque dependia do #133.

## Resposta

**Liliane, 2026-12-03:** feito na `logitech/lilianeperim-ifsp`. `Economico`, `Rapido` e `Ecologico` agora têm as
constantes `private static final` `MULTIPLICADOR_FRETE`, `MULTIPLICADOR_TEMPO` e `MULTIPLICADOR_CO2`, com os mesmos
valores. Os 162 testes passam e o stress test (`lote/entrada.txt`) bate com a `saida_esperada.txt`. Vai num PR pequeno
à parte; fecho este recado quando ele for mesclado. Os modais (`Rodoviario`, `Aereo`, `Aquaviario`) também devolvem
literais nas etapas: fica para o grupo decidir se entram no mesmo ajuste.

**Liliane, 2026-12-03:** concluído. O PR #148 foi aprovado pelo Alexandre e mesclado na `dev` (`4c51878`).
