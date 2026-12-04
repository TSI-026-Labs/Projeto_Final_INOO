# Roteiro da defesa oral (T46)

**Para quê:** a defesa é individual (ET 8.2). O professor pode pedir a qualquer um de nós que:
- explique uma decisão do Documento de Projeto e defenda a alternativa descartada;
- implemente ao vivo um cenário de evolução;
- aponte no código onde cada padrão aparece.

Ele também avisa que quem não consegue explicar ou alterar o que foi entregue perde nota (ET 8.3). Este roteiro junta o
que cada um precisa ter na ponta da língua, com o lugar exato no código e no Documento.

**Como foi conferido (Alexandre, com o Claude, 2026-12-03):** os arquivos e as linhas da seção 2 foram lidos no código
da `dev` depois do merge do PR #171 (`829a9d5`). Nesse código, os 208 testes passam, e o `lote/entrada.txt` gera saída
igual à do `lote/saida_esperada.txt`. Se o código mudar antes da defesa, os números de linha podem andar.

| O que a banca pode pedir | Onde se preparar |
|---|---|
| Implementar um cenário ao vivo | `docs/roteiro_do_ensaio.md`, cenário por cenário |
| Apontar um padrão no código | Seção 2 deste roteiro |
| Provar que nada testa o tipo (ET 3.2) | Seção 3 |
| Explicar uma decisão e a alternativa | Seção 4, com a seção do Documento ao lado |
| Responder sobre restrições, lote e IA | Seção 5 |

Os caminhos abaixo partem de `LogiTech/src/br/edu/ifsp/logitech/`. No IntelliJ, Ctrl+N abre a classe pelo nome, e
Ctrl+G vai para a linha.

## 1. A ideia do projeto em 30 segundos

Para abrir qualquer resposta:
1. O que varia fica atrás de uma abstração: `Modal`, `Perfil`, `Status` e as duas interfaces de interessado.
2. A regra comum é escrita uma vez, na abstração. As classes concretas dizem só o que as diferencia (4.1).
3. Só a camada de entrada (`controller`) traduz texto em objeto. Depois disso, ninguém pergunta o tipo: cada objeto
   responde do seu jeito (polimorfismo, aulas 11 e 12).
4. O código segue o MVC: `model` (cálculo, transporte, status, avisos e relatório), `view` (`FormatadorDeSaida`) e
   `controller` (entrada e fábrica). A `Main` só lê a entrada e imprime.

## 2. Onde cada padrão aparece no código

| Padrão | Problema que resolve | Onde mostrar | Documento |
|---|---|---|---|
| **Template Method** (modal) | As três fórmulas e a sobretaxa são iguais para todo modal; só os seis números mudam | `model/calculo/Modal.java`: método-modelo `freteBase` (l. 8), com a sobretaxa nas l. 10 a 12; as seis etapas `protected abstract` (l. 28 a 38). Uma filha: `Rodoviario.java`, com as seis constantes nas l. 4 a 9 e os seis métodos que só as devolvem, nas l. 11 a 39 | 5.2.1 |
| **Template Method** (perfil) | A conta `base × fator` é a mesma para os três perfis | `model/calculo/PerfilPorMultiplicadores.java`: `aplicarFrete`, `aplicarTempo` e `aplicarCo2` (l. 8, 13 e 18) chamam as etapas `multiplicador*()` (l. 22 a 26). Uma filha: `Economico.java` | 5.2.1 |
| **Strategy** | O perfil é escolhido de fora: na linha, na troca e na simulação | A estratégia é a `model/calculo/interfaces/Perfil.java`. Os contextos são o `Encomenda.calcular(perfil)` (l. 29), o `Transporte.trocarPerfil` (l. 64), que só troca a referência, e o `Transporte.simular` (l. 77) | 5.2.2 |
| **State** | O que o transporte aceita depende do status | `model/status/Status.java`: as respostas padrão nas l. 5 a 19, que rejeitam a transição (`return this`), permitem a troca e não contam para a auditoria. `Aguardando.iniciarTransito()` (l. 6) devolve `new EmTransito()`. O contexto é o `Transporte.aplicarTransicao` (l. 40): o `==` pergunta se o objeto é o mesmo, e não qual é o tipo | 5.2.3 |
| **Observer** | Cada mudança chega a vários interessados, que mudam em execução | Os observadores são `model/aviso/interfaces/InteressadoEmStatus` e `InteressadoEmPosicao`. O sujeito é o `Transporte`: as duas listas (l. 20 e 21), adicionar e remover (l. 87 a 107) e `avisarMudancaDeStatus` (l. 111). O `Aviso` é imutável e já leva o CO₂ do perfil vigente (`montarAviso`, l. 125) | 5.2.4 |
| **Simple Factory** | A entrada traz texto, e o núcleo trabalha com objetos | `controller/FabricaDeCodigos.java`: a lista de códigos no construtor (l. 22 a 30) e os dois únicos `equals` sobre código (l. 61 e 70). Quem usa é o `InterpretadorDeLinha` (l. 66, 86 e 91) | 5.2.5 |

