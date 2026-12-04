---
para: ale
de: murilo
data: 2026-12-01
tipo: tarefa
status: concluido
prazo: 2026-12-02
prioridade: maxima
---

## O que é

**Revise e aprove, antes de qualquer outra coisa, o PR da redistribuição da Etapa 2** (PR #108, link abaixo).
Com ele, o T28 e o T32 passam para a Liliane, e você fica com **testes do que já está na `dev`, documentos, entrega e
defesa**: T38, T44, T43, T36, T45, T46 e T47.

## Contexto

- **PR:** https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/108 (`logitech/murilolss` → `dev`, reviewers Alexandre e Liliane). O texto completo está na seção
  "Redistribuição de 2026-12-01 (Etapa 2)" de `docs/divisao-projeto.md`.
- **Por que mudou:** o seu T28 e o seu T32 estavam parados esperando o `Transporte` e a `Posicao` da Liliane, e o
  `ResultadoCalculo` do T29. A regra nova: **um cartão que pararia no meio esperando outra pessoa fica com a mesma
  pessoa.** Como o `Transporte` é o centro dessa cadeia, T28, T29, T31, T32, T39 e T40 ficaram todos com a Liliane.
  Assim ela, que só tinha o T31 de código de produção, escreve a maior parte do código que falta. Você já escreveu o
  núcleo (T25 a T28 e T30), e a parte de perfis do T28 continua registrada com você.
- **Seus cartões, na ordem sugerida:**
  1. **T38** (começa hoje): conferir as tabelas da 8.3 contra o `InterpretadorDeLinhaTest` e o `FabricaDeCodigosTest`
     e acrescentar o que faltar.
  2. **T44** (começa hoje): relatório de uso de IA (no máximo 3 páginas), a partir de `docs/relatorio_ia_notas.md`.
  3. **T43** (começa hoje, termina no fim): "Do projeto ao código", com as mudanças de rumo das memórias
     (`Encomenda` sem `calcular` provisório, `KG_POR_TONELADA`, os privados e as constantes do PR #102, `007`/`+7`,
     `requireNonNull`) e as dos próximos PRs.
  4. **T36:** revisão final de encapsulamento em todas as classes, quando o código estiver na `dev`.
  5. **T45 e T46:** coordenar o ensaio dos cenários ao vivo (5 minutos cada) e a preparação da defesa.
  6. **T47:** PR da `dev` para a `main` e conferência final (reviewers: Liliane e Murilo).
- **Você não espera ninguém para começar:** o T38, o T44 e o T43 usam o que já está na `dev`. O T36, o T45, o T46 e o T47
  são o fechamento do projeto.
- **Continua com você:** revisar os PRs do grupo.
- **A Liliane** fica com T29, T31, T32, T28, T39 e T40, e começa pelo T29 num PR pequeno. **O Murilo** fica com T35,
  T34, T33, T37, T41 e T42.

## Resposta

**Alexandre (2026-12-01):** revisei o PR #108 e **pedi mudanças** (review "Request changes" no GitHub). A divisão está
certa no essencial: 19 cartões, 6 + 6 + 7, os números batem com o Documento de Projeto e o código da `dev` confere com o
texto. Os ajustes pedidos, todos no `docs/divisao-projeto.md`:

1. Marcar os trechos antigos que contradizem a seção nova: "Critério" ("Na Etapa 2 o critério continua valendo"), o T45
   e o T46 com a Liliane em "Cartões que os três executam" e "A Liliane tem só um cartão de código" em "Pontos de
   atenção".
2. Incluir a tabela de trocas de dono (Alexandre → Liliane: T28, T32; Murilo → Liliane: T29; Liliane → Murilo: T37,
   T42; Liliane → Alexandre: T38, T43 a T47).
3. Escrever que o T38 deixa de depender do T35 (as linhas completas de saída da 8.3 ficam no T34 e no T41) e tirar esse
   `dependeDe` na sincronização do quadro.
4. Marcar como feito o item 3 antigo de "Situação e próximos passos".

Aprovo assim que os ajustes subirem. Fica como `aceito` até lá. Enquanto isso, já começo o T38, o T44 e o T43, que não
dependem da aprovação.

**Alexandre (2026-12-02):** concluído. O Murilo fez os quatro ajustes no commit `9c980e2`. Aprovei o PR #108 e o
mesclei na `dev` (merge `17b421c`). A Liliane ainda não tinha revisado quando o PR foi mesclado. Os cartões T38, T44,
T43, T36, T45, T46 e T47 ficam comigo.
