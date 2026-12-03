---
data: 2026-12-03
autor: Alexandre Santos
assunto: ajustes da revisão do PR #169 (T43)
---

## Resumo
O Alexandre atualizou a `logitech/alexsant22` com a `dev` (chegou só o recado `inbox/murilo/...-pr-169.md`) e deu
push. A inbox do Alexandre e a do grupo não tinham recado pendente. O Murilo revisou o PR #169 (T43, seção 9 "Do
projeto ao código") e pediu alterações só de texto: ele conferiu que o código compila, que a suíte passa (208 de 208)
e que o lote de exemplo sai igual ao `saida_esperada.txt`.

Os seis itens pedidos foram feitos no `docs/Documento_de_Projeto.md`, no commit `1c33233`, com push para a
`logitech/alexsant22`:
1. **9.3.13 nova:** as constantes `public` `LATITUDE_MINIMA`, `LATITUDE_MAXIMA`, `LONGITUDE_MINIMA` e
   `LONGITUDE_MAXIMA` da `Posicao` (PR #125), que não estão na 2.2.2 nem no diagrama 3.3. Também ganhou uma linha na
   tabela da 9.2.
2. **9.4:** saiu a linha "Os perfis e os modais devolviam números soltos", que contradizia a 9.3.5.
3. **9.3.2:** entrou a alternativa descartada do JUnit, a biblioteca Maven do IntelliJ (PR #90).
4. **9.5:**
   - a linha do JUnit saiu da tabela e virou uma frase abaixo dela, citando o #90;
   - entrou a linha do `File` com `FileNotFoundException` (7.6), marcada como não usada, porque o cenário 6 não foi
     implementado;
   - a linha do `BigDecimal` passou a citar a RN 5, que aceita `double` e `BigDecimal` igualmente.
5. **Cabeçalho:** "versão de entrega da Etapa 1" passou a "Etapa 2".
6. **Alternativas descartadas** novas na 9.3.7, 9.3.8, 9.3.11 e 9.3.12.

Depois foi deixado um comentário no PR #169 com o que mudou em cada item, e a revisão do Murilo foi pedida de novo. O
pedido de revisão da Liliane continua aberto.

## Decisões tomadas
- **Atender os seis itens da revisão no mesmo commit, só no texto (Alexandre).** O Murilo pediu ajustes pequenos, e
  nenhum muda o código. Alternativa descartada: deixar os itens menores (3 a 6) para outro PR, o que exigiria mais
  uma rodada de revisão antes da entrega de 04/12.
- **As constantes da `Posicao` ficam `public` e só são documentadas (9.3.13).** Não há registro de por que ficaram
  `public`, e hoje só a própria `Posicao` as usa. Mudar o código está fora do T43. Alternativa descartada: torná-las
  `private` neste PR, o que misturaria código com o documento.
- **Origem das alternativas novas:**
  - as da 9.3.2, 9.3.11 e 9.3.12 vieram das descrições dos PRs #90, #133 e #145;
  - as da 9.3.7 (índices e motivos escritos direto no `interpretar`) e da 9.3.8 (ID escrito como veio, `007`) foram
    escritas pelo Claude a partir do código, porque não havia registro. Isso foi avisado no comentário do PR, para o
    Murilo conferir.

## Erros e rejeições da IA
Nenhum.

## Pendências
- O Murilo precisa revisar de novo o PR #169 e conferir os quatro textos sem registro: as alternativas da 9.3.7 e da
  9.3.8, o "por quê" da 9.3.13 e o `File` na 9.5.
- A revisão da Liliane no PR #169 continua pedida.
- Depois do merge, avisar o Murilo para rodar `/sincronizar-quadro`.
- Depois do merge, gerar de novo o `docs/Documento_de_Projeto.pdf` com `/documento` antes do T47, porque o PDF atual
  é de 27/11 e não tem a seção 9.
- Depois do merge, marcar o item da memória no checklist do PR.
- **Para o ensaio (T45):** com as constantes com nome, o cenário 7.1 (ferroviário) passa a cerca de 5 min 10 s pela
  conta da 7.13, acima do limite de 5 minutos. O Murilo sugeriu duplicar o `Rodoviario` e trocar os valores.

## Próximos passos
- Acompanhar a nova revisão do PR #169 e atender o que vier.
- Depois do merge: avisar o Murilo, gerar o PDF com `/documento` e seguir para o T45 (ensaio) e o T47.