**Diferenças que a banca costuma perguntar:**
- **State ou Strategy?** O desenho de classes é o mesmo. A diferença está em quem troca o objeto: o perfil é trocado de
  fora, pela linha ou pelo operador (Strategy), e o status troca a si mesmo, devolvendo o próximo (State).
- **Template Method e Strategy juntos no perfil:** a interface `Perfil` é a Strategy, e a `PerfilPorMultiplicadores` é
  um Template Method por trás dela, para não repetir `base × fator`. Um perfil que não use multiplicadores implementa
  `Perfil` direto.
- **Por que Simple Factory, e não Factory Method:** não existe uma família de criadores, só a tradução de um código em
  objeto. O Factory Method pediria uma classe criadora por modal e por perfil (5.3).

**Padrões descartados (5.3), uma frase cada:**

| Padrão | Por que não |
|---|---|
| Decorator | Só o PREMIUM tem piso: uma classe que sobrescreve `aplicarFrete` resolve, contra duas no Decorator |
| Singleton | Acesso global esconde dependências e prende os testes. A fábrica já reaproveita o mesmo objeto por código |
| Prototype | Modais e perfis não têm estado de instância, então não há o que copiar |
| Builder | Todos os campos da `Encomenda` são obrigatórios e validados antes do construtor |
| Command | Nenhuma regra pede enfileirar, registrar ou desfazer as operações do operador |
| Adapter | Não há duas interfaces incompatíveis para conciliar |

## 3. Prova de que nada testa o tipo (ET 3.2)

No IntelliJ, Ctrl+Shift+F na pasta `src`:
- `instanceof`: nenhum resultado;
- `switch`: nenhum resultado;
- `.equals(`: só os dois da `FabricaDeCodigos` (l. 61 e 70), a camada de entrada, que a ET 3.2 libera.

O tipo concreto só aparece para **criar** objetos, nunca para perguntar qual é (4.3):
- a `FabricaDeCodigos` cria os modais e os perfis;
- o construtor do `Transporte` cria o `Aguardando` inicial;
- cada status cria o seu sucessor;
- os testes criam os interessados e os perfis de troca e simulação.

**Perguntas de armadilha:**
- *"O `getNome()` do status não é comparar texto?"* Não decide nada: só escreve o texto do log e da mensagem. Quem
  decide é `permiteTrocaDePerfil()` e `contaParaAuditoria()` (4.3).
- *"Como a auditoria sabe que é uma entrega sem comparar o status?"* Ela pergunta ao status do aviso:
  `AuditoriaAmbiental.statusMudou` chama `aviso.getStatus().contaParaAuditoria()`, e só o `Entregue` responde `true`.

## 4. Decisões principais e a alternativa descartada

