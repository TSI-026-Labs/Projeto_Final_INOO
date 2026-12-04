---
data: 2026-12-01
autor: Alexandre Santos
assunto: revisão e merge do PR #108 (redistribuição da Etapa 2)
---

## Resumo
Sessão dedicada ao PR #108 do Murilo, que redistribui os 19 cartões que faltam da Etapa 2 por cadeia inteira de
dependência (`docs/divisao-projeto.md`, seção "Redistribuição de 2026-12-01 (Etapa 2)"). O pedido de revisão veio na
inbox com prioridade máxima.

- **Primeira revisão:** o Claude conferiu a contagem (27 cartões na Etapa 2, 8 concluídos, 19 restantes, divididos em
  6 + 6 + 7, sem cartão faltando ou repetido), os números citados contra o Documento de Projeto (6.2, 8.2, 8.4, 8.6 e
  8.7), o código da `dev` (`Encomenda` sem `calcular`, `permiteTrocaDePerfil()` no `Status`, `InterpretadorDeLinhaTest`
  e `FabricaDeCodigosTest` existentes) e que nenhuma branch tinha código além da `dev`. O Alexandre preferiu **pedir
  mudanças** a aprovar com comentários. Foram 4 pedidos:
  1. marcar os trechos antigos que contradiziam a seção nova ("Critério", T45 e T46 com a Liliane, "A Liliane tem só
     um cartão de código");
  2. incluir a tabela de trocas de dono;
  3. registrar que o T38 deixa de depender do T35 (as linhas completas de saída da 8.3 ficam no T34 e no T41);
  4. marcar como feito o item 3 antigo de "Situação e próximos passos".
- **Correções do Murilo:** os quatro pontos foram atendidos no commit `9c980e2`. Por decisão do Murilo, o texto agora
  diz que os cartões finais ficam com o Alexandre por ele ser o líder do projeto desde o começo.
- **Aprovação e merge:** o Alexandre aprovou o PR e o mesclou na `dev` (merge `17b421c`) **sem a revisão da Liliane**,
  embora o PR dissesse que a divisão só valeria com as duas aprovações. Ficaram como comentário dois detalhes menores:
  a frase antiga de "Critério" acima da nota nova e o "voltaram" em "Pontos de atenção" (o T36 nunca saiu do
  Alexandre e o T47 nunca tinha sido dele).
- **Inbox:** o recado `inbox/ale/2026-12-01-de-murilo-revisar-redistribuicao-etapa-2.md` foi fechado como
  `concluido` (commits `9b521a1` e `f21ecf7`). Foram criados um recado para o Murilo rodar o `/sincronizar-quadro`
  (`f21ecf7`) e um aviso do merge para a Liliane (`dcd7109`), os dois com prioridade máxima.
- **Branch:** a `logitech/alexsant22` foi atualizada com a `dev` duas vezes (`/atualizar-branch` e depois de cada envio
  à `dev`). Os merges locais não foram enviados.

## Decisões tomadas
- **Pedir mudanças em vez de aprovar com comentários (Alexandre).** Motivo: as contradições internas do arquivo
  confundiriam quem lesse as seções antigas e o quadro precisava da tabela de trocas. Alternativa descartada: aprovar
  já, com as sugestões como comentário (a recomendação do Claude).
- **Mesclar o PR #108 sem esperar a Liliane (Alexandre).** O Alexandre não deu o motivo. Alternativa descartada:
  esperar a aprovação dela, como o próprio PR previa. A Liliane foi avisada e pode pedir ajustes num PR novo.
- **Nova divisão da Etapa 2 em vigor:**
  - **Liliane:** T29, T31, T32, T28, T39 e T40, começando pelo T29 num PR pequeno.
  - **Murilo:** T35, T34, T33, T37, T41 e T42.
  - **Alexandre:** T38, T44, T43, T36, T45, T46 e T47, e continua revisando os PRs.
- **T38 sem dependência:** o teste fica no nível do `InterpretadorDeLinha` e da `FabricaDeCodigos`. As linhas
  completas de saída da 8.3 ficam no T34 e no T41.
- **Merge com merge commit e sem apagar a branch do Murilo,** como nos PRs anteriores (#90 a #102).
- **Status do recado:** ficou como `aceito` enquanto o pedido de mudanças estava aberto e passou a `concluido` depois
  do merge.

## Erros e rejeições da IA
- **Compromisso e motivo em nome do Alexandre:** na resposta ao recado, o Claude escreveu "já começo o T38, o T44 e o
  T43". No aviso à Liliane, escreveu o motivo do merge sem ela ("faltam 2 dias para 04/12, e cada dia parado pesa").
  Nenhum dos dois foi dito pelo Alexandre, e é a repetição do erro do recado do `requireNonNull` (PR #102). O Claude
  avisou depois de cada envio e ofereceu corrigir; não houve pedido de correção.
- **Data UTC nos recados:** os dois recados novos (`inbox/murilo/2026-12-02-...` e `inbox/liliane/2026-12-02-...`) e a
  resposta no recado do PR #108 saíram com 2026-12-02, a data UTC do GitHub. A data local era 2026-12-01. O Claude
  percebeu ao rodar `date` neste `/salvar-memoria`.
- **Rejeição:** o Claude recomendou aprovar o PR #108 com as sugestões como comentário. O Alexandre preferiu pedir
  mudanças.

Os dois erros foram registrados em `docs/relatorio_ia_notas.md`.

## Pendências
- **Liliane:** revisar a nova divisão. Ela não aprovou o PR antes do merge e pode pedir ajustes num PR novo. Também
  precisa combinar com o Murilo a data do PR do T29, porque as linhas válidas do lote dependem dele.
- **Murilo:** rodar o `/sincronizar-quadro` com as trocas de dono e o T38 sem `dependeDe` (recado
  `inbox/murilo/2026-12-02-de-ale-sincronizar-quadro-pr-108.md`), e salvar a memória da sessão dele.
- **Alexandre:** decidir se corrige as duas frases escritas em nome dele e se renomeia os recados com data 2026-12-02.
  Renomear pode fazer o workflow da inbox abrir uma issue nova.
- **Ajustes menores** no `docs/divisao-projeto.md`: a frase antiga de "Critério" e o "voltaram" de "Pontos de
  atenção". Ficam para um PR futuro, se o grupo quiser.

## Próximos passos
- Começar os cartões do Alexandre, que não dependem de ninguém:
  - **T38:** conferir as tabelas da 8.3 contra o `InterpretadorDeLinhaTest` e o `FabricaDeCodigosTest` e acrescentar
    os casos que faltam (identificador e motivo da `Rejeicao`, valores da `Encomenda`);
  - **T44:** relatório de uso de IA, a partir de `docs/relatorio_ia_notas.md`;
  - **T43:** "Do projeto ao código".
- Revisar o PR do T29 da Liliane assim que ele for aberto.
