---
data: 2026-12-02
autor: Murilo Leandro
assunto: revisão do PR #114 (T29) e uma tarefa por PR
---

## Resumo
O Murilo revisou duas vezes o PR #114 da Liliane (`logitech/lilianeperim-ifsp` → `dev`) e pediu alterações nas duas
(review "Request changes").

- **Primeira revisão (T29: `ResultadoCalculo`, `arredondar` e `Encomenda.calcular`):** 105 testes passando, mas com
  três problemas:
  1. o `BigDecimal.valueOf` lançava `NumberFormatException` com `Infinity`. Uma distância enorme que passa pela
     validação (`1;RODOVIARIO;10;1.7976931348623157E308;A;B;RAPIDO`) derrubaria o lote;
  2. a justificativa do `BigDecimal` estava errada. A média real do gabarito vale `79.86500000000001` e dá 79,87
     também com `Math.round`, que também transforma `-0.0` em `0.0`. A vantagem real é o HALF_UP exato no `1.005` → `1,01`;
  3. o `BigDecimal` ainda estava "em aberto com o professor" (2.1.2 e `/padrao-codigo`).
- **A Liliane corrigiu os três** (`4f71603`, guarda `Double.isFinite` e testes; relatório de IA em `463f5a2`). Mas
  juntou ao PR o T31 (parcial: `Posicao` e `Transporte` sem as listas de interessados), o resto do T28 (`trocarPerfil`,
  `simular`, `calcularAtual`) e os testes da 8.6, que são o T39 (`6cc7ff8`). O PR ficou com 9 arquivos, cerca de 820
  linhas e 145 testes passando.
- **Segunda revisão:** o código do T31 e do T28 está de acordo com a 2.2.2, a 6.3 e as RN 7 e 8, sem bug encontrado.
  O pedido de alterações foi pelo escopo: **uma tarefa por PR**.
- **Recados enviados para a `dev`** (exceção da inbox):
  - `inbox/liliane/2026-12-01-de-murilo-alteracoes-no-pr-114.md` (`b80a51f`);
  - `inbox/liliane/2026-12-02-de-murilo-uma-tarefa-por-pr-114.md` (`07446ab`), que depois recebeu
    `prioridade: maxima` (`7995374`).
- **`/atualizar-branch`:** a `logitech/murilolss` foi atualizada com a `dev` por fast-forward, só com commits da inbox.
- **`/sincronizar-quadro` (manual, `s-202612020106`):**
  - o PR #114 entrou como aberto;
  - o PR #82 passou a mostrar a aprovação do Murilo;
  - nenhum cartão foi movido. A entrada mais antiga (`s-202611271936`) foi apagada.

## Decisões tomadas
- **Uma tarefa por PR (orientação do Murilo):** cada PR fecha um cartão do quadro. O #114 volta a ser só o T29.
  - **Por quê:** o `/sincronizar-quadro` liga um PR a um cartão e move o cartão no merge. Um T31 "parcial" não poderia
    ir para Concluído. Um problema no T31 seguraria o T29, de que o lote do Murilo precisa. E cada PR fica com uma
    decisão e uma justificativa para "Do projeto ao código".
  - **Alternativa descartada:** aceitar o PR com os quatro cartões, já que o código estava correto.
  - **Como separar, proposto na revisão:** um commit com `git rm` dos quatro arquivos do `6cc7ff8` (sem
    `push --force`). Depois do merge, um `git revert` desse commit traz os arquivos de volta. Daí saem, em sequência,
    os PRs do T31 (8.5), do T28 (testes básicos) e do T39 (8.6 completa e o exemplo da 6.2).
- **O T31 deve fechar inteiro, e não "parcial":** pela `docs/divisao-projeto.md`, as duas listas de interessados são do
  T31, mas dependem das interfaces do T32.
  - **Proposta:** o PR do T31 registra que as listas passam para o T32, atualizando a divisão e anotando para "Do
    projeto ao código".
  - **Alternativa descartada:** deixar o T31 parcial até o T32. Assim o cartão nunca fecha.
- **`BigDecimal` com HALF_UP:** o Murilo concorda com a escolha da Liliane, pelo motivo certo (o caso `1.005`). Falta o
  "de acordo" do Alexandre ou a resposta do professor.
  - **Alternativa descartada:** `Math.round(valor * 100) / 100.0`, que dá 1,0 no `1.005`.
- **Sincronização: o T28 não foi movido para Concluído.** O cartão está em "Em PR" ligado ao PR #14 (o do T01, já
  mergeado), provavelmente por erro de digitação de "114".
  - **Por quê:** a regra 8 da skill mandaria mover, mas o T28 não terminou. O caso foi registrado na sincronização para
    o grupo corrigir o vínculo.
  - **Alternativa descartada:** corrigir o vínculo para 114 por conta própria, o que seria inventar vínculo.
- **Sincronização: PRs com revisores só em outra ordem** (#87, #85, #16, #10 e #9) não foram regravados.

## Erros e rejeições da IA
Nenhum nesta sessão do Murilo. Os erros do Claude da Liliane apontados na primeira revisão (justificativa do 79,865,
`arredondar` sem tratar valor não finito e `rm -rf out` repetido) ela mesma já registrou em
`docs/relatorio_ia_notas.md` (`463f5a2`).

## Pendências
- **Liliane** (recado com prioridade máxima):
  - deixar o #114 só com o T29 e voltar o título e a descrição;
  - depois do merge, abrir os PRs do T31, do T28 e do T39;
  - ajustar a linha do T29 na `docs/divisao-projeto.md`, que ainda diz "o 79,865 → 79,87 decide o método".
- **Alexandre:**
  - confirmar a regra "uma tarefa por PR". Ela ainda não está escrita no `CLAUDE.md` nem no template de PR; se for
    escrita, vai por PR;
  - dar o "de acordo" no `BigDecimal` do #114;
  - revisar o #114.
- **Grupo:** decidir se a linha com distância que faz o frete virar `Infinity` sai rejeitada ou impressa (T22 ou lote).
- **Quadro** (ajuste à mão):
  - o T28 está ligado ao PR #14, e não ao dele;
  - o T29 ainda está em "A fazer";
  - a descrição do T31 ("Histórico das transições") está desatualizada em relação à divisão.
- **Inbox do Murilo:** o recado `inbox/murilo/2026-12-01-de-liliane-sincronizar-quadro-pr-114.md` continua
  `pendente`, embora a sincronização já tenha sido feita (`s-202612020106`). Falta fechá-lo.
- **Professor:** `BigDecimal`/`RoundingMode` (2.1.2), `final` em método (2.1.1) e `Objects.requireNonNull`.

## Próximos passos
- Murilo:
  - fechar o recado do `/sincronizar-quadro` do PR #114;
  - quando a Liliane atualizar o #114, revisar de novo (só o T29) e rodar o `/sincronizar-quadro` depois do merge;
  - seguir com o lote (T33 a T35): com o T29 na `dev`, as linhas válidas podem usar
    `encomenda.calcular(encomenda.getPerfilPedido())` e o `Relatorio.getTempoMedio()` pode usar
    `ResultadoCalculo.arredondar`.
- Alexandre: revisar o #114 e responder sobre a regra "uma tarefa por PR".
