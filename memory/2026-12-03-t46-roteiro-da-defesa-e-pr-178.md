---
data: 2026-12-03
autor: Alexandre Santos
assunto: merge do PR #171 e T46, roteiro da defesa (PR #178)
---

## Resumo
Continuação de `2026-12-03-correcoes-da-revisao-do-murilo-no-pr-171.md`.

**Depois das correções do PR #171:**
- O merge local da `dev` na `logitech/alexsant22` (`4098f04`, feito pelo `/atualizar-branch`) foi enviado ao GitHub.
- O Murilo aprovou o PR #171 (T45 e T44) e o mesclou na `dev` em 03/12, às 22:47 em Brasília (merge commit `829a9d5`).
  A branch foi atualizada com a `dev` sem commit de merge, porque o Git só avançou a branch.

**T46 (coordenar a preparação da defesa oral individual):**
- O resultado é o `docs/roteiro_da_defesa.md`, commit `63b20ac`, no PR #178 para a `dev`, com a Liliane e o Murilo de
  reviewers. Não tem código. As seções são:
  1. a ideia do projeto em 30 segundos;
  2. onde cada padrão aparece, com arquivo, linha e seção do Documento: Template Method no `Modal` e na
     `PerfilPorMultiplicadores`, Strategy no `Perfil`, State no `Status`, Observer no `Transporte` com as duas
     interfaces e Simple Factory na `FabricaDeCodigos`. Também traz os 6 padrões descartados, com uma frase cada;
  3. a prova da ET 3.2, com as buscas no `src` e duas perguntas de armadilha (`getNome()` e auditoria);
  4. 13 decisões do Documento, com a alternativa descartada e a seção de cada uma, mais as divergências da seção 9;
  5. as perguntas prováveis sobre restrições, lote, rastreamento e IA, com resposta curta;
  6. a preparação para o dia;
  7. uma tabela para cada um registrar a própria preparação.
- O que foi conferido no código da `dev` em `829a9d5`:
  - os 208 testes passam;
  - o `lote/entrada.txt` gera saída igual à do `saida_esperada.txt`;
  - uma entrada vazia gera `RELATORIO;0,00;0,00;0,00;0;0`;
  - cada linha citada aponta para o método certo;
  - `instanceof` e `switch` não aparecem no `src`, e o `.equals(` aparece só na `FabricaDeCodigos` (l. 61 e 70);
  - fora da `Main`, nenhuma classe usa `System.in` ou `System.out`.
- Foi para a `dev` (`dd2b54b`) o recado `inbox/murilo/2026-12-03-de-ale-sincronizar-quadro-pr-178.md`, que pede o
  `/sincronizar-quadro` do PR #178 e o preenchimento da linha do Murilo na seção 7 do roteiro.

## Decisões tomadas
- **Escopo do T46: o roteiro completo (Alexandre).** Ele tem o mapa dos padrões no código, as decisões com a
  alternativa, as perguntas prováveis e a preparação para o dia, e vai por PR, como o roteiro do ensaio. Alternativas
  descartadas:
  - só os padrões e as perguntas, deixando as decisões no Documento;
  - o roteiro mais uma simulação da arguição na sessão.
- **A parte de implementar ao vivo fica no `roteiro_do_ensaio.md` (T45).** O roteiro da defesa só aponta para ele, para
  não repetir o passo a passo em dois arquivos.
- **Os números de linha citam o código da `dev` em `829a9d5`.** O roteiro avisa que eles podem mudar se o `src` mudar
  antes da defesa (por exemplo, no PR do `BigDecimal.valueOf`).

## Erros e rejeições da IA
Nenhum nesta parte da sessão. Os erros da primeira parte (as correções do PR #171) já estão na memória anterior e em
`docs/relatorio_ia_notas.md`.

## Pendências
- A Liliane e o Murilo precisam revisar o PR #178.
- O Murilo precisa rodar o `/sincronizar-quadro` do PR #178 (recado na inbox dele).
- Cada um precisa preencher a sua linha na seção 7 do `roteiro_da_defesa.md` e na seção 5 do `roteiro_do_ensaio.md`.
- O Alexandre ainda precisa abrir o `docs/Relatorio_de_Uso_de_IA.pdf` e conferir o layout.
- Fica para um PR pequeno à parte o comentário do `BigDecimal.valueOf` em `ResultadoCalculo.java:22`. Se ele mexer nas
  linhas, a tabela da seção 2 do roteiro da defesa precisa ser conferida de novo.
- O recado do `/sincronizar-quadro` do PR #171 mesclado não foi criado: o Murilo mesclou o PR ele mesmo.

## Próximos passos
- Depois do merge do PR #178, avisar o Murilo para rodar o `/sincronizar-quadro`.
- Cronometrar o ensaio (7.4 Alexandre, 7.1 Murilo, 7.7 Liliane) e passar pelo roteiro da defesa.
- Gerar o PDF do Documento com `/documento` e seguir para o T47 (PR da `dev` para a `main`) antes da entrega de 04/12.
