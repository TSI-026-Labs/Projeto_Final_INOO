---
data: 2026-12-04
autor: Alexandre Santos
assunto: artefato da estrutura de pastas e da LogiTech arquivo por arquivo
---

## Resumo

Esta memória continua as duas anteriores da mesma sessão (`2026-12-04-correcoes-do-pr-181-no-pr-184.md` e
`2026-12-04-layout-dos-pdfs-no-pr-184.md`). O Alexandre pediu uma atividade fora do quadro Kanban: um artefato no
claude.ai que descrevesse a estrutura de pastas do projeto. Depois, pediu uma aba nova que explicasse cada arquivo da
`LogiTech/`.

- **Artefato:** "Estrutura do LogiTech", https://claude.ai/artifact/NqZHDREMKRTnEJqAucCbBY. É privado do Alexandre; para
  o grupo ver, ele precisa compartilhar pela página no claude.ai.
- **Aba "Estrutura do repositório" (`#estrutura`):**
  - uma barra com os 429 arquivos versionados divididos por pasta, contados com `git ls-files` na
    `logitech/alexsant22`, commit `a215931`. São 64 da `LogiTech/` e 301 (70%) da inbox e da memória;
  - a árvore navegável, com busca, abrir e fechar, e uma frase para cada pasta e arquivo;
  - um painel com o MVC e os padrões;
  - a tabela "Onde procurar o quê".
- **Aba "LogiTech arquivo por arquivo" (`#logitech`):**
  - o caminho de uma linha pelas seis classes (`Main` → `ProcessadorDeLote` → `InterpretadorDeLinha` →
    `Encomenda.calcular` → `Relatorio` → `FormatadorDeSaida`), com a conta da linha 1 do lote
    (`VALIDA;1;1445,00;23,33;31,00`);
  - cada arquivo da `LogiTech/` dividido em grupos, com para que serve e o que faz;
  - as fórmulas do `Modal`, as tabelas de constantes dos modais e dos multiplicadores dos perfis, e a ordem de
    validação do `InterpretadorDeLinha`;
  - a tabela dos testes por classe, que soma 208.
- **Fontes:** o Claude leu as 33 classes, os nomes dos métodos de teste, a base do lote, o `executar.cmd`, os arquivos
  do IntelliJ e o `docs/COMO_EXECUTAR.md`. Nada no repositório mudou. Para publicar, a página foi copiada por um momento
  para `LogiTech/out/` (ignorada pelo git), porque o cliente não anexa arquivos do scratchpad, e depois foi apagada.

## Decisões tomadas

- **Página própria (artefato), e não um arquivo no repositório.** O Alexandre pediu um artefato.
  - **Alternativa descartada:** um `.md` em `docs/`, que entraria por PR e misturaria a entrega com material de estudo.
- **Uma página com duas abas, e não dois artefatos.** A aba nova foi pedida como "uma aba". A troca de aba usa o
  `#hash` (`#estrutura` e `#logitech`), para cada aba ter um link próprio.
- **Inbox e memória sem listar arquivo por arquivo.** Na árvore, essas pastas aparecem com a contagem e a regra de nome,
  porque listar 301 recados e memórias esconderia a estrutura.

## Erros e rejeições da IA

- **Descrições de classes escritas por dedução (erro de documentação, percebido pelo próprio Claude).** Na primeira
  versão da árvore, o Claude descreveu as classes pelo nome, sem ler o código. Seis frases saíram erradas ou vagas.
  Por exemplo, a de `EmTransito` dizia que ela "aceita atualização de posição", mas quem trata a posição é o
  `Transporte`. As outras cinco eram `Status`, `Aguardando`, `Entregue`, `AuditoriaAmbiental` e `Cliente`; a do
  `.gitattributes` também estava errada. O Claude percebeu ao conferir o código antes de publicar e corrigiu as frases.
- **Conteúdo do lote descrito sem ler a base (erro de documentação, percebido pelo próprio Claude).** Na aba nova, o
  Claude escreveu que o `lote/entrada.txt` tinha "ID com zeros à esquerda". A base não tem esse caso. Ele percebeu ao
  ler o arquivo inteiro antes de publicar e reescreveu a descrição com os casos que existem.

## Pendências

- **PR #184** continua aberto e sem revisão. Depois do merge, o Murilo aprova o #181 e roda o `/sincronizar-quadro`.
- **Compartilhar o artefato** com a Liliane e o Murilo, se o Alexandre quiser. O Claude não consegue mudar quem vê.
- **O artefato não se atualiza sozinho.** As contagens e descrições são de 04/12 (commit `a215931`). Se o código mudar
  na defesa ou depois, a página precisa ser publicada de novo.

## Próximos passos

1. Acompanhar o #184 e, depois do merge, avisar o Murilo.
2. Usar a aba `#logitech` para estudar para a defesa, principalmente o caminho de uma linha e o fato de o `Transporte`
   não ser usado pelo lote.
