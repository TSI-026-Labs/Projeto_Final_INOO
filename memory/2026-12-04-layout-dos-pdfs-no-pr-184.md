---
data: 2026-12-04
autor: Alexandre Santos
assunto: layout dos PDFs conferido no PR #184
---

## Resumo

Esta memória continua a `memory/2026-12-04-correcoes-do-pr-181-no-pr-184.md` (commit `d07f7d4`), da mesma sessão, e
fecha a pendência do layout que ficou nela.

O Claude abriu os dois PDFs do PR #184 no visualizador padrão do Windows, na versão do commit `a215931`
(`logitech/alexsant22`). O Alexandre conferiu e aprovou o layout dos dois:

- **`docs/Documento_de_Projeto.pdf`:** capa da Etapa 2, diagramas Mermaid desenhados e a seção 9 com as tabelas
  inteiras.
- **`docs/Relatorio_de_Uso_de_IA.pdf`:** cabeçalho centralizado, "120 erros e 32 rejeições" no início e 3 páginas.

A pedido do Alexandre, o Claude registrou a conferência num comentário no PR #184
(https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/184#issuecomment-7412164063), para os revisores saberem
que, do lado do Alexandre, o PR está pronto.

## Decisões tomadas

- **Avisar a conferência no PR em vez de mudar a descrição.** O comentário mostra que o layout foi visto por uma pessoa,
  e não só pelo texto extraído com `pdftotext`, como a descrição do PR dizia. Alternativa descartada: editar a
  descrição do #184, o que esconderia que essa conferência veio depois.

## Erros e rejeições da IA

Nenhum.

## Pendências

- **Revisão e merge do PR #184** pela Liliane ou pelo Murilo. Na hora de salvar esta memória, o PR estava aberto e
  ainda sem revisão. Depois do merge, o #181 recebe os arquivos e falta só a aprovação do Murilo nele.
- **`/sincronizar-quadro`** para o #184 (cartão T47), pedido ao Murilo em
  `inbox/murilo/2026-12-04-de-ale-sincronizar-quadro-pr-184.md`.
- **Contagem das notas:** continua valendo a observação da memória anterior. As notas têm 121 erros e o relatório diz
  120 até 03/12, o que está certo enquanto o grupo não quiser contar até 04/12.

## Próximos passos

1. Acompanhar o #184. Depois do merge, avisar o Murilo para aprovar o #181 e rodar o `/sincronizar-quadro`.
2. Com o #181 na `main`, repetir o teste do `docs/COMO_EXECUTAR.md` direto na `main`.