| Decisão | Alternativa descartada e por quê | Documento |
|---|---|---|
| A sobretaxa fica dentro de `Modal.freteBase`, com duas constantes | Uma classe `SobretaxaCargaPesada`: também deixa a regra num ponto só, mas é uma classe a mais sem ganho, porque a sobretaxa não varia | 2.1.1 |
| Arredondar só no `ResultadoCalculo` (2 casas, `HALF_UP`), depois do perfil | Arredondar a base antes do perfil sai do gabarito (23,34 em vez de 23,33). Arredondar só na saída não serve, porque a auditoria e o relatório somam valores arredondados | 2.1.2 |
| A `Encomenda` guarda o modal e o perfil pedido; o `Transporte` guarda o perfil vigente | O transporte guardar o modal: o lote não cria transporte, e o modal ficaria sem lugar. Uma `CalculadoraFrete` à parte: a encomenda já tem os dados | 2.1.3 |
| O `Aviso` é imutável e já leva o CO₂ do perfil vigente | O aviso levar o próprio transporte: o interessado teria acesso a métodos que mudam o estado | 2.1.4 |
| `Perfil` é interface, com `PerfilPorMultiplicadores` abstrata embaixo | Só a classe abstrata: o `Transporte` dependeria de uma classe, e não de um contrato. Foi a rejeição registrada no Relatório de Uso de IA, 4.1 | 2.2.1 e 5.2.2 |
| `Modal` é herança com etapas abstratas | Um objeto de parâmetros ou um Strategy para o modal: o modal não troca em execução, e o compilador deixa de exigir os seis números de um modal novo | 4.2 e 5.2.1 |
| Perfil separado do modal (composição) | Uma classe por combinação, como `RodoviarioEconomico`: 9 classes hoje, e o perfil não poderia ser trocado sem recriar o objeto | 4.4 |
| Duas interfaces de interessado | Uma interface com os dois métodos: o `Cliente` e a auditoria teriam um `posicaoMudou` vazio (erro 23 da Livraria) | 2.2.4 e 5.2.4 |
| A transição rejeitada devolve o próprio status, e o `Transporte` devolve `false` | Um `mudarStatus(Status novo)` genérico, em que o status atual teria que descobrir o tipo do novo | 5.2.3 e 6.3 |
| No lote, a linha inválida vira uma `Rejeicao` (um valor), e não uma exceção | Lançar e capturar exceção a cada linha inválida: a rejeição é parte do fluxo normal | 6.1 |
| O separador `;` **da entrada** aparece só no `split` do `InterpretadorDeLinha`. A saída tem a própria constante, `SEPARADOR` no `FormatadorDeSaida` (l. 11), que não muda no cenário 12 | Uma constante `SEPARADOR` também na entrada: o separador da entrada já está num ponto só, e trocar já é mudar uma linha. Trocar o da saída junto: a exigência fala só da entrada, e com a vírgula decimal a linha da saída ficaria ambígua (7.12, decisão 1) | 4.2 e 7.12 |
| Testes com JUnit 5 | Classes com `main` e um `confere(...)` próprio, como nas aulas: reescreveria à mão o que o JUnit faz | 8.1 |
| A 7.6 (configuração externa) não é implementada ao vivo, e sim explicada | Forçar em 5 minutos: são 4 classes e ~9 min 30 s. A explicação é a cadeia de criação | 7.13 |

**Divergências do projeto ao código (seção 9):** vale saber citar duas, com o motivo. Por exemplo:
- o código ficou em pacotes MVC, e o `java Main` virou o comando do `COMO_EXECUTAR.md` (9.3.1);
- o arredondamento usa `BigDecimal` com `HALF_UP` (9.3.9).

A 9.5 lista o que ainda está em aberto com o professor: `final` em método, `BigDecimal`, `Objects.requireNonNull` e
`File`.

## 5. Perguntas prováveis

**Restrições do enunciado**
- *Por que não `enum` para o status?* O enunciado proíbe. Além disso, o status como classe carrega comportamento: cada
  um responde se aceita a transição, a troca de perfil e a auditoria (State).
- *Como um modal novo entra sem reescrever nada?* Uma classe que estende `Modal` com os seis números, mais uma linha na
  `FabricaDeCodigos`. A sobretaxa vale para ele sem ele saber dela (7.1).
