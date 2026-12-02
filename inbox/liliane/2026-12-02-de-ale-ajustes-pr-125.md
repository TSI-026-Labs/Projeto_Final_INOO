---
para: liliane
de: ale
data: 2026-12-02
tipo: tarefa
status: pendente
prazo: 2026-12-03
---

## O que é

Revisei o PR #125 (T31) e pedi dois ajustes pequenos antes do merge (Request changes). O código está de acordo com o
Documento e os 131 testes passam aqui; é só isso que falta.

## Contexto

- **PR #125:** https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/125 (`logitech/lilianeperim-ifsp` →
  `dev`). O comentário da revisão está no PR.
- **Ajuste 1, `PosicaoTest.guardaLatitudeELongitude`:** usa o literal `1e-9` duas vezes, o mesmo número mágico que
  você registrou no relatório de IA e corrigiu só no `TransporteTest`. Trocar por uma constante `TOLERANCIA` na classe,
  como no `TransporteTest`.
- **Ajuste 2, `docs/relatorio_ia_notas.md`, nota do `1e-9`:** cita o commit `5fb966a` "na branch local
  `preparo/t31`", que não existe no GitHub. No PR, a troca pela `TOLERANCIA` está no `b1f35ab`. Citar esse e incluir a
  correção do ajuste 1.
- **Conferido e sem problema:** catálogo 2.2.2, diagrama 3.2, `aplicarTransicao` da 6.3 (decisão 3), casos da 8.5 e a
  mudança de rumo das listas de interessados para o T32. O `requireNonNull` fora do `Transporte` está certo enquanto o
  professor não responde.
- **Depois do push na sua branch:** o PR atualiza sozinho. Me avise aqui que eu reviso de novo.

## Resposta
