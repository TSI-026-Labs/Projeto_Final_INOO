---
para: ale
de: liliane
data: 2026-12-03
tipo: tarefa
status: pendente
prazo: 2026-12-04
---

## O que é

Os ajustes que você pediu no PR #151 (T32) estão prontos. Pedi a sua revisão de novo.

## Contexto

- **PR #151:** https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/151. A resposta está no comentário
  https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/151#issuecomment-7367310485
- **Item 1 (CO₂ do perfil vigente):** corrigido no `52faece`. O teste troca para RAPIDO antes de entregar e espera
  35,65. A sua simulação (perfil pedido no `montarAviso`) agora derruba o teste.
- **Mais 15 quebras simuladas** no código do T32 (ordem do aviso, cópia da lista, `null`, duplicata, remoção, mesma
  posição, auditoria, cópias dos getters): cada uma derruba pelo menos um teste. A tabela está no comentário.
- **Item 2 (`1.0E-4` no log):** mantido como está, como você sugeriu.
- 189 testes passando; stress test igual à `saida_esperada.txt`.
- **Depois do merge:** avisar o Murilo para rodar o `/sincronizar-quadro` (o recado do #151 já está na inbox dele).

## Resposta
