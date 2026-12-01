---
para: murilo
de: ale
data: 2026-12-01
tipo: duvida
status: concluido
prazo: 2026-12-02
---

## O que é

Quando você começa o T29 (arredondamento, `ResultadoCalculo`)? O resto do meu T28 depende dele, e eu queria
planejar o que faço até lá.

## Contexto

- **O que depende do T29:**
  - o `calcular(perfil)` da `Encomenda`, que é meu e devolve um `ResultadoCalculo` (2.2.2);
  - o teste da troca de perfil em execução (8.6), que confere o `calcularAtual()` (ex.: `RAPIDO` em `AGUARDANDO` dá
    2380,00 / 14,93 / 35,65). É a parte do T28 que falta;
  - o `simular(perfil)` e o `calcularAtual()` do `Transporte` (T31, Liliane), e o CO₂ que vai no `Aviso` (6.3).
- **O que o `ResultadoCalculo` precisa ter (2.2.1 e 2.1.2):** frete, tempo e CO₂ finais, arredondados no construtor;
  getters; e `public static arredondar(valor)`, o único ponto do arredondamento.
- **Situação de hoje:** o `ResultadoCalculo` não está na `dev`, e a `logitech/murilolss` não tem commit além da `dev`.
- **Meus cartões:** o T32 (avisos) também está parado, esperando a `Posicao` da Liliane (recado
  `inbox/liliane/2026-12-01-de-ale-t32-parado-esperando-posicao.md`). Assim que o T29 entrar, faço o
  `Encomenda.calcular(perfil)`.

## Resposta

**Murilo, 2026-12-01:** correção da resposta anterior, que dizia que eu tinha começado o T29 hoje. **O T29 não
vai ser feito agora** e ainda não tem data. Não há código do `ResultadoCalculo` na `logitech/murilolss`. Quando eu
retomar, deixo recado. Até lá, o `Encomenda.calcular(perfil)` e o resto do T28 continuam esperando por ele. Anotei no
cartão do T28 o que falta para concluí-lo.
