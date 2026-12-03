---
data: 2026-12-03
autor: Alexandre Santos
assunto: T36, revisão final de encapsulamento, e PR #167
---

## Resumo
- A `logitech/alexsant22` foi atualizada com a `dev`. Chegaram só recados da inbox do Murilo, já respondidos, sobre
  a sincronização do quadro dos PRs #148, #151, #153, #157, #160 e #163. Depois a branch foi enviada ao GitHub.
- A inbox do Alexandre e a do grupo não tinham recados pendentes.
- Feito o **T36**, a revisão final de encapsulamento: a conferência da skill `/padrao-codigo` passou pelas 33 classes
  de produção, lidas inteiras, e por uma varredura nos testes.
- Só um item precisou de correção. `Rodoviario`, `Aereo` e `Aquaviario` devolviam números soltos nas seis etapas
  (`custoPorKm()` … `capacidadeMaxima()`). Agora cada modal declara as constantes `private static final`
  `CUSTO_POR_KM`, `CUSTO_POR_KG`, `VELOCIDADE`, `MANUSEIO`, `FATOR_EMISSAO` e `CAPACIDADE_MAXIMA`, e cada etapa só
  devolve a sua. Os valores não mudaram.
- A suíte completa passou pelo terminal: 208 testes, 208 passando. O primeiro `javac`, só do `src` e sem o JUnit,
  também compilou.
- Commit `86a8b6b` na `logitech/alexsant22`. Foi aberto o **PR #167**
  (https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/167), `logitech/alexsant22` → `dev`, com
  `lilianeperim-ifsp` e `murilolss` de reviewers.
- Recado na inbox do Murilo para rodar o `/sincronizar-quadro`, enviado direto para a `dev` no commit `f4eca26`:
  `inbox/murilo/2026-12-03-de-ale-sincronizar-quadro-pr-167.md`.

### Resultado da conferência (todas as classes)
| Item | Resultado |
|---|---|
| Pacotes MVC, interfaces em `interfaces`, `model` sem importar `view` nem `controller` | ok |
| Atributos de instância `private` | ok |
| Getters de lista com cópia (`CentralDeControle.getLog`, `Cliente.getMensagens`); o `Transporte` não expõe as listas de interessados | ok |
| Getters de objeto só devolvem objetos sem setter (`Modal`, `Perfil`, `Status`, `Posicao`, `Aviso`) | ok |
| `@Override` em toda sobrescrita e implementação | ok |
| Nenhum `instanceof`, `switch` ou comparação de código fora da `FabricaDeCodigos` | ok |
| Nenhum `enum`, `Map`, `Set`, `record`, stream, `Optional` ou lambda, também nos testes | ok |
| Nenhum número mágico | corrigido nos modais |
| `System.in` e `System.out` só na `Main`; um único `String.format`, com `pt-BR`, no `FormatadorDeSaida` | ok |
| Nenhuma exceção escapa do lote; acumuladores com `+=` | ok |

## Decisões tomadas
- **Constantes dos modais dentro do T36.** A conferência da `/padrao-codigo` pede "nenhum número mágico", e a seção
  2.1 do Documento (linha "Custo por km, custo por kg, …") pede "Constantes de cada modal, com nome próprio". Com isso
  fecha a pendência do grupo "constantes com nome também nos modais", que estava sem dono (memória
  `2026-12-03-t32-t39-t40-e-revisoes-dos-prs-153-e-160.md`).
  - **Alternativa descartada:** um PR separado, com o dono combinado antes. A pendência ficaria aberta, e o T36
    terminaria com um item da conferência ainda reprovado.
- **Nomes iguais aos das etapas e sem unidade**, como nos perfis (`MULTIPLICADOR_FRETE`).
  - **Alternativa descartada:** a unidade no nome (`VELOCIDADE_KM_H`, `CAPACIDADE_MAXIMA_KG`). Seria mais preciso,
    mas fugiria do padrão dos perfis e do nome da etapa que a defesa cita.
- **Ficam como estão, de propósito:**
  - os nomes dos status em `getNome()` (`"AGUARDANDO"`, `"EM_TRANSITO"`, `"ENTREGUE"`);
  - os pedaços de texto do log da `CentralDeControle` (`"sem posicao"`, `"encomenda "`);
  - a mensagem do `Cliente`.

  Cada um aparece uma vez só, onde é usado, e não é valor de regra de cálculo.
- **Sem mudança de rumo para "Do projeto ao código":** o código passou a seguir a 2.1 do Documento, em vez de se
  afastar dela.

## Erros e rejeições da IA
Nenhum.

## Pendências
- **Liliane e Murilo:** revisar o PR #167.
- **Murilo:** rodar o `/sincronizar-quadro` para o PR #167 (recado na inbox dele). Depois do merge, rodar de novo.
- **Cenários da seção 7 na defesa:** o modal novo (ferroviário, cenário 1) deve seguir o mesmo estilo dos modais
  atuais, com as seis constantes com nome.
- **Professor:** continuam em aberto o `final` em método (2.1.1) e o `BigDecimal` (2.1.2).

## Próximos passos
- Acompanhar a revisão do PR #167 e mesclá-lo na `dev`.
- Seguir com os cartões finais do Alexandre:
  - T43 ("Do projeto ao código");
  - T44 (relatório de uso de IA);
  - T45 e T46 (ensaio e defesa);
  - T47 (PR da `dev` para a `main`).
