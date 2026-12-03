---
data: 2026-12-03
autor: Alexandre Santos
assunto: revisão e aprovação do PR #148
---

## Resumo

Continuação de `memory/2026-12-03-revisao-do-pr-146-e-recado-do-bom.md`. O Alexandre atualizou a
`logitech/alexsant22` com a `dev` (até `47dd0ff`) e deu push dela, só com commits vindos da `dev`, sem PR. Na
conferência de PRs abertos, o #146 (T42, `COMO_EXECUTAR.md`) já estava mesclado na `dev`.

Depois revisou e aprovou no GitHub o [PR #148](https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/148) da
Liliane ("T28: multiplicadores dos perfis como constantes", `logitech/lilianeperim-ifsp` → `dev`). O PR fecha o item
que faltava do T28, pedido pelo Murilo em `inbox/liliane/2026-12-02-de-murilo-multiplicadores-como-constantes.md`.
Nele, `Economico`, `Rapido` e `Ecologico` (`model/calculo`) ganham as constantes `private static final`
`MULTIPLICADOR_FRETE`, `MULTIPLICADOR_TEMPO` e `MULTIPLICADOR_CO2`, com os valores da RN 4. Os métodos
`multiplicadorFrete()`, `multiplicadorTempo()` e `multiplicadorCo2()` passam a devolver essas constantes, no lugar
de números literais.

O que a revisão conferiu:

- **Documento de Projeto:** a seção 2 trata os multiplicadores como "Constantes de cada perfil". No catálogo da 2.2,
  as etapas continuam `protected`, com as mesmas assinaturas e `@Override`, e `PerfilPorMultiplicadores` não muda.
- **Padrão de código (`/padrao-codigo`):** nomes em maiúsculas com underscore, constantes antes dos métodos e nenhum
  número solto nos perfis.
- **Execução** numa cópia da branch do PR: o `src` compila sem o JUnit, os 162 testes passam e a saída de
  `lote/entrada.txt` é idêntica byte a byte à `lote/saida_esperada.txt`.

## Decisões tomadas

- **Aprovar o PR #148 sem pedir mudança.** Por quê: os valores não mudam, o código segue a seção 2 e a 2.2 do
  Documento, e os testes e o lote continuam iguais. Alternativa descartada: pedir que o mesmo PR também passasse os
  parâmetros dos modais para constantes. Isso aumentaria o escopo de um PR que a Liliane deixou pequeno de propósito.
- **Constantes `private`, e não `public`:** a revisão aceitou como está. Só a própria classe usa o valor, e os
  testes passam pelos `aplicar*` públicos (8.1). Alternativa descartada: `public static final` para os testes lerem o
  multiplicador direto, o que exporia um detalhe interno sem necessidade.

## Erros e rejeições da IA

Nenhum.

## Pendências

- **PR #148:** aprovado e aberto, esperando o merge. A Liliane já deixou o recado para o Murilo rodar
  `/sincronizar-quadro` (`inbox/murilo/2026-12-03-de-liliane-sincronizar-quadro-pr-148.md`).
- **Constantes nos modais:** `Rodoviario`, `Aereo` e `Aquaviario` ainda devolvem números soltos nas seis etapas, e a
  seção 2 do Documento pede "constantes de cada modal, com nome próprio". A observação está no comentário da revisão
  do #148; falta o grupo decidir e alguém abrir um PR pequeno igual ao #148.
- **Estilo da defesa ao vivo:** os cenários da seção 7 (Corporativo, Premium e o modal novo) dizem que a etapa
  "devolve 1,20". Se as constantes forem adotadas, o código escrito na defesa deve segui-las. São três linhas a mais
  dentro dos 5 minutos.
- **Recado do BOM** (`inbox/grupo/2026-12-03-de-ale-bom-na-primeira-linha-do-lote.md`): o Murilo já votou; faltam o
  Alexandre e a Liliane, até 04/12.

## Próximos passos

- Votar no recado do BOM.
- Depois do merge do #148, rodar `/atualizar-branch` e conferir se há PR novo para revisar.
- Combinar com o grupo quem passa as constantes dos modais e se os cenários da seção 7 mudam de estilo.
