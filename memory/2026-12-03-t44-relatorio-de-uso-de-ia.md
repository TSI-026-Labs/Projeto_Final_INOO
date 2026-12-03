---
data: 2026-12-03
autor: Alexandre Santos
assunto: T44, relatório de uso de IA (no PR #171)
---

## Resumo
Continuação de `2026-12-03-merge-do-pr-169-e-t45-roteiro-do-ensaio.md`.

**T44 (relatório de uso de IA):**
- O relatório foi escrito em `docs/Relatorio_de_Uso_de_IA.md` a partir de `docs/relatorio_ia_notas.md`, que tinha 107
  erros e 32 rejeições até 03/12 (contados com `grep` na tabela).
- O PDF `docs/Relatorio_de_Uso_de_IA.pdf` foi gerado com o script da skill `/documento`
  (`node .claude/skills/documento/gerar_pdf.mjs <md> <pdf>`). A primeira versão deu 4 páginas. O texto foi enxugado e
  ficou com 3, o máximo do enunciado. As páginas não foram vistas pelo Claude, porque falta o `pdftoppm` na máquina.
- **Conteúdo:**
  - **Seção 1, como o projeto foi descrito à IA:** pelos arquivos lidos em cada sessão (`CLAUDE.md`, `contexto/`,
    Documento, `/padrao-codigo`, `memory/` e `inbox/`), e não por um prompt único.
  - **Seção 2, principais prompts:** uma tabela por tipo de pedido. A tabela "Prompts principais" das notas estava
    vazia, então só o "agora vamos fazer a t44" é literal, e as outras linhas resumem o que as memórias contam.
  - **Seção 3, cinco erros:**
    - interface `Interessado` grande demais (T08);
    - Template Method sem etapa abstrata (PR #18);
    - constante `SEPARADOR` contra a 4.2 e a 7.12 (PR #102);
    - `NumberFormatException` com `Infinity` no `arredondar` (PR #114);
    - teste `entregaAvisaAAuditoriaComOCo2DoPerfilVigente` sem troca de perfil (PR #151).

    Cada caso foi conferido no código atual da `dev`:
    - `InteressadoEmStatus` e `InteressadoEmPosicao`, e só a `CentralDeControle` implementa as duas;
    - etapas `protected abstract` na `Modal`, com a sobretaxa nela;
    - `split` sem `SEPARADOR` no `InterpretadorDeLinha`;
    - `Double.isFinite` no `ResultadoCalculo`;
    - o teste troca para `Rapido` e espera 35,65.
  - **Seção 4, duas rejeições:** `Perfil` só como classe abstrata virou interface com `PerfilPorMultiplicadores`
    embaixo (T08); testes no estilo das aulas trocados por JUnit 5 (T19).
  - **Seção 5:** uma conclusão curta.
- O `.md` e o PDF foram no commit `2b7cdb7`, enviado à `logitech/alexsant22`.
- O PR #171 ganhou o título "T45 e T44: roteiro do ensaio e relatório de uso de IA" e uma seção "T44" na descrição. O
  checklist ganhou o item da memória do T44.
- Foram para a `dev` (`7fdf1e0`) dois recados:
  - `inbox/murilo/2026-12-03-de-ale-sincronizar-quadro-t44-no-pr-171.md`, para o Murilo rodar o `/sincronizar-quadro`;
  - `inbox/liliane/2026-12-03-de-ale-t44-no-pr-171.md`, com o pedido de revisão.

## Decisões tomadas
- **O T44 entra no PR #171, junto com o T45 (Alexandre).** O GitHub só aceita um PR aberto por par de branches, e o
  #171 ainda estava aberto a partir da `logitech/alexsant22`. Alternativas descartadas:
  - uma branch `logitech/alexsant22-t44` com PR próprio, que fugiria da regra de uma branch fixa por integrante;
  - commitar e esperar o merge do #171 para abrir o PR do T44.
- **Só casos de projeto e de código no relatório.** O enunciado pede erros do tipo "violou restrição, modelo acoplado,
  código incorreto", e os de processo (git, datas, comandos) ficaram numa frase. Foi proposta do Claude, e o Alexandre
  pediu em seguida o PDF e o PR. Alternativa descartada: mostrar os números por integrante e os erros de processo,
  que gastariam espaço das 3 páginas.
- **Cabeçalho compacto, sem capa.** Uma capa como a do Documento de Projeto ocuparia uma das 3 páginas. Alternativa
  descartada: a capa do Documento, que tem logo, nomes e professor.
- **O PDF do relatório fica versionado em `docs/`, ao lado do `.md`,** como o do Documento de Projeto. Foi gerado com o
  mesmo script da skill `/documento`, chamado direto. A skill em si só trata do Documento.

## Erros e rejeições da IA
Nenhum.

## Pendências
- **PR #171 (T45 e T44):** falta a revisão da Liliane e do Murilo.
- **Prompts reais:** se alguém tiver prompts guardados, eles podem substituir as linhas resumidas da seção 2 do
  relatório. Os dois recados pedem isso. Se o texto mudar, é preciso gerar o PDF de novo e conferir que continua com 3
  páginas.
- **Conferir o PDF do relatório:** o Alexandre precisa abrir o PDF e olhar o layout, porque o Claude só contou as
  páginas.
- **Comentário do `arredondar` (`ResultadoCalculo.java:22`):** ainda diz que o `BigDecimal.valueOf` "parte do valor
  decimal que o double representa", a mesma frase corrigida na 9.3.9 no PR #169. Foi apontado no PR e no recado da
  Liliane, sem mudança de código.
- **Quadro:** o Murilo precisa rodar o `/sincronizar-quadro` para ligar o #171 ao cartão T44.
- **Vindas da sessão anterior:**
  - o ensaio cronometrado (Alexandre 7.4, Murilo 7.1, Liliane 7.7);
  - o PDF do Documento de Projeto com `/documento` antes do T47.

## Próximos passos
- Marcar no checklist do #171 o item "Memória da sessão do T44 salva".
- Acompanhar a revisão do #171.
- Cronometrar a 7.4.
- Gerar o PDF do Documento e seguir para o T46 (defesa oral) e o T47 (PR da `dev` para a `main`).
