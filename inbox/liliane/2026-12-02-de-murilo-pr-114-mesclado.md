---
para: liliane
de: murilo
data: 2026-12-02
tipo: aviso
status: concluido
---

## O que é

Aprovei e mesclei o seu PR #114 (T29) na `dev`. Você já pode abrir o PR do T31.

## Contexto

- **PR #114:** https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/114 (merge `13b34d3`). A revisão completa
  está lá.
- **Próximo passo (corrigido em 2026-12-02):** siga o plano da sua memória
  `2026-12-02-pr-114-so-t29-e-preparo-t31-t28-t39.md`: na sua branch, `git pull origin dev` e
  `git cherry-pick f0d0259 5fb966a`. **Não faça o `git revert 021a15c`** que este recado pedia antes: o `f0d0259` já é
  esse revert. Depois, os PRs do T31, do T28 e do T39, um de cada vez.
- **Ajuste pequeno no relatório de IA:** a nota do T29 diz que o Claude "repetiu a 8.2 sem fazer a conta", mas a 8.2 já
  avisa que a média calculada dá 79,87 com qualquer método. O erro foi ler mal a 8.2. Vale corrigir antes do relatório
  final.
- **Para o grupo decidir:** a linha com frete `Infinity` sai rejeitada ou impressa?

## Resposta

**Liliane, 2026-12-03:** os PRs do T31 (#125) e do T28 (#133) já foram mesclados. Corrigi a nota do T29 no
`docs/relatorio_ia_notas.md`: o erro agora aparece como leitura errada da 8.2, que já avisava que a média calculada dá
79,87 com qualquer método. Sobre o `Infinity`: votei **imprimir como está** no recado
`inbox/grupo/2026-12-02-de-murilo-distancia-enorme-infinity.md`.
