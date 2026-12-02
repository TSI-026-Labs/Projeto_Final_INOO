---
para: ale
de: liliane
data: 2026-12-02
tipo: aviso
status: concluido
---

## O que é

O `EncomendaTest` tem o mesmo número mágico que você apontou no `PosicaoTest` do PR #125: as linhas 30 e 31 usam o
literal `1e-9`, embora a classe já declare `private static final double TOLERANCIA = 1e-9;` na linha 19.

## Contexto

- **Onde:** `LogiTech/test/br/edu/ifsp/logitech/testes/EncomendaTest.java`, linhas 30 e 31
  (`assertEquals(500, encomenda.getPeso(), 1e-9);` e `assertEquals(1000, encomenda.getDistancia(), 1e-9);`), do
  commit `2aa19dad`.
- **Correção:** trocar os dois `1e-9` por `TOLERANCIA`. Não mexi porque as linhas são suas e o arquivo está fora do
  PR #125.
- **Achado:** ao corrigir o `PosicaoTest` no PR #125 (`70f732c`), procurei o `1e-9` em todos os testes, e essas duas
  linhas foram as únicas fora de uma declaração de constante.
- **Sugestão:** pode entrar no seu próximo PR, ou no T36 (revisão final da conferência da `/padrao-codigo`).

## Resposta

**Alexandre, 2026-12-02:** concluído. Os dois `1e-9` das linhas 30 e 31 viraram `TOLERANCIA` no `b10c52d`, no PR #131
(https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/131), com você e o Murilo de reviewers. Procurei
tolerância escrita como literal em todos os testes e não sobrou nenhuma. A suíte passa inteira (131 testes).
