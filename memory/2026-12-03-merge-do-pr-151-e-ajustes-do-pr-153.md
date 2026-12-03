---
data: 2026-12-03
autor: Alexandre Santos
assunto: merge do PR #151 e ajustes do PR #153
---

## Resumo

Continuação de `memory/2026-12-03-bom-na-main-lerlinhas-e-pr-153.md` e da `-2`.

**PR #151 (T32, Liliane):** o Alexandre revisou de novo, depois do recado `inbox/ale/2026-12-03-de-liliane-ajustes-pr-151-prontos.md`.
- **O que mudou:** o `52faece` só altera o `entregaAvisaAAuditoriaComOCo2DoPerfilVigente` (`TransporteTest`), que
  agora chama `trocarPerfil(new Rapido())` em `EM_TRANSITO` antes de `entregar()` e espera 35,65 (passos 5 e 6 da
  8.7).
- **Conferência:** numa cópia temporária (cabeça do PR mesclada com a `dev`):
  - sem conflito, 189 testes passando e o lote igual à `saida_esperada.txt`;
  - a simulação da primeira revisão (`montarAviso` com o perfil pedido) agora derruba esse teste
    (`expected: <35.65> but was: <31.0>`);
  - por amostra, uma das 15 quebras da tabela da Liliane: a auditoria sem `contaParaAuditoria()` derruba 4 testes,
    como na tabela.
- **Desfecho:** aprovado no GitHub e mesclado na `dev` (merge `76c86cb`, com merge commit e sem apagar a branch).
- **Inbox (`2ae1687`):** o recado da Liliane foi fechado com a resposta, e o Murilo foi avisado para rodar o
  `/sincronizar-quadro` (`inbox/murilo/2026-12-03-de-ale-pr-151-mesclado-sincronizar-quadro.md`).
- A `logitech/alexsant22` foi atualizada com a `dev` (merge `d2a48ff`).

**PR #153 (BOM):** a Liliane pediu três ajustes em duas revisões.
1. O BOM estava gravado como caractere invisível no código.
2. A frase nova da seção 1 do `COMO_EXECUTAR.md` só valia num PowerShell configurado para UTF-8.
3. O commit da `/padrao-codigo` (`ed09b77`) tinha entrado num PR de outro assunto, contra a regra de uma tarefa por
   PR combinada na revisão do #114.

Correções:
- **`804fc75`, itens 1 e 2:**
  - A constante `BOM` da `Main` e as 5 strings do `MainTest` passaram a usar o escape `\uFEFF`, com a troca feita byte
    a byte.
  - A seção 1 do `COMO_EXECUTAR.md` usa o texto sugerido pela Liliane. O motivo para preferir o `cmd /c` passou a
    ser este: no PowerShell 5.1, o `>` grava a saída em UTF-16, e o `fc` acusa diferença em todas as linhas. O
    Claude confirmou num `powershell.exe -NoProfile` antes do commit (`FF FE`, 3112 contra 1555 bytes).
- **`148a37d`, item 3:** `git revert` do `ed09b77`.
- **`dfa41cd`:** o recado do BOM com o U+FEFF escrito como texto.
- **Na `dev`, `0cec9e8`:** as duas memórias do BOM corrigidas do mesmo jeito e dois erros novos no
  `docs/relatorio_ia_notas.md`.

Conferência do #153 com a `dev` atual: 193 testes, `-Xlint:all` sem aviso, lote igual ao gabarito e entrada com BOM
válida. Também foram feitos a resposta no PR (comentário 7367546184), a descrição atualizada e um novo pedido de
revisão à Liliane. O Murilo continua como reviewer.

## Decisões tomadas

- **Aprovar e mesclar o #151.** O único pedido da primeira revisão (CO₂ do perfil vigente sem cobertura) foi
  resolvido, e o item 2 (`1.0E-4` no log) ficou como estava, como o Alexandre tinha sugerido.
  - **Modo:** merge commit, sem apagar a branch, como no #148. Alternativa descartada: squash, que apagaria a
    história dos commits da Liliane.
- **Item 3 do #153 pela opção (a) da Liliane:** tirar a skill do PR com `git revert`, e não reescrever o histórico.
  - O `revert` não exige force push na branch que já está no PR.
  - A skill volta num PR próprio depois do merge do #153, porque cada integrante só tem uma branch.
  - Alternativas descartadas:
    - opção (b), manter a skill no #153 com título e descrição ajustados, o que fere a regra de uma tarefa por PR;
    - `git rebase` com force push para tirar o commit.
- **`startsWith` e `substring` aceitos pela Liliane,** por serem do mesmo tipo do `trim` e do `split` que o código já
  usa. Falta o Murilo.
- **Documento 7.13:** a frase "O BOM aparece sempre" com o `Get-Content` também não vale no 5.1 padrão. Não foi
  alterada agora e fica para o T43, junto com a mudança de rumo do BOM.

## Erros e rejeições da IA

Os dois casos abaixo já foram registrados no `docs/relatorio_ia_notas.md` durante a sessão (commit `0cec9e8`). Por
isso esta memória não acrescenta linhas novas.

- **Erro (código): o escape `\uFEFF` virou o caractere invisível.** Quando o Claude escreve o escape, ele chega ao
  arquivo como o próprio caractere U+FEFF ao passar pela ferramenta. Isso aconteceu:
  - no `Main.java` e no `MainTest.java`;
  - de novo nesta rodada, na descrição do PR;
  - em duas memórias e no recado do BOM, escritos antes.

  O Claude ainda afirmou na descrição do PR que era o escape, sem conferir os bytes. A Liliane percebeu na revisão do
  #153.
  - **Correção:** troca byte a byte (Python com `bytes([92]) + b'uFEFF'`) e conferência com
    `grep -c $'\xEF\xBB\xBF' <arquivo>`, que deve dar 0.
  - **Daqui em diante:** nunca digitar o escape direto numa edição; montá-lo por código e conferir os bytes.
- **Erro (documentação): teste do PowerShell generalizado.** A frase sobre o `Get-Content` e o `>` foi tirada de um
  teste num PowerShell com perfil em UTF-8 e escrita como se valesse sempre. A Liliane testou com `-NoProfile`, e o
  Claude confirmou.
  - **Correção:** testar comandos de shell para a banca sempre com `powershell.exe -NoProfile`.

## Pendências

- **PR #153:** nova revisão da Liliane e revisão do Murilo. Depois do merge, avisar o Murilo para rodar o
  `/sincronizar-quadro`.
- **PR da `/padrao-codigo`, depois do merge do #153:**
  - reaplicar o `ed09b77` (por exemplo, `git revert 148a37d`);
  - acrescentar a linha sugerida pela Liliane, que diz para usar o caminho do JDK (`~/.jdks/openjdk-26.0.2/bin`)
    quando o `javac` não estiver no PATH do Git Bash.

  Enquanto isso, a cópia local da skill está na versão antiga.
- **Murilo:** dar opinião sobre `startsWith` e `substring` e fechar o recado do Infinity.
- **T43:** a mudança de rumo do BOM e a correção da frase da 7.13 sobre o `Get-Content`.
- **VS Code do Alexandre:** rodar "Java: Rebuild Projects" para recriar a `LogiTech/out/vscode`.

## Próximos passos

- Acompanhar a revisão do #153 e, depois do merge, abrir o PR da `/padrao-codigo`.
- Chegou à `dev` um aviso do Murilo sobre o PR #157 (T39) (`6ca5be7`). Conferir se há revisão pedida ao Alexandre.
