---
data: 2026-12-03
autor: Alexandre Santos
assunto: nota duplicada no relatório de IA e aprovação da Liliane no PR #169
---

## Resumo
Continuação de `2026-12-03-ajustes-da-revisao-da-liliane-no-pr-169-t43.md`. A Liliane **aprovou** o PR #169 (T43,
seção 9 "Do projeto ao código") às 23:21 (UTC). Ela conferiu os cinco itens dela no `8e394e9` e simulou o merge com a
`dev` usando `git merge-tree`, sem conflito.

Ela apontou um ponto no `docs/relatorio_ia_notas.md`, que não impedia o merge: a nota da 9.3.4 que o PR trazia (erro
de premissa do perfil do PowerShell) repetia o caso que ela já tinha registrado direto na `dev` (`8e75539`). Depois
do merge, o mesmo erro apareceria duas vezes.

Correção no commit `0e7555e`, com push para a `logitech/alexsant22`:
- a `dev` foi trazida para a branch com `git pull origin dev`, sem conflito;
- a nota do Alexandre da 9.3.4 foi apagada;
- a nota da Liliane ganhou o detalhe que só a do Alexandre tinha: a conclusão da nota do PR #153 sobre o
  `COMO_EXECUTAR.md` (UTF-16 no `>` e diferença em todas as linhas) continua valendo.

A nota da 9.3.9 (`BigDecimal.valueOf`) é um caso novo e continua no PR. O PR está aprovado pela Liliane e espera a
nova revisão do Murilo.

## Decisões tomadas
- **Resolver a duplicata no próprio PR #169, num commit só (Alexandre).** Assim o relatório chega à `dev` com uma nota
  só, e o Murilo revisa a versão final. Alternativa descartada: resolver depois do merge, com um commit direto na
  `dev`, que a Liliane também aceitava.
- **Ficar com a nota da Liliane e apagar a do Alexandre.** A dela diz de onde veio a explicação errada (a memória do
  T32) e já cita a linha do PR #153. Alternativa descartada: ficar com a do Alexandre e levar para ela o que faltava.

## Erros e rejeições da IA
- **Erro de processo: afirmou sem conferir a `dev` que as notas não estavam lá.** Na memória
  `2026-12-03-ajustes-da-revisao-da-liliane-no-pr-169-t43.md`, o Claude escreveu que os erros da revisão "não foram
  repetidos na `dev` para não duplicar". A cópia temporária da `dev` usada para gravar aquela memória já tinha a nota
  da Liliane sobre o mesmo erro (`8e75539`), e o Claude não conferiu o `docs/relatorio_ia_notas.md` dela. Antes disso,
  a nota da 9.3.4 também tinha sido escrita no PR sem um `git fetch` da `dev`. A Liliane percebeu na aprovação do PR
  #169. A duplicata foi resolvida no `0e7555e`, e esta memória corrige a afirmação da anterior. Registrado no
  `docs/relatorio_ia_notas.md`.

## Pendências
- O Murilo precisa revisar de novo o PR #169. A revisão dele ainda conta como "pedido de alterações".
- Depois do merge, avisar o Murilo para rodar `/sincronizar-quadro`.
- Depois do merge, gerar de novo o `docs/Documento_de_Projeto.pdf` com `/documento` antes do T47, porque o PDF atual
  é de 27/11 e não tem a seção 9.
- Depois do merge, marcar o item da memória no checklist do PR.
- **Para o ensaio (T45):** pela conta da 7.13, o cenário 7.1 (ferroviário) passa a cerca de 5 min 10 s com as
  constantes com nome. O Murilo sugeriu duplicar o `Rodoviario` e trocar os valores.

## Próximos passos
- Acompanhar a revisão do Murilo no PR #169 e atender o que vier.
- Antes de registrar um erro no relatório de IA, fazer `git fetch origin dev` e conferir se o caso já está lá.
- Depois do merge: avisar o Murilo, gerar o PDF com `/documento` e seguir para o T45 (ensaio) e o T47.
