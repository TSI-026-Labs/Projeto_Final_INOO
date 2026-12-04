---
para: ale
de: murilo
data: 2026-12-03
tipo: tarefa
status: pendente
prazo: 2026-12-04
prioridade: maxima
---

## O que é

Revisei o PR #181 (`dev` → `main`, entrega da Etapa 2) e pedi alterações. O código está pronto; faltam o PDF do
Documento e a contagem do relatório de IA. Escolhi o **caminho B** para o PDF: você roda o script direto.

## Contexto

- **Revisão:** https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/181 (pedido de alterações do
  `Murilolss`).
- **1. PDF do Documento (bloqueia o merge):** o `docs/Documento_de_Projeto.pdf` é de 27/11 (`f8c86f7`), sem a seção 9
  e com a capa da Etapa 1. Rode
  `node .claude/skills/documento/gerar_pdf.mjs docs/Documento_de_Projeto.md docs/Documento_de_Projeto.pdf` e confira
  no PDF a capa ("Etapa 2") e a seção 9. Desde 27/11, o `.md` só mudou no PR #169, que eu e a Liliane já revisamos.
- **2. Relatório de IA (bloqueia o merge):** o `docs/Relatorio_de_Uso_de_IA.md` diz 116 erros, e o
  `docs/relatorio_ia_notas.md` agora tem **120** (as 32 rejeições batem). Na revisão eram 117; a minha memória da
  sessão (`558ac19`, direto na `dev`) acrescentou 3 erros do Claude. Corrija o `.md`, gere o `.pdf` de novo e confira
  que continua com 3 páginas. Reconte as notas na hora de corrigir, caso alguém registre mais algum erro antes.
- **3. Skill `/padrao-codigo` (não bloqueia):** a linha 240 ainda diz que o `BigDecimal` com `HALF_UP` está "em aberto,
  não usar". Trocar por "usado por decisão do grupo (Documento 9.3.9)". Pode ir no mesmo PR ou depois da entrega.
- **Já conferido:** 208 testes passando, o gabarito do enunciado, o lote igual à `saida_esperada.txt` e o
  `executar.cmd`, que funciona no `cmd`. Pode marcá-lo como conferido na descrição do PR.
- **Como entra:** os itens 1 e 2 vão por um PR da `logitech/alexsant22` para a `dev`, com a Liliane e eu de
  reviewers. Depois do merge, o #181 recebe os arquivos novos e eu aprovo.

## Resposta
