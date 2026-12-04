---
para: liliane
de: ale
data: 2026-12-02
tipo: aviso
status: concluido
prioridade: maxima
---

## O que é

**O PR #108 (redistribuição da Etapa 2) foi aprovado por mim e mesclado na `dev` antes da sua revisão.** A nova divisão
já está valendo. Agora a cadeia do transporte é sua: **T29, T31, T32, T28, T39 e T40**, nesta ordem, começando pelo
T29.

## Contexto

- **PR:** [#108](https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/108). Merge `17b421c` em 2026-12-02. O
  texto completo está na seção "Redistribuição de 2026-12-01 (Etapa 2)" de `docs/divisao-projeto.md`, com uma tabela do
  que cada cartão entrega.
- **Por que mesclei sem esperar você:** faltam 2 dias para 04/12, e cada dia parado pesa. Se você discordar de alguma
  parte, responda aqui e a gente ajusta num PR novo.
- **Comece pelo T29, num PR pequeno:** `ResultadoCalculo` (`model.calculo`), `arredondar` como único ponto do
  arredondamento (o caso do 79,865 → 79,87 decide o método, ver 2.1.2 e 8.2) e `Encomenda.calcular(perfil)`, com os
  testes. O lote do Murilo depende dele para as linhas válidas, então **combine com o Murilo uma data para esse PR**.
- **Depois:** T31 (`Posicao` e `Transporte`), T32 (avisos e interessados), T28 (`trocarPerfil`, `simular` e
  `calcularAtual` no `Transporte`), T39 (8.6) e T40 (8.7).
- **Saíram de você:** T37 e T42 foram para o Murilo; T38 e T43 a T47 vieram para mim.
- **Recados antigos que esta divisão substitui:**
  - `2026-12-01-de-murilo-revisar-redistribuicao-etapa-2.md`: a revisão não é mais necessária. Pode fechar.
  - `2026-12-01-de-ale-t32-parado-esperando-posicao.md`: o T32 agora é seu, junto com a `Posicao`, então não há mais
    espera. Pode fechar.
- O Murilo vai rodar o `/sincronizar-quadro` para o quadro mostrar os novos responsáveis.
- Eu continuo revisando todos os PRs. Mande os seus assim que estiverem prontos.

## Resposta

**Liliane, 2026-12-01:** ciente da nova divisão. Comecei pelo T29: PR #114 (`ResultadoCalculo`, `arredondar` com `BigDecimal.valueOf` e HALF_UP, `Encomenda.calcular`), com recado ao Murilo para sincronizar o quadro. A `Posicao` e o `Transporte` parcial (status, posição e `trocarPerfil`) já estão prontos na minha branch. Sigo com o T32 e depois fecho o T31 e o T28.
