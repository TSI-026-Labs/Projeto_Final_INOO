<div align="center" style="font-size: 10pt;">
<b>IFSP, Campus Araraquara</b> · Introdução à Orientação a Objetos (ARQINOO) · Professor: Luiz Henrique Nunes<br>
Alexandre Elson Costa Santana Santos · Liliane Perim Vigetta · Murilo Leandro dos Santos Silva
</div>

# Relatório de Uso de IA: Sistema LogiTech

**Ferramenta:** Claude Code (Anthropic), no VS Code e no terminal, usado pelos três integrantes nas duas etapas (de
06/11 a 04/12). **Fonte:** `docs/relatorio_ia_notas.md`, onde cada caso foi anotado no dia em que aconteceu. Até 03/12
foram 120 erros e 32 rejeições, a maioria de processo (git, datas, comandos). Aqui estão os casos de projeto e código.

## 1. Como o projeto foi descrito à IA

Não houve um prompt único. O Claude Code não guarda nada de uma sessão para outra, e três pessoas o usavam em
computadores diferentes. Por isso a descrição ficou em arquivos do repositório, lidos no começo de cada sessão:

- **`CLAUDE.md`** (lido sempre): o sistema em um parágrafo, os prazos, as regras de trabalho e as restrições do
  enunciado escritas como proibições, por exemplo "somente `List`/`ArrayList` e arrays, proibido `enum`, `Map` e
  `Set`", "fora da camada de entrada, nenhum código testa qual modal ou perfil está em uso" e "registrar quando o
  Claude errar".
- **`contexto/`** (sob demanda): o enunciado em regras de negócio e especificações técnicas, os slides em Markdown, o
  projeto de exemplo da Livraria com um checklist de erros a não repetir e notas sobre os 11 padrões do enunciado.
- **`docs/Documento_de_Projeto.md`**: na Etapa 2, a especificação. O `CLAUDE.md` manda ler a seção da classe antes de
  escrever ou revisar código, e a skill **`/padrao-codigo`** traz o estilo dos slides e o checklist da Livraria.
- **`memory/` e `inbox/`**: um resumo de cada sessão e recados entre os integrantes, para retomar de onde o grupo parou.

Sem as restrições escritas, a IA tende ao Java "comum" (`enum` para os modais, `Map` nas fábricas, `switch` no
perfil), que o enunciado proíbe.

## 2. Principais prompts

Com o contexto nos arquivos, os pedidos eram curtos e apontavam o cartão do quadro Kanban ou o PR.

| Situação | Prompt (resumido) | O que a IA fazia |
|---|---|---|
| Começar um cartão | "agora vamos fazer a t44" (literal) | Lia o cartão, as memórias e as seções do Documento ligadas a ele |
| Modelagem (Etapa 1) | Escrever a seção seguindo o método das aulas, o projeto de exemplo e os padrões | Propunha a seção; o integrante aprovava, questionava ou rejeitava |
| Questionar | Perguntar se uma interface não seria melhor para o `Perfil` (ver 4.1) | Conferia no material da disciplina e refazia a proposta |
| Código (Etapa 2) | Implementar o cartão, com `/padrao-codigo` | Lia o Documento, escrevia código e testes JUnit, compilava e rodava a suíte |
| Revisão de PR | Revisar o PR de outro integrante | Conferia o código contra o Documento e simulava defeitos para ver se os testes falhavam |
| Fim de sessão | `/salvar-memoria` | Gravava a sessão e os erros da IA em `memory/` e nas notas deste relatório |

## 3. Casos em que a IA errou

**3.1 Modelo acoplado: interface grande demais (T08, 14/11).** A IA propôs uma interface `Interessado` com
`statusMudou` e `posicaoMudou`. `Cliente` e `AuditoriaAmbiental` só querem o status e implementariam `posicaoMudou`
vazio: cada interessado dependeria do que não usa (erro 23 do checklist da Livraria). *Identificação:* o próprio
Claude, ao reler o checklist antes de escrever no Documento, depois de o Alexandre já ter aprovado. *Correção:* duas
interfaces, `InteressadoEmStatus` e `InteressadoEmPosicao`; só a `CentralDeControle` implementa as duas.

