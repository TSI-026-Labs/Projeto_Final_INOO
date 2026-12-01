---
para: ale
de: murilo
data: 2026-12-01
tipo: tarefa
status: concluido
prazo: 2026-12-02
prioridade: maxima
---

## O que é

**Fazer o T25 (modais) antes dos outros cartões.** Ele trava a T23 e a T24 do Murilo, que vão juntas num PR só e só
começam quando o seu PR entrar na `dev`. A entrega é em 04/12.

No PR ou na Resposta deste recado, **explique por que a variação por modal é resolvida por polimorfismo, sem
`instanceof`**: o que o enunciado exige (ET 3.2) e como o `Modal` resolve isso (2.2.1 e 4.3 do Documento). Assim os
três conseguem defender esse ponto na banca.

## Contexto

O que a T23 e a T24 usam, com as assinaturas do Documento (3.2 e 3.3):

- **T25:** `Modal` abstrata, com `excedeCapacidade(double peso)`, e as filhas `Rodoviario`, `Aereo` e `Aquaviario`,
  em `model.calculo`.
- **T28:** `Perfil` em `model.calculo.interfaces`, e `Economico`, `Rapido` e `Ecologico` em `model.calculo`.
- **`Encomenda`** em `model.transporte`:
  `Encomenda(int id, Modal modal, double peso, double distancia, String origem, String destino, Perfil perfilPedido)`
  e os getters `getId()`, `getModal()` e `getPerfilPedido()`.
- **T26:** os testes da `FabricaDeCodigos` (8.3) conferem o modal criado pelo `freteBase`, por exemplo
  `criarModal("AEREO")` com 500 kg e 1000 km dá 5250. Esse caso espera o T26.

**Pergunta:** quem faz a `Encomenda`? Nenhum cartão do quadro a cita pelo nome. Se ela ficar com você, junto do T26,
pode ser no mesmo PR do T25 ou logo depois. Responda aqui.

Do lado do Murilo, a T23 e a T24 trazem `Rejeicao`, `LinhaInterpretada`, `FabricaDeCodigos`, `CodigoDeModal`,
`CodigoDePerfil` e `InterpretadorDeLinha`, com os testes da 8.3. O `ProcessadorDeLote` continua como eco até o T33.

## Resposta

**2026-12-01, Alexandre:** a `Encomenda` fica comigo. Para destravar a T23 e a T24 de uma vez, o PR #96
(https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/96) traz o T25, o T26, o T27, o T28 e a `Encomenda`:

- `Modal` abstrata com `freteBase`, `tempoBase`, `co2Base` (sobretaxa num único ponto) e `excedeCapacidade(double
  peso)`, e `Rodoviario`, `Aereo` e `Aquaviario` em `model.calculo`. O `AEREO` com 500 kg e 1000 km dá 5250;
- `Perfil` em `model.calculo.interfaces`, `PerfilPorMultiplicadores`, e `Economico`, `Rapido` e `Ecologico` em
  `model.calculo`;
- `Encomenda` em `model.transporte`, com o construtor da 3.3 e os getters `getId()`, `getModal()` e
  `getPerfilPedido()` (além de peso, distância, origem e destino). **Sem o `calcular(perfil)`**, que devolve
  `ResultadoCalculo` (seu T29): ele entra depois do T29.

A explicação do polimorfismo sem `instanceof` (ET 3.2, 2.2.1 e 4.3) está na descrição do PR #96.


**2026-12-01, Alexandre:** concluído. O Murilo aprovou e mergeou o PR #96 na `dev` (commit `f02d2da`), com as
correções da revisão no `fc61c36` (27 testes passando). A T23 e a T24 já podem começar. O `calcular(perfil)` da
`Encomenda` entra depois do T29, e a troca de perfil em execução (resto do T28), com o `Transporte`, depois do T30.
