---
data: 2026-12-02
autor: Murilo Leandro
assunto: T41, stress test do lote (PR #145)
---

## Resumo
A sessão começou com a pergunta se a T41 dependia de alguma tarefa. Ela depende só da T34 e da T35, já concluídas. O
Murilo aprovou um plano, e o Claude escreveu os testes e os arquivos do lote e abriu o **PR #145** para a `dev`, com o
Alexandre como reviewer. `LogiTech/src` não mudou.

- **`ProcessadorDeLoteTest`:** 3 testes novos da 8.4: `LINHA<n>` depois de linhas em branco, lote só com inválidas de
  todos os motivos e distância de 1.000.000 km.
- **`LogiTech/lote/entrada.txt` e `saida_esperada.txt`:** 51 linhas (16 válidas, 32 rejeitadas e 3 em branco). O ID de
  cada linha com ID legível é o número da linha física. O esperado foi calculado pelas fórmulas da RN antes de rodar o
  programa.
- **`.gitattributes`:** `LogiTech/lote/*.txt text`.
- **Conferência:** 162 testes passando. A saída da `Main` é idêntica à esperada no `fc` e no `diff`, e a do
  `executar.cmd`, no `diff`. A entrada vazia dá só `RELATORIO;0,00;0,00;0,00;0;0`.

O quadro foi sincronizado (`s-202612030234`): T37 em Concluído (PR #144 mesclado) e T41 em "Em PR".

## Decisões tomadas
- **Comparação por arquivos, com `fc`/`diff` (8.1).** Alternativa descartada: um teste JUnit que lê os arquivos, porque
  não passaria pela `Main` nem pelo `<`, que é o que a banca usa.
- **Arquivos em `LogiTech/lote/`, com a quebra de linha do sistema.** Assim ela fica igual à do `println`. Sem a regra do
  `.gitattributes`, o `diff` poderia acusar todas as linhas.
- **`Main` sem mudança, apesar do tempo com 100 mil linhas.** A base da banca tem volume reduzido, e o critério é a
  passagem única O(n). Alternativa descartada: juntar a saída num `StringBuilder`, que não aparece nos slides e mudaria o
  passo 9 da 6.1.
- **Teste do `Infinity` fora do PR por enquanto.** Espera a resposta da Liliane. Pela RN 6, a base secreta vai até
  1.000.000 km, então o caso não aparece nela.

**Desempenho medido** (mediana de 3, com o início da JVM e a saída em arquivo): 1 mil linhas em 1,0 s, 10 mil em 1,6 s e
100 mil em 5,1 s. Com 100 mil, processar levou de 2,3 a 2,9 s, e imprimir, de 1,3 a 1,9 s.

## Erros e rejeições da IA
- **Erro (hipótese):** na sessão da T33 à T35, o Claude suspeitou que o `println` linha a linha era a causa dos 11 a 13 s
  com 100 mil linhas, sem medir. A medição desta sessão mostrou que processar pesa mais que imprimir. Os 11 a 13 s não se
  repetiram, e o motivo não foi identificado. Correção: medir as três etapas separadas antes de propor mudança na `Main`.

Nenhuma rejeição: o Murilo aprovou o plano sem mudanças.

## Pendências
- **Alexandre:** revisar o PR #145.
- **Liliane:** responder em `inbox/grupo/2026-12-02-de-murilo-distancia-enorme-infinity.md` (prazo 03/12). Com a resposta,
  falta o teste da distância `1.7e308` no `ProcessadorDeLoteTest`. O título do #145 não tem `(parcial)`, então o merge
  conclui a T41 no quadro mesmo sem esse teste.
- **T32 (Liliane):** ainda em "A fazer", sem commit enviado na branch. Dela dependem a T36 e a T40, e por elas a T43, a
  T45, a T46 e a T47.
- **T43 ("Do projeto ao código"):** anotar a pasta `LogiTech/lote/`, que o Documento de Projeto não define.
- **Murilo:** a `SKILL.md` do `sincronizar-quadro` está alterada e sem commit na máquina dele. A sincronização desta
  sessão seguiu essa versão local.
- **Quadro:** a gravação avisou que pessoas de fora da organização do Murilo podem abrir o artefato. A lista de
  compartilhamento não foi conferida.

## Próximos passos
- Murilo: depois do merge do #145, rodar `/sincronizar-quadro` e fazer a **T42** (`COMO_EXECUTAR.md`). Comandos já
  conferidos, dentro de `LogiTech/` e pelo `cmd`, com o `src` compilado em `out`:
  - `java -cp out br.edu.ifsp.logitech.Main < lote\entrada.txt > out\saida_obtida.txt`
  - `fc lote\saida_esperada.txt out\saida_obtida.txt`
  - `.\executar.cmd lote\entrada.txt` (no terminal do Claude, o `cmd` não achou o script sem o `.\`)
- Na T42, falta conferir o "Redirect input from" do IntelliJ (7.13).
- Não dar push da T42 antes do merge do #145, porque as duas saem da mesma branch.
- Entrega da Etapa 2 em 04/12.