**3.2 Padrão identificado errado (T08, PR #18, 14/11).** A IA chamou de Template Method uma `Modal` abstrata cujas
filhas só passavam números ao `super(...)`. Sem etapa abstrata implementada pelas filhas, não há Template Method.
*Identificação:* o Murilo, na revisão do PR. *Correção:* os parâmetros viraram etapas `protected abstract`
(`custoPorKm()`, `velocidade()` etc.), e a fórmula comum, com a sobretaxa num único ponto, ficou na classe abstrata.

**3.3 Violou a especificação (T23/T24, PR #102, 01/12).** No `InterpretadorDeLinha`, a IA criou a constante
`SEPARADOR = ";"` "para o cenário 12". As seções 4.2 e 7.12 do Documento descartam essa constante: o separador já está
num ponto só. A IA não leu essas seções. *Identificação:* o Alexandre, na revisão, conferindo contra o Documento.
*Correção:* a constante saiu, e o `split` voltou a ser como na seção 6.1.

**3.4 Código incorreto: exceção não tratada (T29, PR #114, 01/12).** O arredondamento do `ResultadoCalculo` usava
`BigDecimal.valueOf(valor)` sem tratar infinito. Com uma distância como `1.7976931348623157E308`, o frete estoura, o
`BigDecimal` lança `NumberFormatException` e o lote inteiro para, contra a regra "nenhuma exceção não tratada".
*Identificação:* o Murilo, na revisão. *Correção:* guarda com `Double.isFinite` e testes com `Infinity`, `NaN` e
`Double.MAX_VALUE`.

**3.5 Teste que não testava o que prometia (T32, PR #151, 03/12).** O teste
`entregaAvisaAAuditoriaComOCo2DoPerfilVigente` não trocava o perfil antes da entrega, então não distinguia o perfil
vigente do pedido: com o aviso usando o perfil errado, os 189 testes passavam. *Identificação:* o Alexandre, na
revisão, pôs esse defeito no código de propósito e nenhum teste falhou. *Correção:* o teste troca para `Rapido` e
espera 35,65; a IA simulou mais 15 defeitos no cartão, e cada um derruba pelo menos um teste.

**Em comum:** quatro dos cinco foram pegos na revisão cruzada de PR, com o Documento de Projeto na mão. Erros de
processo se repetiram mesmo anotados (apagar a pasta de compilação do VS Code cinco vezes, datar pelo horário UTC);
só pararam quando viraram passo de uma skill ou regra do `CLAUDE.md`.

## 4. Sugestões de projeto da IA rejeitadas

**4.1 `Perfil` só como classe abstrata (T08, 14/11, rejeição parcial).** A IA propôs `Perfil` como classe abstrata
com os três multiplicadores. O Alexandre perguntou se uma interface não seria melhor. Na Livraria, o tipo é declarado
pela interface (`Produto`) e o código comum fica na classe abstrata (`Livro`). Só com a classe abstrata, o
`Transporte`, que troca de perfil em tempo de execução, dependeria de uma classe e não de um contrato, e um perfil
calculado de outro jeito herdaria multiplicadores que não usa. *Decisão do grupo:* `Perfil` virou interface (a
Strategy), com `PerfilPorMultiplicadores implements Perfil` embaixo para os três perfis atuais.

**4.2 Testes sem biblioteca (T19, 14/11).** A IA recomendou o estilo das aulas: classes com `main` e um método
`confere(esperado, obtido)`. *Decisão do grupo:* JUnit 5, porque o enunciado pede testes com conferência automática e
o método próprio reescreveria à mão o que o JUnit já faz (seção 8.1 do Documento).

## 5. Conclusão

A IA acertou mais onde teve contexto escrito e o resultado foi conferido: as restrições no `CLAUDE.md` e o Documento
como especificação, somados à revisão cruzada. Errou mais quando agiu sem ler o que já estava escrito ou deu como
certo algo que não conferiu. Toda proposta passou por um integrante, e cada um responde pelo código entregue.
