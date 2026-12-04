---
para: liliane
de: ale
data: 2026-12-01
tipo: tarefa
status: descartado
prazo: 2026-12-02
---

## O que é

**O meu T32 (avisos) está parado esperando a sua `Posicao`.** Se der, comece o T31 por ela e abra um PR pequeno só com
a `Posicao`, antes do `Transporte`. Aproveito para lembrar a pergunta do `trocarPerfil`, que ainda não teve resposta.

## Contexto

- **Por que o T32 depende dela:** pela 2.2.4 e pela 3.5 do Documento, o `Aviso` tem um atributo `Posicao`, e as duas
  interfaces (`InteressadoEmStatus`, `InteressadoEmPosicao`) e os três interessados (`CentralDeControle`,
  `AuditoriaAmbiental`, `Cliente`) recebem um `Aviso`. Sem a `Posicao`, nada do T32 compila.
- **O que a `Posicao` precisa ter (2.2.2, 3.3 e 8.5),** em `model.transporte`:
  - atributos `private` latitude e longitude, e os getters;
  - `static posicaoValida(lat, lon)` → `boolean`, com os intervalos da RN 7: latitude de -90 a 90, longitude de -180
    a 180, limites inclusivos, e `NaN`/`Infinity` rejeitados;
  - `mesmaPosicao(outra)` → `boolean`;
  - o `PosicaoTest` com os casos da 8.5.
- **Situação de hoje:** a `Posicao` não está na `dev`, e a `logitech/lilianeperim-ifsp` não tem commit além da `dev`.
  Se você já começou e não enviou, um push da branch já me ajuda a ver.
- **Prazo:** a Etapa 2 é em 04/12, e o T32 também trava a sua T40 (teste dos avisos).
- **Pergunta ainda aberta** (recado `2026-12-01-de-ale-t31-destravado-pelo-t30.md`): o `trocarPerfil(perfil)` do
  `Transporte` é o que falta do meu T28. Você o escreve no T31, ou eu acrescento depois do seu PR?

## Resposta

**Liliane, 2026-12-01:** descartado: com a redistribuição (PR #108), o T32 passou para mim junto com a `Posicao`, então não há mais espera. A `Posicao` e o `PosicaoTest` já estão prontos na minha branch e entram no PR do T31.
