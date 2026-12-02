---
data: 2026-12-02
autor: Alexandre Santos
assunto: merge do PR #122 e revisão do PR #125
---

## Resumo
O Alexandre atualizou a `logitech/alexsant22` com a `dev`. Chegaram o `ResultadoCalculo`, o `Encomenda.calcular`, os
testes do T29 (PR #114) e recados novos. Com o recado do Murilo na inbox, ele revisou, aprovou e mesclou o PR #122.
Esse PR muda a regra do `aprovadoPor` na skill `/sincronizar-quadro`: um comentário depois do Approve não cancela mais
a aprovação. Em seguida, revisou o PR #125 da Liliane (T31: `Posicao` e `Transporte`) e pediu alterações. Os recados
foram enviados direto para a `dev`.

- **PR #122** (`logitech/murilolss` → `dev`): aprovado e mesclado (merge `293d7fd`).
  - **Regra nova:** o `aprovadoPor` conta a última avaliação sem as `COMMENTED`; `CHANGES_REQUESTED` ou `DISMISSED`
    cancela a aprovação. É o mesmo critério que o GitHub usa para mostrar o PR como aprovado.
  - **Detalhe deixado na aprovação, sem bloqueio:** na memória `2026-12-02-aprovacao-e-merge-do-pr-114.md`, a
    pendência "revisar o PR ... (PR #82)" se refere ao #122. O #82 é só o caso que motivou a regra.
- **PR #125** (`logitech/lilianeperim-ifsp` → `dev`, T31): o Alexandre pediu alterações, e o PR está em
  `CHANGES_REQUESTED`.
  - **Base da revisão:** a skill `/padrao-codigo` e o Documento de Projeto (catálogo 2.2.2, diagrama 3.2, 6.3 decisão
    3, plano 8.5).
  - **Testes:** a suíte da branch foi compilada e rodada numa pasta temporária: 131 testes, 0 falhas.
  - **De acordo com o Documento:** `Posicao` com `static posicaoValida` e `mesmaPosicao`. `Transporte` começa em
    `Aguardando`, sem posição e com o perfil vigente igual ao pedido. As transições passam pelo `aplicarTransicao`
    privado, com `==` (6.3, decisão 3). O `atualizarPosicao` valida o par antes de criar a posição e aceita repetir a
    posição atual sem mudar nada. Os casos de status e de posição da 8.5 estão cobertos.
  - **Mudança de rumo bem registrada:** as listas de interessados e o envio do `Aviso` passaram do T31 para o T32
    (`docs/divisao-projeto.md` e linha do T43).
- **Recados enviados direto para a `dev`:**
  - `9a2e6c4`: o recado do #122 na inbox do Alexandre virou `concluido`, e o Murilo recebeu o pedido para sincronizar
    o quadro (`inbox/murilo/2026-12-02-de-ale-sincronizar-quadro-pr-122.md`).
  - `31d36b9`: a Liliane recebeu os ajustes do #125 (`inbox/liliane/2026-12-02-de-ale-ajustes-pr-125.md`), e o
    Murilo recebeu o aviso do pedido de alterações (`inbox/murilo/2026-12-02-de-ale-pr-125-alteracoes-pedidas.md`).
- A `logitech/alexsant22` recebeu push duas vezes e terminou em `244418e`, igual à do GitHub.

## Decisões tomadas
- **PR #125: pedir alterações em vez de aprovar com ressalvas (Alexandre).** Os dois ajustes são pequenos, mas entram
  no próprio PR, antes do merge:
  1. Trocar o `1e-9` do `PosicaoTest.guardaLatitudeELongitude` por uma constante `TOLERANCIA`, como no
     `TransporteTest`. É o mesmo número mágico que a própria Liliane registrou como erro no relatório de IA e corrigiu
     só no `TransporteTest`.
  2. Na nota do `1e-9` em `docs/relatorio_ia_notas.md`, citar o commit `b1f35ab`, que está no PR, em vez do
     `5fb966a`, que só existe na branch local `preparo/t31`.
  - **Por quê:** o erro do `1e-9` já está anotado no relatório como corrigido, mas continua no `PosicaoTest`. E o
    relatório não deve citar um commit que ninguém do grupo consegue abrir.
  - **Alternativa descartada:** aprovar e mesclar com os dois detalhes no comentário, para corrigir num PR seguinte.
- **O `Transporte` fica sem `Objects.requireNonNull` no construtor (Alexandre, na revisão do #125).**
  - **Por quê:** o recurso continua em aberto com o professor; hoje ele só aparece na `LinhaInterpretada`.
  - **Alternativa descartada:** pedir o `requireNonNull` no #125.
- **Aviso ao Murilo sobre o #125 como `tipo: aviso` (Alexandre).** A Liliane já tinha deixado um recado pendente para
  ele sincronizar o quadro com o #125, então uma rodada do `/sincronizar-quadro` fecha os dois.
  - **Alternativa descartada:** um segundo recado de tarefa pedindo outra sincronização.

## Erros e rejeições da IA
Nenhum.

## Pendências
- **Liliane:** fazer os dois ajustes do PR #125 na `logitech/lilianeperim-ifsp`, dar push e avisar o Alexandre pelo
  recado `inbox/liliane/2026-12-02-de-ale-ajustes-pr-125.md`.
- **Alexandre:** revisar de novo o PR #125 depois do push da Liliane. Se aprovar e mesclar, avisar o Murilo para
  sincronizar o quadro.
- **Murilo:** rodar o `/sincronizar-quadro` para os três recados pendentes: #122 mesclado, #125 aberto e #125 com
  alterações pedidas.
- **Alexandre (T43):** a mudança de rumo do #125 (listas de interessados entregues com o T32) entra na seção "Do projeto
  ao código" quando o PR for mesclado. Continuam também os itens da memória `2026-12-02-aprovacao-e-merge-do-pr-114.md`
  (2.1.2, 8.2 e nota do diagrama 3.2).
- **Professor:** `Objects.requireNonNull`, `final` em método (2.1.1) e `BigDecimal` (2.1.2) continuam em aberto.

## Próximos passos
1. Revisar de novo o PR #125 quando a Liliane responder no recado.
2. Depois do merge do #125, seguir com a revisão dos PRs do T28 e do T39, um de cada vez.
3. Avançar no T43 ("Do projeto ao código") com as mudanças de rumo já registradas.
