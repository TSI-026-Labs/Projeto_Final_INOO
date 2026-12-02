---
data: 2026-12-02
autor: Murilo Leandro
assunto: aprovação e merge do PR #114 (T29)
---

## Resumo
O Murilo pediu a revisão do PR da Liliane. Foi a terceira revisão do **PR #114** (T29), que já tinha a aprovação do
Alexandre.

- **Revisão:** os pedidos das duas revisões anteriores estavam resolvidos. O Claude simulou o merge do `68eb03a` com a
  `dev` numa pasta temporária: sem conflito, `src` compilando sem o JUnit e **107 testes passando**. O código foi
  conferido contra as seções 2.1.2, 2.1.3, 2.2.1, 2.2.2, 3.2, 3.3, 6.2 e 8.2 do Documento e contra a `/padrao-codigo`.
- **Aprovação e merge:** publicados em nome do Murilo, depois do "pode tudo" dele. Merge `13b34d3` na `dev`.
- **`/sincronizar-quadro` (manual, `s-202612021327`):** os PRs #114 e #118 aparecem como mesclados e aprovados. Nenhum
  cartão foi movido. A entrada mais antiga (`s-202611272014`) foi apagada.
- **Cartões corrigidos fora da skill, com o "pode" do Murilo:** T29 em Concluído, ligado ao #114; T28 de volta a "A
  fazer", sem PR nem revisor.
- **Inbox (direto na `dev`):** aviso à Liliane, `inbox/liliane/2026-12-02-de-murilo-pr-114-mesclado.md` (`4ac9214`), e
  os recados do Alexandre sobre o #114 e o #118 fechados como `concluido` (`9c8755c`).
- **`/atualizar-branch`:** a `logitech/murilolss` recebeu o T29 por fast-forward, até o `9c8755c`.

## Decisões tomadas
- **Aprovar e mesclar o #114 (Murilo):** o T29 está completo, e os pontos que sobraram não bloqueiam.
  - **Por quê:** as linhas válidas do lote dependem do `ResultadoCalculo` e do `Encomenda.calcular`.
  - **Alternativa descartada:** nenhuma outra foi discutida.
- **O "Em aberto" da 2.1.2 está decidido pelo grupo:** `BigDecimal.valueOf` com `RoundingMode.HALF_UP`. O "de acordo"
  do Alexandre veio na aprovação dele no #114.
  - **Alternativa descartada:** `Math.round(valor * 100) / 100.0`, que dá 1,0 para 1,005.
- **Não mover o T28 para Concluído:** ele estava em "Em PR" ligado ao #114, e a regra da skill o moveria.
  - **Por quê:** o #114 entregou só o T29, e o `Transporte` com o `trocarPerfil` ainda não está na `dev`.
  - **Alternativa descartada:** seguir a regra ao pé da letra. O quadro mostraria como pronta uma tarefa que não está.

- **Approve seguido de Comment conta como aprovação no quadro (Murilo, depois do primeiro registro desta memória):**
  vale para o PR #82 e para os próximos. `CHANGES_REQUESTED` ou `DISMISSED` depois do Approve cancela.
  - **Por quê:** o GitHub continua mostrando o PR como aprovado depois de um comentário.
  - **Alternativa descartada:** contar a última avaliação de qualquer tipo, como na nota de 2026-11-30.

## Erros e rejeições da IA
- **Erro (processo):** o Claude ofereceu rodar o `/sincronizar-quadro` e só descobriu ao tentar que a skill só pode ser
  iniciada pelo usuário. O Murilo rodou a skill. Até lá, o recado do #114 ficou em `aceito`, e não em `concluido`.
- **Erro (processo):** na sincronização, o Claude manteve a aprovação do Murilo no PR #82, dizendo que um Comment não
  cancela um Approve. Não tinha lido as memórias: em 30/11, o caso foi registrado ao contrário, porque a skill conta a
  **última** avaliação, e a última foi um Comment. A sincronização `s-202612020106` já tinha gravado a aprovação.
  Percebeu no `/salvar-memoria`. O quadro não foi alterado, e o Murilo decidiu depois que a aprovação conta (ver
  Decisões).
- **Erro (processo):** o aviso à Liliane manda fazer `git revert 021a15c`, mas a memória dela
  (`2026-12-02-pr-114-so-t29-e-preparo-t31-t28-t39.md`) diz que o revert já está pronto na `preparo/t31` (`f0d0259`), e
  que o caminho é o `cherry-pick`. O Claude não tinha lido essa memória. Percebeu no `/salvar-memoria`. O aviso foi
  corrigido na `dev` (`10fe6ba`), com o "pode" do Murilo.
- **Rejeições:** nenhuma.

## Pendências
- **Liliane:** seguir o plano da memória dela (`git pull origin dev` e `git cherry-pick f0d0259 5fb966a`), e **não** o
  `git revert 021a15c` da primeira versão do aviso, já corrigido (`10fe6ba`). Fazer os dois repetiria a mesma mudança.
- **Liliane:** ajustar no `docs/relatorio_ia_notas.md` a nota do T29 que diz que o Claude "repetiu a 8.2 sem fazer a
  conta". A 8.2 já avisa que a média calculada dá 79,87 com qualquer método.
- **Alexandre:** revisar o PR que deixa clara a regra do `aprovadoPor` na skill `/sincronizar-quadro` (PR #82).
- **Alexandre (T43):** atualizar o "Em aberto" da 2.1.2, o "depende do T29" da 8.2 e a nota do diagrama 3.2.
- **Sem responsável definido:** atualizar o "Em aberto" do `BigDecimal` na skill `/padrao-codigo`.
- **Grupo:** a linha com frete `Infinity` sai rejeitada ou impressa? Fica na validação (T22) ou no lote?
- **Opcional, num PR novo:** os dois ajustes do Alexandre na regra 8 do `CLAUDE.md` (juntar as duas linhas da tabela que
  citam o Documento e citar a `docs/divisao-projeto.md` na revisão de PR).

## Próximos passos
1. Confirmar com a Liliane que ela viu o aviso corrigido, antes do PR do T31.
2. Murilo: seguir com os cartões do lote, agora com o `ResultadoCalculo` e o `Encomenda.calcular` na branch.
3. Revisar os PRs do T31, do T28 e do T39, um de cada vez, e rodar o `/sincronizar-quadro` a cada merge.
