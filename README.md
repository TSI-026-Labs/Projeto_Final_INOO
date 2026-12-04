# Projeto Final INOO: Sistema LogiTech

Trabalho final da disciplina **Introdução à Orientação a Objetos** (IFSP).

O LogiTech é um simulador logístico em Java. Ele calcula **frete, tempo e emissão de CO₂** de cada encomenda para três
modais (rodoviário, aéreo e aquaviário) e três perfis de precificação (econômico, rápido e ecológico), rastreia os
transportes, avisa os interessados quando o status ou a posição mudam e processa lotes de encomendas lidos da entrada
padrão, terminando com um relatório consolidado.

## Equipe

| Integrante | GitHub |
|---|---|
| Liliane | [`lilianeperim-ifsp`](https://github.com/lilianeperim-ifsp) |
| Murilo | [`murilolss`](https://github.com/murilolss) |
| Alexandre | [`alexsant22`](https://github.com/alexsant22) |

## Como executar

Requisito: **JDK 26**. Na pasta `LogiTech/`:

```bat
javac -encoding UTF-8 -sourcepath src -d out src\br\edu\ifsp\logitech\Main.java
java -cp out br.edu.ifsp.logitech.Main < lote\entrada.txt
```

No Windows, o atalho `executar.cmd lote\entrada.txt` compila e executa de uma vez. O passo a passo completo (Windows,
PowerShell, Linux/macOS, IntelliJ, conferência da saída e testes JUnit) está em
**[docs/COMO_EXECUTAR.md](docs/COMO_EXECUTAR.md)**.

### Entrada e saída

Cada linha da entrada é uma encomenda: `ID;MODAL;PESO_KG;DISTANCIA_KM;ORIGEM;DESTINO;PERFIL`.

```
1;RODOVIARIO;500;1000;Curitiba;Recife;ECONOMICO
2;AEREO;500;1000;São Paulo;Manaus;RAPIDO
```

A saída tem uma linha por encomenda (`VALIDA` com frete, tempo e CO₂, ou `REJEITADA` com o motivo) e, no fim, o
relatório do lote:

```
VALIDA;1;1445,00;23,33;31,00
VALIDA;2;7350,00;5,80;346,15
REJEITADA;10;formato invalido
...
RELATORIO;4226144,34;4443,26;2546549,51;16;32
```

Uma linha inválida nunca interrompe o lote: ela é rejeitada e o processamento continua.

## Estrutura do repositório

```
LogiTech/                     projeto Java (IntelliJ e VS Code)
├── src/br/edu/ifsp/logitech/
│   ├── Main.java             ponto de entrada (lê System.in)
│   ├── controller/           interpretação das linhas, fábrica de códigos, processamento do lote
│   ├── model/
│   │   ├── calculo/          Modal (Rodoviario, Aereo, Aquaviario), Perfil (Economico, Rapido, Ecologico)
│   │   ├── transporte/       Encomenda, Transporte, Posicao
│   │   ├── status/           Status (Aguardando, EmTransito, Entregue)
│   │   ├── aviso/            CentralDeControle, Cliente, AuditoriaAmbiental e interfaces de interessados
│   │   └── lote/             Relatorio, Rejeicao
│   └── view/                 FormatadorDeSaida (vírgula decimal, 2 casas)
├── test/br/edu/ifsp/logitech/testes/   testes JUnit 5
├── lote/                     entrada de exemplo e saída esperada
├── lib/                      JUnit 5 (só para os testes)
└── executar.cmd              compila e executa
docs/                         Documento de Projeto, relatório de uso de IA, como executar, roteiros da defesa
contexto/                     enunciado, regras de negócio, slides das aulas e notas sobre padrões
memory/                       memória das sessões de trabalho do grupo
inbox/                        recados entre os integrantes
```

## Projeto orientado a objetos

O código segue o **padrão MVC** e resolve toda variação por **polimorfismo**: fora da camada de entrada, nenhum trecho
testa qual modal, perfil ou status está em uso (sem `instanceof`, `switch` ou comparação de texto). Um modal ou perfil
novo é uma classe nova, sem reescrever a lógica existente.

| Padrão | Onde |
|---|---|
| Template Method | `Modal`: esqueleto do cálculo de frete, tempo e CO₂; sobretaxa de carga pesada num único ponto |
| Strategy | `Perfil`: precificação trocável em tempo de execução |
| State | `Status`: cada status decide as próprias transições |
| Observer | `CentralDeControle` e os interessados em status e posição |
| Simple Factory | `FabricaDeCodigos`: do código lido na entrada ao objeto |

Restrições da disciplina respeitadas: sem `enum`, `Map`, `Set`, `record`, streams nem `Optional`; atributos `private`;
getters sem expor estado mutável; relatório em uma passagem O(n).

## Documentação

| Documento | Conteúdo |
|---|---|
| [Documento de Projeto](docs/Documento_de_Projeto.md) ([PDF](docs/Documento_de_Projeto.pdf)) | Análise, catálogo de classes, diagramas UML, padrões, fluxos, cenários de evolução, plano de testes e "Do projeto ao código" |
| [Relatório de Uso de IA](docs/Relatorio_de_Uso_de_IA.md) ([PDF](docs/Relatorio_de_Uso_de_IA.pdf)) | Como a IA foi usada, erros encontrados e propostas rejeitadas |
| [Como executar](docs/COMO_EXECUTAR.md) | Compilação, execução, conferência da saída e testes |

## Entregas

- **Etapa 1 (27/11):** Documento de Projeto.
- **Etapa 2 (04/12):** código, testes, documento revisado, relatório de uso de IA, stress test e defesa oral.
- **Link dos Slides:** https://claude.ai/artifact/TbvXU4zZLKjzmLB4ESfWgU#slide-6adb552d5a03 
