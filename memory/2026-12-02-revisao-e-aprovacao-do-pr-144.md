---
data: 2026-12-02
autor: Alexandre Santos
assunto: revisão e aprovação do PR #144
---

## Resumo

O Alexandre atualizou a `logitech/alexsant22` com a `dev` (fast-forward até `c8e49db`, trazendo a memória do Murilo
sobre T33, T34, T35 e o PR #140) e deu push da branch, que estava 18 commits à frente da cópia no GitHub, só com
merges da `dev` e sem trabalho novo, então sem PR.

Na inbox, o único recado pendente é o `inbox/grupo/2026-12-02-de-murilo-distancia-enorme-infinity.md` (imprimir o
`Infinity` como está ou rejeitar a linha; prazo 03/12). O Alexandre já tinha votado por imprimir; falta a Liliane.

Depois o Alexandre revisou e aprovou no GitHub o [PR #144](https://github.com/lilianeperim-ifsp/Projeto_Final_INOO/pull/144)
do Murilo ("T37: gabarito das três encomendas no RelatorioTest", `logitech/murilolss` → `dev`). O PR só muda o
`LogiTech/test/br/edu/ifsp/logitech/testes/RelatorioTest.java` (+27 −1): o teste novo `gabaritoDasTresEncomendas` cria
as três `Encomenda` da RN 12, calcula cada uma com o perfil pedido (`getPerfilPedido()`) e confere os totais do
`Relatorio`.

O que a revisão conferiu:

- Valores esperados (11220,50 / 55,18 / 444,35 / 3 válidas / 0 rejeitadas) iguais à RN 12 de
  `contexto/regras-negocio.md` e à seção 8.2 do Documento de Projeto.
- Compilação e testes numa cópia da branch do PR (que já contém a `dev`): o `src` compila sem o JUnit e os 159 testes
  passam.
- A tabela da 8.2 na descrição do PR confere com os testes existentes (`ModalTest`, `EncomendaTest`, `PerfilTest`,
  `ResultadoCalculoTest`, `RelatorioTest`).
- Padrão de código (`/padrao-codigo`): pacote `testes`, um `import` por classe, asserção em todo caso, objetos
  criados no próprio teste, nenhum teste de qual modal ou perfil está em uso.

## Decisões tomadas

- **Aprovar o PR #144 sem pedir mudança.** Por quê: os valores vêm da RN 12, e não da saída do programa, e o teste
  parte das `Encomenda` reais, então um erro em modal, perfil, arredondamento ou soma aparece no total; o acumulador é
  testado com 3 itens (bug 1 da Livraria). Alternativa descartada: pedir para trocar a tolerância `1e-9` pelo 0,01 da
  8.1. Não é necessário: `1e-9` é a constante que o `RelatorioTest` já usava desde o T33, é mais rígida e funciona
  porque o `ResultadoCalculo` já entrega os valores arredondados.
- **Observação sem bloqueio no comentário da revisão:** a sobretaxa também é coberta no `ModalTest` e no
  `PerfilTest`, não só no `EncomendaTest`, como diz a tabela da descrição do PR.

## Erros e rejeições da IA

Nenhum.

## Pendências

- **PR #144:** aprovado e aberto, esperando o merge. Depois do merge, o Murilo roda `/sincronizar-quadro` (o PR é dele,
  então não houve recado na inbox).
- **Checklist do PR #144:** o item da memória da sessão do Murilo (`/salvar-memoria`) ainda está desmarcado.
- **Recado do `Infinity`** (`inbox/grupo/2026-12-02-de-murilo-distancia-enorme-infinity.md`): falta a resposta da
  Liliane até 03/12, antes do T41.

## Próximos passos

- Depois do merge do #144, rodar `/atualizar-branch` para trazer o T37 para a `logitech/alexsant22`.
- Acompanhar a resposta da Liliane sobre o `Infinity`, que define o que o T41 cobre no teste do lote.
