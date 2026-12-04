# Divisão do projeto entre os 3 (T01)

**Status:** redistribuída em 2026-11-14 (PR #17) e ajustada em 2026-11-16, quando os cartões da Etapa 1 em
"A fazer" foram divididos em partes iguais (ver "Ajuste de 2026-11-16"). **Em 2026-12-01, os cartões da Etapa 2 que
faltam foram redistribuídos por cadeia de dependência** (ver "Redistribuição de 2026-12-01 (Etapa 2)"); essa seção vale
sobre as anteriores para os cartões que ela cita. A divisão original (2026-11-10, PR #14) está resumida em
"Histórico", no fim deste arquivo.
**Autor:** Murilo, com o Claude. **Data:** 2026-11-10, revisada em 2026-11-14, em 2026-11-16 e em 2026-12-01.

## O que foi dividido

Os **43 cartões em aberto** do quadro: de T04 a T47, sem o T07. Ficaram de fora os cartões já concluídos:

- **T01** (esta divisão), **T02** (formato do Documento de Projeto), **T03** (aviso da regra dos 5 minutos) e
  **T07** (análise do problema), todos do Murilo.

Resultado em 2026-11-14: **Murilo 14, Alexandre 15, Liliane 14.** Depois do ajuste de 2026-11-16: **Murilo 14,
Alexandre 12, Liliane 17.**

## Critério: quem trava a cadeia são o Murilo e o Alexandre

Quase todo cartão está numa cadeia de dependências (campo `dependeDe` do quadro). A divisão segue duas regras:

- **Murilo e Alexandre** ficam com os cartões que travam outros cartões, que formam a "espinha" do projeto: o
  documento da Etapa 1 e o código de produção.
- **Liliane** fica com os cartões **independentes** e com os do **fim da cadeia**, que dependem do trabalho do Murilo e do
  Alexandre e só travam outros cartões dela.

Na divisão de 2026-11-14, **nenhum cartão do Murilo ou do Alexandre dependia de um cartão da Liliane**. Os
pré-requisitos dos cartões dela são do Murilo, do Alexandre ou dela mesma (T37 a T40 → T45 → T46, e T42, T43 e T44 →
T47).

**Exceção desde 2026-11-16, só na Etapa 1:** o T16 da Liliane trava o T17 do Murilo, e o T18 dela trava o T20 do
Murilo. Na Etapa 2 o critério continua valendo.

**Desde 2026-12-01, este critério não vale mais para a Etapa 2:** os cartões que faltam seguem a regra da cadeia
inteira (ver "Redistribuição de 2026-12-01 (Etapa 2)").

## Cartões de cada um

### Murilo (14)

| Cartão | Título | Etapa | Área |
|---|---|---|---|
| T12 | Fluxo: processamento de uma linha do lote | 1 | Documento |
| T13 | Fluxo: troca de perfil em tempo de execução | 1 | Documento |
| T17 | Cenários de evolução 9 a 12 | 1 | Documento |
| T19 | Plano de testes | 1 | Documento |
| T20 | Revisão cruzada e entrega da Etapa 1 | 1 | Entrega |
| T21 | Configurar o projeto: Main clássica, pacotes e JUnit | 2 | Implementação |
| T22 | Camada de entrada: ler System.in | 2 | Implementação |
| T23 | Interpretar as linhas e criar os objetos | 2 | Implementação |
| T24 | Validação de encomendas | 2 | Implementação |
| T29 | Arredondamento | 2 | Implementação |
| T33 | Relatório consolidado em uma passagem O(n) | 2 | Implementação |
| T34 | Saída no formato exato, com vírgula decimal | 2 | Implementação |
| T35 | Tratar linha inválida sem interromper o lote | 2 | Implementação |
| T41 | Simular o stress test com java Main < entrada.txt | 2 | Testes |

### Alexandre (12)

| Cartão | Título | Etapa | Área |
|---|---|---|---|
| T08 | Catálogo de classes e interfaces | 1 | Documento |
| T10 | Estratégia de resolução dos pontos de variação | 1 | Documento |
| T11 | Padrões escolhidos e descartados | 1 | Documento |
| T14 | Fluxo: mudança de status e avisos | 1 | Documento |
| T15 | Cenários de evolução 1 a 4 | 1 | Documento |
| T25 | Modais rodoviário, aéreo e aquaviário | 2 | Implementação |
| T26 | Valores base de frete, tempo e CO₂ | 2 | Implementação |
| T27 | Sobretaxa de carga pesada em um único ponto | 2 | Implementação |
| T28 | Perfis de precificação e troca em execução | 2 | Implementação |
| T30 | Status do transporte e transições | 2 | Implementação |
| T32 | Avisos automáticos aos interessados | 2 | Implementação |
| T36 | Encapsulamento: atributos private e getters seguros | 2 | Implementação |

### Liliane (17)

| Cartão | Título | Etapa | Área | Depende de |
|---|---|---|---|---|
| T04 | Atualizar a branch e ler o projeto de exemplo | 1 | Organização | — |
| T05 | Conferir se o diagrama Mermaid do exemplo renderiza | 1 | Organização | — |
| T06 | Confirmar com o professor o que as aulas 8 e 9 permitem | 1 | Organização | — |
| T09 | Diagrama de classes UML | 1 | Documento | T08 (Alexandre, concluído) |
| T16 | Cenários de evolução 5 a 8 | 1 | Documento | T15 (Alexandre) |
| T18 | Conferir se cada cenário cabe em 5 minutos | 1 | Documento | T15 (Alexandre), T16 (Liliane), T17 (Murilo) |
| T31 | Rastreamento do transporte | 2 | Implementação | T30 (Alexandre) |
| T37 | Testes dos cálculos com o gabarito | 2 | Testes | T26, T27, T28 (Alexandre), T29 (Murilo) |
| T38 | Testes de borda da validação | 2 | Testes | T24, T35 (Murilo) |
| T39 | Teste da troca de perfil em execução | 2 | Testes | T28 (Alexandre) |
| T40 | Teste dos avisos automáticos | 2 | Testes | T32 (Alexandre) |
| T42 | COMO_EXECUTAR.md | 2 | Entrega | T41 (Murilo) |
| T43 | Documento de Projeto revisado: Do projeto ao código | 2 | Entrega | T36 (Alexandre) |
| T44 | Relatório de uso de IA (máx. 3 páginas) | 2 | Entrega | — |
| T45 | Ensaiar a implementação ao vivo de cenários de evolução | 2 | Defesa | T37 a T40 (Liliane) |
| T46 | Preparar a defesa oral individual | 2 | Defesa | T43, T45 (Liliane) |
| T47 | PR da dev para a main e conferência da entrega final | 2 | Entrega | T41 (Murilo), T42 a T44 (Liliane) |

## Trocas de dono em relação à divisão de 2026-11-10

| De → Para | Cartões | Por quê |
|---|---|---|
| Liliane → Alexandre | T08, T10, T15 | Cada um vinha logo antes de um cartão do Alexandre (T09, T11, T16). O T09 e o T16 passaram para a Liliane em 2026-11-16 |
| Liliane → Alexandre | T25, T26, T27, T28 | Núcleo do cálculo, que trava o T33 e os testes |
| Liliane → Murilo | T13, T20, T29 | O T13 vem depois do T12, o T20 é a revisão cruzada da Etapa 1, e o T29 está ligado à saída do T34 |
| Alexandre → Liliane | T06, T31, T40, T43, T44, T45, T46 | Independentes ou no fim da cadeia |
| Murilo → Liliane | T38, T47 | No fim da cadeia |

Continuam com o dono anterior: T12, T17, T19, T21 a T24, T33 a T35 e T41 (Murilo); T09, T11, T14, T16, T18, T30, T32
e T36 (Alexandre); T04, T05, T37, T39 e T42 (Liliane).

**Nota (2026-11-16):** esta seção registra a divisão de 2026-11-14. O T09, o T16 e o T18, que aparecem aqui como
cartões do Alexandre, passaram para a Liliane em 2026-11-16 (ver "Ajuste de 2026-11-16").

## Ajuste de 2026-11-16: Etapa 1 em partes iguais

> Até o PR que corrigiu a data, esta seção se chamava "Ajuste de 2026-11-17". O ajuste foi feito em 2026-11-16; a
> data 17/11 era a de UTC. Os recados `inbox/ale/2026-11-17-de-murilo-etapa-1-em-partes-iguais.md` e
> `inbox/liliane/2026-11-17-de-murilo-novos-cartoes-da-etapa-1.md` mantêm o nome e citam esta seção pelo título antigo.

O Murilo pediu que os cartões da Etapa 1 em "A fazer" fossem divididos em partes iguais. Eram 10, e a divisão
estava em Alexandre 6, Murilo 3 e Liliane 1, com o T10 do Alexandre em andamento.

| Integrante | Cartões "A fazer" da Etapa 1 |
|---|---|
| Alexandre (3, mais o T10 em andamento) | T11, T14, T15 |
| Murilo (3) | T13, T17, T20 |
| Liliane (4) | T06, T09, T16, T18 |

Trocas de dono (todas do Alexandre para a Liliane):

| Cartão | Por quê |
|---|---|
| T09 | Só dependia do T08, já concluído, e pode começar na hora. O diagrama dá à Liliane uma visão do modelo inteiro para a defesa |
| T16 | Os cenários de evolução ficam um bloco para cada um: 1 a 4 com o Alexandre, 5 a 8 com a Liliane e 9 a 12 com o Murilo |
| T18 | Combina com o T45 (ensaiar os cenários ao vivo), que já é dela |

Ficam com o Alexandre o T11 e o T15, que vêm em sequência depois do T10, e o T14, que já tem com ele a decisão
pendente da operação rejeitada (`inbox/ale/2026-11-14-de-murilo-operacao-rejeitada-no-t14.md`). A Liliane fica com 4
porque o T06 é pequeno, e o ajuste reduz o risco de ela chegar à defesa sem ter escrito o documento da Etapa 1.

- **Alternativa descartada:** o T18 com o Murilo, que faz o T17 e o T20 em seguida (Alexandre 3, Murilo 4, Liliane 3).
  A Liliane travaria só o T17, mas ficaria com menos documento da Etapa 1.
- **Consequência:** o critério de 2026-11-14 deixa de valer na Etapa 1 (ver "Critério"). No total do projeto, a
  Liliane passa a ter mais cartões (17) que o Murilo (14) e o Alexandre (12). A Etapa 2 não foi redistribuída.

## Redistribuição de 2026-12-01 (Etapa 2)

**Autor:** Murilo, com o Claude. **Vale depois da aprovação do Alexandre e da Liliane no PR.**

### Por que

Faltando 3 dias para 04/12, o código da Etapa 2 parou em dependências cruzadas:

- o resto do T28 (Alexandre) esperava o `Transporte` (T31, Liliane) e o `ResultadoCalculo` (T29, Murilo);
- o T32 (Alexandre) esperava a `Posicao` (T31, Liliane);
- o T31 não tinha começado, e o T29 estava sem data.

Nenhuma branch tinha código além da `dev`.

### Regra

**Um cartão que pararia no meio esperando o cartão de outra pessoa fica com a mesma pessoa.** Cada integrante recebe
uma cadeia inteira e não espera ninguém. A regra de 2026-11-14 ("Critério", acima) deixa de valer para a Etapa 2.

### Cartões que faltam

| Integrante | Cartões | Cadeia |
|---|---|---|
| **Liliane** (6) | T29, T31, T32, T28, T39, T40 | Cálculo final e transporte: tudo que o `Transporte` usa |
| **Murilo** (6) | T35, T34, T33, T37, T41, T42 | Lote e saída: do laço do `ProcessadorDeLote` até o stress test |
| **Alexandre** (7) | T38, T44, T43, T36, T45, T46, T47 | Testes do que já está na `dev`, documentos, entrega e defesa |

A ordem de cada linha é a ordem sugerida. Os cartões da Etapa 2 já concluídos não mudam de dono: T21 a T24 (Murilo) e
T25 a T27 e T30 (Alexandre). A parte de perfis do T28, que o Alexandre já entregou no PR #96, fica registrada com ele.

### Por que as cadeias ficaram assim

- **O `Transporte` é o centro.** Ele usa `Posicao`, `Aviso`, `InteressadoEmStatus`, `InteressadoEmPosicao` e
  `ResultadoCalculo`, e o `trocarPerfil` (o que falta do T28) é um método dele. Por isso o T28, o T29, o T31 e o T32
  ficam com uma pessoa só, junto com os testes dessas classes (T39 e T40).
- **Inversão pedida pelo Murilo:** a primeira proposta dava essa cadeia ao Alexandre e o fechamento à Liliane. O Murilo
  pediu para inverter as duas listas, com o T28 indo para a Liliane. Assim a Liliane, que só tinha o T31 de código de
  produção, passa a escrever a maior parte do código que falta. O Alexandre, líder do projeto, que já escreveu o núcleo
  (T25 a T28 e T30), fica com o fechamento.
- **Testes com quem escreve o código:** o T39 e o T40 vão com a cadeia do transporte, e o T37 vai com o lote (o
  `RelatorioTest` é do Murilo).
- **T38 sem dependência:** na divisão de 2026-11-14 o T38 dependia do T24 e do T35. Pelo escopo novo, ele testa no
  nível do `InterpretadorDeLinha` e da `FabricaDeCodigos`, que já estão na `dev` (T23 e T24), então a dependência do
  T35 some. As **linhas completas de saída** da 8.3 dependem do `FormatadorDeSaida` e ficam no T34 e no T41 (Murilo).
  Dois exemplos são `REJEITADA;LINHA<n>;formato invalido` e `VALIDA;7;3,40;2,50;0,00` com distância `-0.0`. Na
  sincronização do quadro, o `dependeDe` do T38 fica vazio.
- **T42 com o Murilo:** o `COMO_EXECUTAR.md` usa o comando conferido no stress test (T41).
- **Fechamento com o Alexandre, líder do projeto desde o começo:** o T36, o T43, o T44, o T45, o T46 e o T47 fecham a
  entrega. Por decisão do Murilo, ficam com o Alexandre porque ele lidera o projeto desde o início e já revisa todos os
  PRs. O T36, o T45, o T46 e o T47 dependem de todo o código na `dev`. São o fim do projeto, e não uma parada no meio
  da cadeia. O T38, o T44 e o T43 começam na hora.

### Trocas de dono

| De → Para | Cartões |
|---|---|
| Alexandre → Liliane | T28, T32 |
| Murilo → Liliane | T29 |
| Liliane → Murilo | T37, T42 |
| Liliane → Alexandre | T38, T43, T44, T45, T46, T47 |

Continuam com o mesmo dono: T31, T39 e T40 (Liliane); T33, T34, T35 e T41 (Murilo); T36 (Alexandre).

### Único ponto compartilhado: o `ResultadoCalculo` (T29)

O lote do Murilo também usa o `ResultadoCalculo` (`Relatorio`, `FormatadorDeSaida` e o cálculo das linhas válidas).
Para ninguém ficar parado:

- a Liliane **começa pelo T29**, num PR pequeno (`ResultadoCalculo`, `arredondar` e `Encomenda.calcular(perfil)`, com
  os testes);
- o Murilo **começa pela parte do lote que não usa o `ResultadoCalculo`**: o T35 (o laço, as linhas em branco e as
  rejeitadas) e o `formatarRejeitada` do T34. Quando ele chegar às linhas válidas, o T29 já deve estar na `dev`.

**Risco:** a cadeia da Liliane é a maior (cerca de 10 classes, com os testes), e é dela que sai o T29. Se o T29
atrasar, o Murilo fica parado nas linhas válidas.

### O que cada cartão entrega

As seções citadas são do `docs/Documento_de_Projeto.md`.

**Liliane**

| Cartão | O que entrega |
|---|---|
| T29 | `ResultadoCalculo` (`model.calculo`): frete, tempo e CO₂ finais, arredondados no construtor; getters; `public static arredondar(valor)`, único ponto do arredondamento, HALF_UP com 2 casas (2.1.2; o 1,005 → 1,01 decide o método, porque a média do gabarito dá 79,87 com qualquer um). `Encomenda.calcular(perfil)`. Testes: `ResultadoCalculoTest` e os valores finais do gabarito no `EncomendaTest` (8.2) |
| T31 | `Posicao` (`posicaoValida`, `mesmaPosicao`, getters) e `Transporte` (status começando em `Aguardando`, posição ausente, perfil vigente igual ao pedido; `iniciarTransito`, `entregar` e `atualizarPosicao` → `boolean`). Testes: `PosicaoTest` e a parte de status e posição do `TransporteTest` (2.2.2, 6.3, 8.5). As listas de interessados passaram para o T32 em 2026-12-02 (ver "Histórico") |
| T32 | `Aviso` imutável, `InteressadoEmStatus`, `InteressadoEmPosicao`, `CentralDeControle`, `AuditoriaAmbiental` e `Cliente`; no `Transporte`, as duas listas de interessados, adicionar e remover interessado e o envio do `Aviso` só quando o valor muda. Texto do log e da mensagem decidido no T32 (proposta da mesa): `STATUS \| encomenda 1 \| EM_TRANSITO \| posicao -23.5, -46.6`, `... \| sem posicao` sem posição, `POSICAO \| ...` no aviso de posição e, no cliente, `Encomenda 1: status EM_TRANSITO`. Testes: `AvisoTest`, `CentralDeControleTest`, `ClienteTest`, `AuditoriaAmbientalTest` e, no `TransporteTest`, os avisos do `Transporte` e o "nenhum interessado recebe aviso" de toda rejeição da 8.5 (2.2.4, 6.3) |
| T28 | O que falta: `trocarPerfil(perfil)` → `boolean`, perguntando `permiteTrocaDePerfil()` ao status; `simular(perfil)` e `calcularAtual()`, que só chamam `encomenda.calcular(...)` (6.2) |
| T39 | Tabela da 8.6 no `TransporteTest`: 1445,00 → 2380,00 → 1870,00, rejeição em `ENTREGUE`, simular sem mudar o vigente, nenhum aviso, dois transportes independentes |
| T40 | `AvisosTest` com os 7 passos da 8.7 (35,65 do perfil vigente na auditoria), dois transportes entregues (98,20), interessado removido, cópias e aviso imutável |

**Murilo**

| Cartão | O que entrega |
|---|---|
| T35 | `ProcessadorDeLote.processar(linhas)` com laço único: linha em branco ignorada, rejeição como `REJEITADA;<id ou LINHA<n>>;<motivo>`, nenhuma exceção sai do lote (6.1) |
| T34 | `FormatadorDeSaida` (`view`): `formatarValida`, `formatarRejeitada` e `formatarRelatorio`; `numero(valor)` privado, único `String.format` em `pt-BR`; `-0,00` sai `0,00` (RN 11). Começa pelo `formatarRejeitada` |
| T33 | `Relatorio` (`model.lote`): `registrarValida(resultado)`, `registrarRejeitada()`, `getTempoMedio()` (0 sem válidas, arredonda só no fim), getters; o processador calcula as válidas com `encomenda.calcular(encomenda.getPerfil())` |
| T37 | `RelatorioTest` (11220,50 / 55,18 / 444,35 / 3 / 0 e tempo médio 0 sem válidas) e conferência de que toda a 8.2 ficou coberta depois do T29 |
| T41 | `ProcessadorDeLoteTest` com a tabela da 8.4 e um `entrada.txt` rodado com `java -cp out br.edu.ifsp.logitech.Main < entrada.txt` |
| T42 | `docs/COMO_EXECUTAR.md`: compilar, rodar com arquivo de entrada (`executar.cmd` e o comando com `-cp out`) e rodar os testes com o JUnit de `LogiTech/lib` |

**Alexandre**

| Cartão | O que entrega |
|---|---|
| T38 | Conferir as tabelas da 8.3 contra o `InterpretadorDeLinhaTest` e o `FabricaDeCodigosTest` e acrescentar os casos que faltarem, no nível do interpretador e da fábrica (identificador e motivo da `Rejeicao`, valores da `Encomenda`). As linhas completas de saída ficam no T34 e no T41 |
| T44 | Relatório de uso de IA (no máximo 3 páginas), a partir de `docs/relatorio_ia_notas.md`, com pelo menos 3 erros e 1 rejeição |
| T43 | Seção "Do projeto ao código", com as mudanças de rumo anotadas nas memórias (`Encomenda` sem `calcular` provisório, `KG_POR_TONELADA`, privados e constantes do PR #102, `007`/`+7`, `requireNonNull`, listas de interessados do `Transporte` entregues com o T32 e não com o T31) e as que vierem dos outros PRs |
| T36 | Revisão final de encapsulamento em todas as classes: atributos `private`, getters sem estado mutável, nada de `enum`, `Map`, `Set` ou `instanceof` fora da entrada (conferência da skill `/padrao-codigo`) |
| T45 | Coordenar o ensaio: cada um dos três faz um cenário da seção 7 em até 5 minutos |
| T46 | Coordenar a preparação da defesa oral individual |
| T47 | PR da `dev` para a `main` e conferência da entrega final. Como ele é o autor, os reviewers são a Liliane e o Murilo |

### Alternativa descartada

A cadeia do transporte com o Alexandre e o fechamento com a Liliane, que foi a primeira proposta. Também deixava
cada um com uma cadeia inteira, mas a Liliane chegaria à defesa sem nenhuma classe de produção, e os cartões finais
sairiam do líder do projeto. O Murilo pediu a inversão.

## Distribuição

Contagem depois do ajuste de 2026-11-16 (a de 2026-11-14 entre parênteses, quando mudou).

| Medida | Murilo | Liliane | Alexandre |
|---|---|---|---|
| Cartões da divisão | 14 | 17 (14) | 12 (15) |
| Etapa 1 (documento, sem código) | 5 | 6 (3) | 5 (8) |
| Etapa 2 (código, testes, entrega, defesa) | 9 | 11 | 7 |
| Cartões de código (Implementação) | 8 | 1 | 7 |
| Cartões de testes | 1 | 4 | 0 |
| Cartões de entrega e defesa (Etapa 2) | 0 | 6 | 0 |
| Já concluídos | T01, T02, T03, T07, T12, T19 | T04, T05 | T08 |

Pontos de atenção:

- **A Liliane tem só um cartão de código de produção (T31).** Na defesa individual ela precisa alterar o código ao
  vivo. Os testes (T37 a T40), o T43 ("Do projeto ao código") e o ensaio (T45) dão a ela contato com o código de
  todos, e a regra "todos precisam entender tudo" continua valendo. Desde 2026-11-16 ela também escreve partes do
  documento da Etapa 1 (T09 e T16). **Desatualizado desde 2026-12-01:** a Liliane passou a ter a cadeia do transporte
  (T28, T29, T31 e T32), com a maior parte do código de produção que falta (ver "Redistribuição de 2026-12-01 (Etapa
  2)").
- **O Alexandre concentrava a Etapa 1** (8 cartões até 27/11). O ajuste de 2026-11-16 passou 3 deles para a
  Liliane. Ele também saiu dos cartões finais (T43 a T46), que antes acumulavam a carga dele em 04/12, somada à
  revisão de todos os PRs. **Desatualizado desde 2026-12-01:** os cartões finais (T36, T43 a T47) voltaram para o
  Alexandre, líder do projeto (ver "Redistribuição de 2026-12-01 (Etapa 2)").
- **T35:** continua com o Murilo, como o Alexandre decidiu na revisão do PR #14. Tratar linha inválida faz parte
  da camada de entrada e validação.
- **T08:** as duas dúvidas do recado `inbox/liliane/2026-11-10-de-murilo-t07-pronto-para-o-t08.md` (onde ficam a
  sobretaxa e o arredondamento) e os dois pontos do comentário do PR #16 (quem guarda o modal e o CO₂ no aviso)
  passam para o Alexandre, junto com o cartão.
- **O Alexandre é revisor de todos os PRs** do grupo, e **o Murilo é o único que roda `/sincronizar-quadro`**:
  trabalho extra que não aparece nos cartões.

## Cartões que os três executam

Quatro cartões valem para os três, mas o quadro aceita um responsável só. O responsável **coordena e confere** que
os três fizeram:

- **T04** (Liliane): cada um atualiza a própria branch e lê `contexto/projeto-exemplo.md`.
- **T20** (Murilo): revisão cruzada do documento. Cada um lê as partes dos outros e confirma que entende tudo.
- **T45** (Alexandre desde 2026-12-01; antes, Liliane): cada um ensaia um cenário de evolução em até 5 minutos.
- **T46** (Alexandre desde 2026-12-01; antes, Liliane): cada um prepara a própria defesa oral.

## Como as partes se encontram

- **Documento de Projeto (Etapa 1):** cada cartão tem um responsável que consolida e padroniza o texto. Quem tem o
  código de uma parte confere a descrição dela no catálogo, nos fluxos e nos cenários.
- **Interfaces:** `Modal` e `Perfil` (Alexandre, T08 e T25 a T28) são usados pelo transporte (Alexandre) e criados pela
  entrada (Murilo). Essas interfaces são combinadas entre os 3 no T08, antes de qualquer código.
- **Ordem de dependência:** o T07 (concluído) destrava o T08 (Alexandre), que destrava T09, T10, T12 e T19. O T21
  (Murilo) é a raiz de todo o código da Etapa 2 e só começa depois do T20 (Murilo). Os cartões da Liliane começam
  quando os pré-requisitos dela estão concluídos; vale ela acompanhar esses cartões e combinar os prazos na inbox.

## Decisão e alternativa descartada

- **Escolhida (2026-11-14):** o Murilo e o Alexandre ficam com a espinha da cadeia de dependências, e a Liliane com
  os cartões independentes e os do fim da cadeia, que nunca travam os outros dois.
- **Descartada:** a leitura estrita, em que a Liliane fica só com os cartões que não dependem de nenhum outro e que
  nenhum outro espera (T04, T05, T06, T31 e T46). Seriam 5 cartões para ela e 38 para os outros dois.
- **Substituída:** a divisão por fatias verticais de 2026-11-10 (ver "Histórico").

## Histórico

- **2026-11-10 (PR #14):** divisão por **fatias verticais**, uma parte do sistema por pessoa, de ponta a ponta, com 15
  cartões para cada um: Liliane com o cálculo (modais, perfis, sobretaxa, arredondamento), Alexandre com a vida do
  transporte (status, rastreamento, avisos) e Murilo com a entrada, a validação, o relatório e a saída. Naquela
  divisão, a alternativa descartada foi a divisão por tipo de trabalho (um escreve, um programa, um testa).
- **2026-11-14 (PR #17):** redistribuição pelo critério da cadeia de dependências, descrito acima.
- **2026-11-16:** os 10 cartões da Etapa 1 em "A fazer" divididos em partes iguais. T09, T16 e T18 passam do
  Alexandre para a Liliane (ver "Ajuste de 2026-11-16").
- **2026-12-01:** os 19 cartões da Etapa 2 que faltam são redistribuídos por cadeia inteira de dependência: Liliane 6,
  Murilo 6, Alexandre 7 (ver "Redistribuição de 2026-12-01 (Etapa 2)").
- **2026-12-02 (revisão do PR #114):** uma tarefa por PR. As duas listas de interessados do `Transporte` e o envio
  do `Aviso` passam do T31 para o T32, porque dependem das interfaces que o T32 cria. Assim o T31 fecha inteiro,
  sem ficar "parcial" até o T32. Alternativa descartada: manter as listas no T31 e deixar o cartão aberto até o T32.

## Situação e próximos passos

1. **Feito:** a divisão de 2026-11-14 foi aprovada no PR #17 e gravada no quadro.
2. **Feito (2026-11-16):** o quadro já mostra a Liliane como responsável pelo T09, pelo T16 e pelo T18. O Alexandre e
   a Liliane receberam recados na inbox.
3. **Feito:** o ajuste de 2026-11-16 foi aprovado e está na `dev` (commits `dd6229d`, `d842d8a` e `c39c68b`).
4. Qualquer troca de dono daqui em diante é combinada na inbox e anotada neste arquivo.
5. **2026-12-01:** a redistribuição da Etapa 2 vai em PR para a `dev`, com o Alexandre e a Liliane como reviewers e
   prioridade máxima. Depois das duas aprovações, o quadro recebe os novos responsáveis.
