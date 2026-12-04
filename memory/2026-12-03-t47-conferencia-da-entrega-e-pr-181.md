---
data: 2026-12-03
autor: Alexandre Santos
assunto: T47, conferência da entrega e PR #181 (dev → main)
---

## Resumo
Continuação de `2026-12-03-revisao-e-merge-do-pr-178-t46.md`.

**Conferência da entrega (ET 7)**, numa cópia limpa da `dev` em `60e1ff1`, com os comandos do `COMO_EXECUTAR.md` no
`cmd` e o JDK 26.0.2:
- **Seção 1:** o `javac` compila, e o `lote/entrada.txt` gera saída igual à do `lote/saida_esperada.txt`.
- **Seção 5:** 208 testes passam, 0 falham.
- **Restrições:** não aparecem `enum`, `Map`, `Set`, `record`, stream, `Optional`, lambda nem `switch`. `instanceof` e
  `->` só aparecem em comentários dos testes. Todos os atributos são `private`, e a `Main` tem o `main` clássico.
- **Relatório de IA:** 3 páginas.
- **Merge `dev` → `main`:** sem conflito (`git merge-tree`).
- **Não conferido:** o atalho `executar.cmd`. O `cmd` chamado pelo terminal do Claude não executa nenhum arquivo `.cmd`,
  nem um criado só para testar, na cópia temporária ou na pasta do projeto. O problema é do ambiente, não do script.

**O que falta na entrega:** o `docs/Documento_de_Projeto.pdf` é de 27/11 (Etapa 1). Pelo `pdftotext`, ele não tem a
seção 9 "Do projeto ao código", que a ET 7 (item 3) exige, e a capa diz "versão de entrega da Etapa 1". O `.md` já está
certo (capa da Etapa 2 e seção 9).

**O que foi feito:**
- O PR #181 (`dev` → `main`) foi aberto, com a Liliane e o Murilo de reviewers. A descrição lista os entregáveis, o que
  foi conferido e uma seção "Decisão para o Murilo" sobre o PDF. Ela avisa que o PR não deve ser mesclado antes do PDF
  novo.
- Foi para a `dev` (`c0f2b68`) o recado `inbox/murilo/2026-12-03-de-ale-t47-pr-181-pdf-do-documento.md`, que pede a
  decisão e o `/sincronizar-quadro` do PR #181. O `64acf8a` tirou do recado um `prioridade: alta` que o guia não define.

## Decisões tomadas
- **O Murilo decide como gerar o PDF do Documento (Alexandre).** As opções estão no PR #181:
  - **A.** Alguém roda o `/documento`, que mostra o texto para aprovação. A skill tem `disable-model-invocation`, então
    só quem usa pode chamá-la.
  - **B.** O Alexandre roda direto o `gerar_pdf.mjs` da skill, sem mostrar o texto, já revisado no PR #169.

  Nos dois casos, o PDF vai por um PR de `logitech/<usuario>` para a `dev`, porque não entra na exceção da inbox e da
  memória. Alternativa descartada: o Alexandre decidir sozinho na sessão.
- **Abrir o PR #181 já, com o PDF pendente.** Assim os reviewers começam a conferir o resto da entrega. Alternativa
  descartada: esperar o PDF para só então abrir o PR.

## Erros e rejeições da IA
- **`prioridade: alta` no recado (processo):** o Claude pôs no cabeçalho do recado do PR #181 um valor de prioridade que
  o `inbox/README.md` não define (só existe `maxima`). Percebeu ao conferir o guia logo depois do envio e tirou o campo
  (`64acf8a`). Registrado em `docs/relatorio_ia_notas.md` neste mesmo commit.

## Pendências
- **Murilo:** escolher A ou B para o PDF do Documento e rodar o `/sincronizar-quadro` do PR #181.
- **Relatório de IA:** com a nota acima, as notas somam **117 erros**, e o `Relatorio_de_Uso_de_IA.md` e o PDF dizem 116.
  O número precisa ser acertado no PR que levar o PDF do Documento, antes do merge do #181.
- **Alexandre:** rodar `.\executar.cmd lote\entrada.txt` uma vez no próprio `cmd`, e abrir os PDFs para conferir o
  layout.
- **Liliane:** revisar o PR #181. Ela não revisou o #178.
- **Checklist do PR #181:** marcar o item da memória.
- Os três: preencher a seção 7 do `roteiro_da_defesa.md` e a seção 5 do `roteiro_do_ensaio.md`.

## Próximos passos
- Com a decisão do Murilo:
  1. gerar o PDF do Documento e acertar o relatório para 117;
  2. abrir o PR para a `dev` e mesclar;
  3. conferir que o PDF novo entrou no PR #181 e mesclar o #181 na `main` antes da entrega de 04/12.
- Depois do merge na `main`, avisar o Murilo para rodar o `/sincronizar-quadro`.
