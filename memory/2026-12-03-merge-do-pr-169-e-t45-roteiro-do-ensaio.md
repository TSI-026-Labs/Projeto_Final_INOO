---
data: 2026-12-03
autor: Alexandre Santos
assunto: merge do PR #169 e T45, roteiro do ensaio (PR #171)
---

## Resumo
Continuação de `2026-12-03-nota-duplicada-no-relatorio-e-pr-169.md`.

**PR #169 (T43):**
- O Alexandre mesclou o PR na `dev` (merge commit `7f6f3c5`, 23:34 UTC) com a aprovação da Liliane.
- Antes do merge, o item da memória foi marcado no checklist do PR.
- A revisão do Murilo ficou registrada como "pedido de alterações", porque ele não revisou de novo depois do
  `1c33233`. Os seis itens dele tinham sido atendidos, e a Liliane conferiu isso.
- A `logitech/alexsant22` foi atualizada com `/atualizar-branch`, sem commit de merge, porque o Git só avançou a branch.

**T45 (coordenar o ensaio dos cenários de evolução):**
- Cada cenário da seção 7 foi aplicado numa cópia temporária da `dev` (`7f6f3c5`), um de cada vez.
- Em cada um, o `src` foi compilado, a `Main` rodou com as linhas de entrada e a suíte JUnit rodou inteira. A cópia
  foi descartada no fim.
- Todos funcionam como a seção 7 prevê, e as saídas conferem com as contas à mão.

| Cenário | Resultado |
|---|---|
| 7.1 | Duplicando o `Rodoviario`, sai `VALIDA;10;722,50;32,50;10,00` |
| 7.2 | `1615,00;20,53;27,90` |
| 7.4 | Teste mínimo: 0 mensagens fora da região, 1 ao entrar |
| 7.6 | 41 linhas em quatro classes. `RODO` e `R;RODO` funcionam, `AEREO;RODOVIARIO` é ignorado |
| 7.7 | Teste mínimo, com a mensagem do cliente `Encomenda 1: status CANCELADO` |
| 7.9 | `peso minimo` para 0,4 kg e `12,92;2,71;0,00` para 0,5 kg |
| 7.10 | `807,50` e `872,47`. **13 testes falham**, os de sobretaxa, como a 7.10 prevê |
| 7.11 | Piso de `50,00` e `2040,00;16,80;31,00` |
| 7.12 | O `lote/entrada.txt` com `,` gera saída igual ao `saida_esperada.txt`. **40 testes falham**, porque as entradas deles têm `;` |

O resultado virou o `docs/roteiro_do_ensaio.md`, com:
- a divisão dos cenários;
- os preparativos;
- as estimativas refeitas pelo método da 7.13;
- o passo a passo com o código que compilou, as entradas e as saídas;
- uma tabela de registro do tempo real.

O roteiro foi commitado (`532c4e4`), e o PR #171 foi aberto para a `dev`, com a Liliane e o Murilo de reviewers. Foram
para a `dev` (`3d5ee3b`) quatro recados:
- o cenário 7.1 para o Murilo;
- o cenário 7.7 para a Liliane;
- o `/sincronizar-quadro` do PR #171 aberto;
- o `/sincronizar-quadro` do PR #169 mesclado.

## Decisões tomadas
- **Mesclar o PR #169 com a aprovação da Liliane, sem a segunda rodada do Murilo (Alexandre).** Os itens do Murilo
  estavam atendidos e conferidos pela Liliane, e a entrega é em 04/12. Alternativa descartada: esperar a nova revisão
  do Murilo. O recado do merge avisa que, se ele achar algo, entra um PR de correção.
- **Escopo do T45: roteiro conferido no código para todos os cenários (Alexandre).** A seção 7 foi escrita antes do
  código, então cada passo foi testado na cópia da `dev`. Alternativas descartadas:
  - conferir só os cenários apertados (7.1, 7.4, 7.6, 7.7 e 7.11);
  - só dividir os cenários, sem conferir no código.
- **Divisão do ensaio pelos cenários apertados da 7.13 (Alexandre):**
  - Alexandre com a 7.4, o mais arriscado, que a 7.13 manda ensaiar primeiro;
  - Murilo com a 7.1, porque ele já tinha sugerido duplicar o `Rodoviario`;
  - Liliane com a 7.7, que ela escreveu no T16.

  Alternativa descartada: cada um ensaiar um cenário que não escreveu na Etapa 1.
- **7.1, 7.2 e 7.11 duplicando uma classe que já existe.** Com as constantes do PR #167, o ferroviário digitado do zero
  vai a cerca de 5 min 10 s. Duplicando o `Rodoviario`, cai para cerca de 3 min 30 s, e só os valores mudam.
  Alternativa descartada: digitar do zero, como a 7.1 descreve. O recado pede ao Murilo cronometrar as duas formas, se
  der tempo.
- **Testes mínimos da 7.4 e da 7.7 dentro do `TransporteTest`**, com o `novoTransporte()` que já existe, para caber
  melhor nos 5 minutos. Conferido: 210 de 210 passam com os dois. Alternativa descartada: uma classe de teste nova
  para cada cenário, que custa mais digitação.
- **O roteiro vai por PR, e os recados direto para a `dev`.** O roteiro é um documento novo em `docs/`, fora da exceção
  da inbox. Os recados têm o link do roteiro na branch do PR, para ninguém esperar o merge.

## Erros e rejeições da IA
- **Erro de código: números mágicos no código conferido da 7.6.** Na primeira passada, o Claude escreveu o laço da
  configuração na `FabricaDeCodigos` com `split(";", -1)` e `partes.length == 2`. Isso fere a regra da `/padrao-codigo`
  ("nenhum número mágico"), que tinha sido carregada no começo do T45. O próprio Claude percebeu antes de escrever o
  roteiro, refez a 7.6 com as constantes `MANTER_CAMPOS_VAZIOS` e `PARTES_DA_CONFIGURACAO` e conferiu de novo (208
  testes passam). A versão errada não chegou a nenhum arquivo do repositório. Registrado no
  `docs/relatorio_ia_notas.md`.

## Pendências
- **Ensaio cronometrado:** cada um faz o seu cenário e anota o tempo real na seção 5 do roteiro:
  - Alexandre: 7.4;
  - Murilo: 7.1 (recado `inbox/murilo/2026-12-03-de-ale-ensaio-cenario-7-1.md`);
  - Liliane: 7.7 (recado `inbox/liliane/2026-12-03-de-ale-ensaio-cenario-7-7.md`).

  O T45 só fecha com os três tempos. Se algum ficar longe da estimativa, a diferença vai para a seção 9 do Documento.
- **PR #171:** revisão da Liliane e do Murilo.
- **Quadro:** o Murilo precisa rodar o `/sincronizar-quadro` para o #169 mesclado e o #171 aberto.
- **PDF:** gerar de novo o `docs/Documento_de_Projeto.pdf` com `/documento` antes do T47, porque o PDF atual é de 27/11
  e não tem a seção 9.
- **Checklist do #171:** marcar o item da memória.

## Próximos passos
- O Alexandre cronometra a 7.4 com o roteiro e preenche a linha dele.
- Acompanhar a revisão do PR #171 e os tempos do Murilo e da Liliane.
- Gerar o PDF com `/documento` e seguir para o T46 (defesa oral) e o T47 (PR da `dev` para a `main`).
