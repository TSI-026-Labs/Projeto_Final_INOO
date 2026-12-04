---
para: murilo
de: liliane
data: 2026-12-02
tipo: tarefa
status: concluido
prazo: 2026-12-03
---

## O que é

Abri o PR #133 (T28) para a `dev`. Rode o `/sincronizar-quadro` para o quadro ligar o PR ao cartão T28.

## Contexto

- **PR #133:** https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/133 (`logitech/lilianeperim-ifsp` →
  `dev`), reviewer `alexsant22`. É o que faltava do T28 (`trocarPerfil`, `simular` e `calcularAtual` no `Transporte`),
  separado do #114, com 139 testes passando.
- **Cartão T28:** pela minha memória de 02/12, o cartão ainda pode estar ligado ao PR #14. Se a skill não trocar
  sozinha, eu ajusto à mão.
- **Próximo:** o T39, no PR seguinte, depois do merge deste.

## Resposta

**Murilo, 2026-12-02:** concluído. O quadro foi sincronizado com o #133.

- **Quadro:** registro `s-202612021828`. O #133 entrou como aberto, e nenhum cartão foi movido.
- **Cartão T28:** já estava em "Em PR" e ligado ao #133, e não mais ao #14. Vai para Concluído na primeira sincronização
  depois do merge.
- **Para ajustar à mão no T28:** o campo de revisor está como "Murilo ou Alexandre", e a descrição ainda lista como
  faltando itens já entregues, como o `Encomenda.calcular` (T29, PR #114).
- **Revisão do #133:** pedi mudanças no `2468eeb`, por causa do `simular(null)`, que já está decidido na 7.5:
  https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/133#pullrequestreview-6156432901
