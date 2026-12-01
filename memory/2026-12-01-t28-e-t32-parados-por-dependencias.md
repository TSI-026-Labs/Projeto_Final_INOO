---
data: 2026-12-01
autor: Alexandre Santos
assunto: T28 e T32 parados por dependências (Posicao e ResultadoCalculo)
---

## Resumo
Continuação da sessão de `2026-12-01-aprovacao-e-merge-do-pr-102.md`.

- **Branch:** o `/atualizar-branch` trouxe para a `logitech/alexsant22` o código do PR #102, a memória e o recado ao
  Murilo (merge local `a30a60e`). O Alexandre pediu o push, e a branch remota ficou igual à local.
- **O que falta para a T28:** a parte de "perfis de precificação" já está na `dev` (PR #96), e o
  `permiteTrocaDePerfil()` do `Status` entrou com a T30 (PR #99). Falta a "troca em execução", que é o
  `trocarPerfil(perfil)` do `Transporte` (2.2.2, 6.2 e 6.3). Ela depende:
  - do `Transporte`, da T31 (Liliane), que ainda não existe. A Liliane também não respondeu se escreve o
    `trocarPerfil` na T31 (recado `inbox/liliane/2026-12-01-de-ale-t31-destravado-pelo-t30.md`);
  - do `ResultadoCalculo`, da T29 (Murilo), para o teste da 8.6, que confere o `calcularAtual()`, e do
    `Encomenda.calcular(perfil)`, que é do Alexandre e vem depois da T29.
- **T32 (avisos):** ao ler a 2.1.4, a 2.2.4, a 3.5, a 5.2.4, a 6.3 e a 8.7, apareceu um bloqueio. O `Aviso` tem um
  atributo `Posicao`, e as interfaces `InteressadoEmStatus` e `InteressadoEmPosicao` e os interessados
  `CentralDeControle`, `AuditoriaAmbiental` e `Cliente` recebem um `Aviso`, então nada do T32 compila sem a `Posicao`.
  A `Posicao` (em `model.transporte`) é da T31 da Liliane e ainda não existe: não está na `dev`, e as branches da
  Liliane e do Murilo não têm commit além da `dev`.
- **Recados** enviados direto à `dev` (`0e4f37e`):
  - `inbox/liliane/2026-12-01-de-ale-t32-parado-esperando-posicao.md`: pede que ela comece a T31 pela `Posicao`, num PR
    pequeno, diz o que a classe precisa ter (2.2.2 e 8.5) e repete a pergunta do `trocarPerfil`;
  - `inbox/murilo/2026-12-01-de-ale-t29-resultado-calculo.md`: pergunta quando ele começa a T29 e lista o que espera
    por ela.

## Decisões tomadas
- **O T32 fica parado até a Liliane entregar a `Posicao`.** Decisão do Alexandre. Alternativa descartada: o Alexandre
  escrever a `Posicao` dentro do T32, o que entraria no único cartão de código de produção da Liliane (a mesma razão
  pela qual o `Transporte` ficou fora do T30).

## Erros e rejeições da IA
- **Rejeição (planejamento):** o Claude recomendou que o Alexandre escrevesse a `Posicao` no T32, com o `PosicaoTest`,
  para destravar o cartão antes do prazo de 04/12. Também recomendou um formato para o log da central e a mensagem do
  cliente. O Alexandre preferiu deixar o T32 parado, sem informar o motivo. Registrado em `docs/relatorio_ia_notas.md`.

## Pendências
- **Liliane:** a `Posicao` (destrava o T32) e o `Transporte` (destrava o resto do T28); responder quem escreve o
  `trocarPerfil`.
- **Murilo:** responder quando começa a T29 (`ResultadoCalculo`); rodar o `/sincronizar-quadro` do PR #102 e o
  `/salvar-memoria` da sessão dele.
- **Texto do log e da mensagem (6.3, "fica para a implementação"):** não decidido. Proposta que ficou na mesa:
  `STATUS | encomenda 1 | EM_TRANSITO | posicao -23.5, -46.6`, `... | sem posicao` quando não há posição,
  `POSICAO | ...` no aviso de posição, mensagem do cliente `Encomenda 1: status EM_TRANSITO`, sem acento, e as
  coordenadas concatenadas como `double`, que não depende do `Locale`. Alternativa: frase corrida.

## Próximos passos
1. Quando a T29 entrar na `dev`: escrever o `Encomenda.calcular(perfil)` e o teste dele.
2. Quando a `Posicao` entrar na `dev`: retomar o T32 (`Aviso`, as duas interfaces e os três interessados, com testes
   de unidade), decidindo antes o texto do log e da mensagem. O `AvisosTest` da 8.7, que usa o `Transporte`, é a T40
   da Liliane; o Claude propôs, sem confirmação do grupo, que o T32 traga só os testes de unidade, como o `StatusTest`
   no T30.
3. Quando o `Transporte` entrar: fechar a T28 com o `trocarPerfil`, se a Liliane não o escrever.
