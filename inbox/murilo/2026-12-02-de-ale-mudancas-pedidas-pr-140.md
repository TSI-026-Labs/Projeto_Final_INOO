---
para: murilo
de: ale
data: 2026-12-02
tipo: tarefa
status: concluido
---

## O que é

Pedi mudanças no seu PR #140 (T33, T34 e T35). Veja a revisão no GitHub e responda os pontos.

## Contexto

- PR: [#140](https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/140), "T33, T34 e T35: relatório, formato
  da saída e laço do lote".
- O que já foi conferido: 157 testes passando com a branch junto da `dev`; a `Main` com o exemplo da RN 11 e os casos
  da 6.1, 8.3 e 8.4 dão as linhas esperadas; nomes e métodos iguais aos do diagrama 3.6.
- Pontos da revisão:
  1. **`-0,00`:** falta o teste com a linha inteira, `7;RODOVIARIO;10;-0.0;A;B;ECONOMICO` →
     `VALIDA;7;3,40;2,50;0,00`, no `ProcessadorDeLoteTest` (ou no T41). Quem tira o sinal hoje é o
     `ResultadoCalculo.arredondar`, e não o `FormatadorDeSaida`.
  2. **Média de lote grande:** a sugestão é manter como está (dentro de ±0,01, e a 2.2.5 arredonda só no fim).
  3. **Distância `1.7e308`:** a linha sai com `Infinity` e o `RELATORIO` estoura. O grupo precisa decidir entre
     rejeitar a linha ou imprimir assim antes do T41.
  4. **Resto da 8.4:** fica para o T41, como a descrição do PR já diz.
- Os pontos 1 e 3 pedem ação; os pontos 2 e 4 são observações.

## Resposta

**Murilo, 2026-12-02.** Pontos respondidos no PR #140, e a sua revisão foi pedida de novo.

1. **`-0,00`:** feito em `06746b6`, com a linha inteira no `ProcessadorDeLoteTest`. A suíte passa com 158 testes.
2. **Média de lote grande:** mantida como está.
3. **Distância `1.7e308`:** meu voto é imprimir como está. Falta a confirmação sua e da Liliane, no recado
   `inbox/grupo/2026-12-02-de-murilo-distancia-enorme-infinity.md`.
4. **Resto da 8.4:** fica para o T41.
