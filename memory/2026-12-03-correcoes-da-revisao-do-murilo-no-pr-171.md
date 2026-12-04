---
data: 2026-12-03
autor: Alexandre Santos
assunto: correções da revisão do Murilo no PR #171 (T45 e T44)
---

## Resumo
O Murilo revisou o PR #171 (roteiro do ensaio, T45, e relatório de uso de IA, T44) e pediu quatro correções pequenas
(revisão de 03/12, 21:44 em Brasília). As quatro foram feitas no `b2ce561`, em `docs/roteiro_do_ensaio.md` e
`docs/Relatorio_de_Uso_de_IA.md`/`.pdf`:
1. **Roteiro, seção 2:** o item 1 exige o `git status` limpo antes do ensaio (commit ou `git stash`). No item 5, o
   desfazer pelo terminal virou `git reset`, `git checkout -- .` e `git clean -fd`, nessa ordem. No Rollback do IntelliJ,
   marcar a opção de apagar as cópias locais dos arquivos adicionados. O que o Git não acompanha sai pelo painel Project.
2. **7.4:** o teste confere o retorno com `assertTrue(transporte.atualizarPosicao(...))` (`/padrao-codigo`, bug 2), o
   passo 5 cita o `import` do `AlertaSmsPorRegiao` (Alt+Enter), e uma frase explica que o teste fica no `TransporteTest`
   só para caber nos 5 minutos (o Documento 7.4 prevê um `AlertaSmsPorRegiaoTest`).
3. **7.7:** o teste assina um `Cliente` e confere `Encomenda 1: status CANCELADO`, como pede o passo 6 da 7.7. A
   estimativa subiu de ~5 min 25 s para ~5 min 55 s, e entrou um aviso de tempo.
4. **Relatório, seção 2:** "Uma interface não seria melhor?" perdeu as aspas, porque era paráfrase. PDF gerado de novo,
   com 3 páginas.

Conferências numa cópia descartável (`git worktree`): com a 7.4 e a 7.7 aplicadas e os dois testes copiados do roteiro
editado, passam 210 de 210; trocar o nome do `Cancelado` derruba o teste da 7.7. Com o `Cancelado` adicionado ao Git, só
`checkout` e `clean` deixam a classe; com o `git reset` antes, o `git status` fica limpo.

As notas dos erros foram para `docs/relatorio_ia_notas.md` no próprio PR (`b2ce561` e `8500452`), e o relatório passou
de 107 para **114 erros** (32 rejeições). A resposta ao Murilo está no PR #171, e a revisão dele foi pedida de novo.
Depois, a `logitech/alexsant22` foi atualizada com a `dev` (`/atualizar-branch`, merge local `4098f04`, sem push).

## Decisões tomadas
- **7.7 com o cliente no teste**, e não "cliente fora, por causa do tempo" (as duas saídas que o Murilo deu). Motivo: é
  o que o passo 6 da 7.7 do Documento pede. Custo: a estimativa passa de 5 min (~5 min 55 s). Se apertar na defesa, a
  Liliane tira as linhas do cliente e explica oralmente. Alternativa descartada: registrar o cliente como fora do teste.
- **Teste da 7.4 continua no `TransporteTest`**, com a justificativa escrita. Alternativa descartada: criar o
  `AlertaSmsPorRegiaoTest` na defesa, que pede os `import`s do JUnit e o transporte de exemplo, sem caber nos 5 minutos.
- **Desfazer pelo terminal com `git reset` antes do `checkout` e do `clean`.** Alternativa descartada: `git reset --hard`
  e `git clean -fd`, que também funciona, mas é mais arriscado de digitar errado.
- **As notas do relatório de IA foram no PR, e não direto na `dev`**, porque o relatório (no mesmo PR) passou a contá-las.
  Por isso esta memória vai para a `dev` sem as notas, para não duplicar as linhas no merge.

## Erros e rejeições da IA
Todos registrados em `docs/relatorio_ia_notas.md`, no PR #171 (`b2ce561` e `8500452`):
- **Desfazer do ensaio (processo):** o roteiro mandava `git checkout -- .` e `git clean -fd`, que apagam qualquer
  mudança não commitada e não apagam classe adicionada ao Git. Achado pelo Murilo.
- **Teste da 7.4 (código):** não conferia o `boolean` do `atualizarPosicao`, sem o `import` citado e sem justificar a
  troca do `AlertaSmsPorRegiaoTest`. Achado pelo Murilo.
- **Teste da 7.7 (documentação):** não conferia a mensagem do cliente pedida pelo Documento e dizia que "no ensaio"
  conferiu. Achado pelo Murilo.
- **Relatório (documentação):** paráfrase entre aspas como se fosse prompt literal. Achado pelo Murilo.
- **Conferência no texto antigo (processo):** a primeira cópia temporária foi criada do último commit e testou os trechos
  antigos do roteiro. O Claude percebeu pela saída e refez com o roteiro editado.
- **Data UTC (processo):** o Claude disse que a revisão do Murilo era de "04/12, 21:44 (Brasília)"; o GitHub deu
  `2026-12-04T00:44Z`, que é 03/12 em Brasília. Percebeu ao datar as notas. O erro de datar pelo UTC se repetiu.
- **Comentário no PR (documentação):** o Claude escreveu ao Murilo que o relatório não mudava, sem recontar; as notas
  novas levavam a 113. Percebeu logo depois, editou o comentário e acertou o relatório para 114.

## Pendências
- O Murilo precisa revisar de novo o PR #171 (revisão pedida pelo GitHub e pelo comentário).
- A Liliane ainda não revisou o PR #171.
- O Alexandre precisa abrir o `docs/Relatorio_de_Uso_de_IA.pdf` e olhar o layout; o Claude só contou as páginas.
- O merge local da `dev` (`4098f04`) ainda não foi enviado para a `logitech/alexsant22` no GitHub.
- PR pequeno à parte para o comentário do `BigDecimal.valueOf` em `ResultadoCalculo.java:22` (ponto do Murilo).

## Próximos passos
- Com o PR #171 aprovado e mesclado, avisar o Murilo para rodar `/sincronizar-quadro`.
- Cronometrar o ensaio de cada um (7.4 Alexandre, 7.1 Murilo, 7.7 Liliane) e preencher a seção 5 do roteiro.
- Gerar o PDF do Documento com `/documento` e seguir para o T46 (defesa) e o T47 (PR da `dev` para a `main`).
