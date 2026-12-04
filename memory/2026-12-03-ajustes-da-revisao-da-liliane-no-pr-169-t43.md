---
data: 2026-12-03
autor: Alexandre Santos
assunto: ajustes da revisão da Liliane no PR #169 (T43)
---

## Resumo
Continuação da sessão de `2026-12-03-ajustes-da-revisao-do-pr-169-t43.md`. Depois dos ajustes do Murilo (`1c33233`),
a Liliane revisou o PR #169 (T43, seção 9 "Do projeto ao código") e pediu alterações, todas no texto. Ela confirmou os
seis ajustes do Murilo e os quatro textos que não tinham registro (alternativas da 9.3.7 e da 9.3.8, o "por quê" da
9.3.13 e o `File` na 9.5).

Os cinco itens dela foram feitos no `docs/Documento_de_Projeto.md`, no commit `8e394e9`, com push para a
`logitech/alexsant22`:
1. **9.3.4:** o BOM do teste de 27/11 vinha do PowerShell aberto pelo Claude Code, que liga o UTF-8 sozinho, e não de
   um perfil do PowerShell na máquina da Liliane. Esse perfil não existe. O texto passou a ser o sugerido por ela.
2. **9.3.9:** o `BigDecimal.valueOf` parte do texto do `Double.toString` ("79.865"), e não do binário guardado
   (79,86499…), que é o que o `new BigDecimal(double)` usa. Por isso o 79,865 sai 79,87. O texto passou a ser o dela.
3. **9.3.1:** o `controller` tem a camada de entrada "menos a `Main` e o `FormatadorDeSaida`".
4. **Tabela da 9.2:** a linha da 9.3.5 diz "Constantes com nome nos modais e nos perfis" e cita os PRs #148 e #167.
5. **9.4:** "nasceu no T22".

No mesmo commit entraram duas notas no `docs/relatorio_ia_notas.md`. Depois foi deixado um comentário no PR com o que
mudou, e a revisão da Liliane foi pedida de novo. A do Murilo já estava pedida de novo desde o `1c33233`.

## Decisões tomadas
- **Usar os textos sugeridos pela Liliane nos itens 1 e 2 (Alexandre).** Ela conferiu na própria máquina (item 1) e
  explicou a diferença entre `valueOf` e `new BigDecimal(double)` (item 2), que é uma pergunta provável na defesa.
  Alternativa descartada: reescrever com outras palavras, o que pediria mais uma conferência dela.
- **Registrar também o erro do item 2 no relatório de IA (Alexandre).** A Liliane só pediu nota para o item 1, mas a
  explicação errada do `valueOf` também foi escrita pelo Claude no T43. Alternativa descartada: registrar só o item 1.
- **As duas notas vão no PR #169, e não direto na `dev`.** Elas tratam da revisão desse PR e entraram no mesmo commit
  das correções. Alternativa descartada: usar a exceção da inbox e da memória e mandar as notas direto para a `dev`,
  o que separaria a nota da correção.

## Erros e rejeições da IA
Os dois casos já estão no `docs/relatorio_ia_notas.md` do PR #169 (commit `8e394e9`). Não foram repetidos na `dev`
para não duplicar as linhas quando o PR for mergeado.
- **Erro de premissa (9.3.4):** o Claude atribuiu o BOM do teste de 27/11 a um perfil do PowerShell na máquina da
  Liliane, sem conferir. A nota do PR #153 sobre o `COMO_EXECUTAR.md` partia da mesma premissa; a conclusão dela
  (UTF-16 no `>` e diferença em todas as linhas) continua valendo. A Liliane percebeu na revisão.
- **Erro de documentação (9.3.9):** o Claude escreveu que o `BigDecimal.valueOf` "parte do valor decimal que o
  `double` representa", o que contradiz a 8.2. A Liliane percebeu na revisão. O comentário do `ResultadoCalculo` já
  estava certo e não mudou.

## Pendências
- O Murilo (ajustes do `1c33233`) e a Liliane (ajustes do `8e394e9`) precisam revisar de novo o PR #169.
- Depois do merge, avisar o Murilo para rodar `/sincronizar-quadro`.
- Depois do merge, gerar de novo o `docs/Documento_de_Projeto.pdf` com `/documento` antes do T47, porque o PDF atual
  é de 27/11 e não tem a seção 9.
- Depois do merge, marcar o item da memória no checklist do PR.
- **Para o ensaio (T45):** pela conta da 7.13, o cenário 7.1 (ferroviário) passa a cerca de 5 min 10 s com as
  constantes com nome. O Murilo sugeriu duplicar o `Rodoviario` e trocar os valores.

## Próximos passos
- Acompanhar as duas novas revisões do PR #169 e atender o que vier.
- Depois do merge: avisar o Murilo, gerar o PDF com `/documento` e seguir para o T45 (ensaio) e o T47.