- *E a sobretaxa de 8% acima de 2000 kg?* É a troca de duas constantes em `Modal` (7.10).
- *Os getters expõem estado?* Não. Todo atributo de instância é `private`, e as listas saem como cópia
  (`Cliente.getMensagens` e `CentralDeControle.getLog`, com `new ArrayList<>(...)`).
- *Onde o núcleo lê a entrada?* Em lugar nenhum. Só a `Main` lê o `System.in`, pelo `lerLinhas`, e entrega uma
  `List<String>` ao `ProcessadorDeLote`. Nenhuma classe do `model` usa `System.in` ou `System.out`.

**Lote e stress test**
- *Onde está o O(n)?* `ProcessadorDeLote.processar`: um único `for` pela lista. O `Relatorio` acumula com `+=` a cada
  válida, e a média é calculada uma vez, no fim. Não há laço aninhado nem ordenação.
- *O que acontece com uma linha inválida?* Ela vira uma `Rejeicao` com o motivo, e o lote continua. Os `parse` ficam
  dentro de `try/catch` no `InterpretadorDeLinha` (`ehInteiro` e `ehNumeroFinito`), e `NaN` e `Infinity` também são
  rejeitados.
- *Por que o `Locale` fixo?* Para a saída sair com vírgula decimal em qualquer máquina da banca. Ele fica num único
  método, `FormatadorDeSaida.numero`.
- *Lista vazia?* Sai só a linha `RELATORIO`, com tudo zerado e sem divisão por zero (`Relatorio.getTempoMedio`).

**Rastreamento e avisos**
- *O que muda ao trocar o perfil?* Só a referência do perfil vigente no `Transporte`. A troca é recusada depois do
  `ENTREGUE`, porque o `Entregue` responde `false` em `permiteTrocaDePerfil()`, e não avisa ninguém (6.2).
- *A simulação muda alguma coisa?* Não. `simular(perfil)` só chama o cálculo da encomenda com outro perfil, sem trocar
  o vigente nem avisar ninguém (7.5).
- *Um interessado pode se remover dentro do aviso?* Pode: o `Transporte` percorre uma cópia da lista (6.3, decisão 6).

**Uso de IA**
- *O que a IA fez e o que vocês decidiram?* O relatório (`docs/Relatorio_de_Uso_de_IA.pdf`) tem os casos. Vale saber
  contar um erro (por exemplo, o Template Method mal identificado no PR #18) e a rejeição do `Perfil` só como classe
  abstrata. Cada integrante revisou e responde pelo código entregue.

## 6. No dia

**Antes de sair de casa**
1. `git switch logitech/<usuario>` e `git pull origin dev` (ou a `main`, se o T47 já tiver entrado).
2. Compilar e rodar os testes: os 208 precisam passar.
3. No IntelliJ, deixar pronta a configuração de Run da `Main` com **Redirect input** (`COMO_EXECUTAR.md`, seção 3).
4. Deixar o `git status` limpo, para o ensaio ao vivo poder ser desfeito (`roteiro_do_ensaio.md`, seção 2).
5. Ter à mão os PDFs do Documento de Projeto e do Relatório de Uso de IA.

**Stress test:** a banca segue o `COMO_EXECUTAR.md`. O comando no Windows é
`java -cp out br.edu.ifsp.logitech.Main < base.txt`, depois do `javac` da seção 1. No PowerShell, usar o `cmd /c`.

**Na arguição**
- Responder pelo mecanismo, e não pelo nome do padrão: "o status devolve o próximo, e o transporte troca o objeto".
  Depois dizer que é o State.
- Abrir o código e mostrar a linha. A tabela da seção 2 tem o arquivo e a linha.
- Ao defender uma alternativa descartada, dizer o que ela teria de bom antes de dizer por que não serviu.

## 7. Registro da preparação

Cada um preenche a sua linha depois de passar por este roteiro.

| Quem | Data | Leu as seções 2 a 5 | Achou cada padrão no IntelliJ sem olhar a tabela | Dúvidas para o grupo |
|---|---|---|---|---|
| Alexandre | | | | |
| Murilo | | | | |
| Liliane | | | | |
