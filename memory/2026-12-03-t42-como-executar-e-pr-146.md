---
data: 2026-12-03
autor: Murilo Leandro
assunto: T42, COMO_EXECUTAR.md (PR #146)
---

## Resumo
A sessão começou com o PR #145 (T41) aprovado e mesclado, e com a pergunta sobre o que travava a T42. Nada travava: ela
só depende da T41. O Claude atualizou a `logitech/murilolss` com a `dev`, escreveu o `docs/COMO_EXECUTAR.md` e abriu o
**PR #146** para a `dev`, com o Alexandre como reviewer (commit `ec39ef1`, só esse arquivo). Nenhum código Java mudou.

O documento traz a versão do JDK, a classe principal, a pasta dos comandos, como compilar e rodar no `cmd`, no
PowerShell, no Linux/macOS e no IntelliJ, a conferência com `fc`/`diff`, os testes com o JUnit e os cuidados com BOM,
pasta de trabalho e `modais.txt`.

**O que foi testado** (clone limpo, JDK 26.0.2 no Windows, pasta com espaço no nome):

- `cmd`, `cmd /c` pelo PowerShell, `executar.cmd` pelo `cmd` e base com espaço no caminho: `fc` sem diferença;
- `executar.cmd` pelo PowerShell: conferida só a última linha, que está certa;
- entrada vazia: só `RELATORIO;0,00;0,00;0,00;0;0`;
- testes pelo `cmd` e pelo PowerShell: 162 passando, 0 falhas;
- `Get-Content` e entrada com BOM: a primeira linha sai `REJEITADA;LINHA1;formato invalido`, como a 7.13 previa;
- **"Redirect input from" do IntelliJ:** o Murilo criou a configuração da `Main`, rodou o `lote/entrada.txt` e a saída é
  igual à `saida_esperada.txt` nas 49 linhas. Isso fecha o teste que a 7.13 deixou para a T42. O Murilo também confirmou
  que os nomes dos menus no documento batem com a tela dele.

O quadro foi sincronizado duas vezes: `s-202612030257` (T41 em Concluído) e `s-202612030311` (T42 em "Em PR", ligada ao
#146).

## Decisões tomadas
Propostas pelo Claude e apresentadas ao Murilo, que autorizou o PR sem pedir mudança:

- **Compilar os testes com um `javac` só, usando `-sourcepath src` e `-d out-test`.** Por quê: é um comando que a banca
  copia e cola. Alternativa descartada: os dois `javac` da skill `/padrao-codigo`, que pedem a lista de todos os `.java`.
- **Pedir `0 tests failed`, sem o total de testes.** Por quê: a T32, a T39 e a T40 ainda vão mudar o total. Alternativa
  descartada: escrever 162, que ficaria desatualizado.
- **Citar o `modais.txt` em um item curto**, dizendo que a versão atual não o lê e que, no cenário 7.6, ele fica em
  `LogiTech/`. Por quê: a 7.6 diz que o `COMO_EXECUTAR.md` informa a pasta. Alternativa descartada: deixar de fora.

## Erros e rejeições da IA
Nenhum.

## Pendências
- **Alexandre:** revisar o PR #146. A T47 depende da T42.
- **Linux e macOS:** os comandos rodaram só no Git Bash do Windows, não nesses sistemas.
- **Liliane:** responder em `inbox/grupo/2026-12-02-de-murilo-distancia-enorme-infinity.md` (prazo 03/12). O Murilo e o
  Alexandre votaram em imprimir como está. Com a resposta, falta o teste da distância `1.7e308` no
  `ProcessadorDeLoteTest`.
- **Liliane, T32, T39 e T40:** em "A fazer", e a branch dela não tinha commit fora da `dev` na última leitura. A T32 trava
  a T36 e a T40 e, por elas, a T43, a T45, a T46 e a T47. A T39 já está liberada, porque a T28 foi concluída.
- **Alexandre, T44:** liberada, sem pré-requisito.
- **T43 ("Do projeto ao código"):** continua valendo anotar a pasta `LogiTech/lote/`.
- **Murilo:** a `SKILL.md` do `sincronizar-quadro` segue alterada e sem commit na máquina dele, e as duas sincronizações
  seguiram essa versão. Ela manda carregar `ArtifactData`, que não existia nesta sessão. Foram usadas as ferramentas
  `db_list`, `db_query` e `db_write` do `claude-artifacts`.
- **Quadro:** a primeira gravação foi recusada com o aviso de que convidados de fora da organização do Murilo podem abrir
  o artefato, e aceita no reenvio que a ferramenta pede. A lista de compartilhamento não foi conferida.

## Próximos passos
- Depois do merge do #146, o Murilo roda `/sincronizar-quadro`, para a T42 ir para Concluído, e `/atualizar-branch`.
- Não dar push de outra tarefa na `logitech/murilolss` antes do merge, porque ela entraria no #146.
- Se a T32 mudar a forma de compilar ou rodar, atualizar o `COMO_EXECUTAR.md`.
- Entrega da Etapa 2 em 04/12.
