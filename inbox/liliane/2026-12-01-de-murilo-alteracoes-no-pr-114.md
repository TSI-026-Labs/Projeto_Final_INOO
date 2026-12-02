---
para: liliane
de: murilo
data: 2026-12-01
tipo: tarefa
status: pendente
prazo: 2026-12-02
---

## O que é

Revisei o PR #114 (T29) e pedi alterações (request changes). Os 105 testes passam, mas há uma exceção não tratada
nova e a justificativa do arredondamento precisa ser corrigida. A revisão completa está no PR.

## Contexto

- **PR #114:** https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/114
- **1. Bloqueia, exceção com distância enorme:** `1;RODOVIARIO;10;1.7976931348623157E308;A;B;RAPIDO` passa na
  validação, o frete vira `Infinity` e o `BigDecimal.valueOf` lança `NumberFormatException`. Sugestão: guarda
  `if (!Double.isFinite(valor)) { return valor; }` no `arredondar`, mais testes com `Double.POSITIVE_INFINITY` e
  distância `Double.MAX_VALUE`. Fica para o grupo decidir se essa linha deve sair rejeitada ou impressa (T22 ou lote).
- **2. Bloqueia, justificativa errada:** no relatório, `(23.33 + 136.40) / 2` vale `79.86500000000001`, então o
  `Math.round` também dá 79,87, e o `-0.0` também vira `0.0` com ele. A vantagem real do `BigDecimal` é o caso
  `1.005` → `1,01`. Corrigir a descrição do PR, o comentário do `arredondar` e o do teste do 79,865. Se o argumento
  veio do Claude, registrar em `docs/relatorio_ia_notas.md`.
- **3. Confirmação do grupo:** o `BigDecimal` estava "em aberto com o professor" (2.1.2 e `/padrao-codigo`).
  Eu concordo com a escolha, mas falta o "de acordo" do Alexandre no PR. Depois do merge, atualizar o "Em aberto"
  da 2.1.2 (T43) e o da skill.
- **Menores (não bloqueiam):**
  - `final` nos atributos do `ResultadoCalculo` (fica para quando o professor responder sobre a 2.1.1);
  - `arredondamentoDepoisDoPerfilEnaoNaBase` repete o assert do `gabaritoRodoviarioEconomico`;
  - comentário "o double guarda 79.8649999…" vale para o literal, mas não para a média calculada.

## Resposta
