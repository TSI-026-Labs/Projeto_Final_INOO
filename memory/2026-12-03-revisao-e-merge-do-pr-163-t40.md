---
data: 2026-12-03
autor: Alexandre Santos
assunto: Revisão e merge do PR #163 (T40)
---

## Resumo
Continuação da sessão do merge do #160 (`memory/2026-12-03-merge-do-pr-160.md`). Depois de atualizar e enviar a
`logitech/alexsant22`, o único PR aberto era o #163 da Liliane, "T40: AvisosTest com a sequência da 8.7". Ele traz
só o arquivo novo `LogiTech/test/br/edu/ifsp/logitech/testes/AvisosTest.java`, com 6 testes.

**Revisão, com a `/padrao-codigo` carregada e o Documento de Projeto aberto:**
- **Ambiente:** cópia separada, com a cabeça do PR (`61cf6c5`) juntada à `dev` atual, sem conflito.
- **Testes:** 208 testes e 0 falhas, com o `src` compilado sozinho, sem o JUnit.
- **Lote:** o `lote/entrada.txt` saiu igual à `lote/saida_esperada.txt`.
- **Quebras simuladas:** refiz três das 14 da Liliane, e o número de falhas do `AvisosTest` bateu com a tabela dela:
  - aviso com o CO₂ do perfil pedido: 2;
  - `removerInteressadoEmStatus` sem efeito: 1;
  - auditoria com `=` em vez de `+=`: 1.
- **8.7:**
  - a tabela dos 7 passos está coberta, com as contagens da central, do cliente e da auditoria conferidas depois de
    cada passo, inclusive os 35,65 do perfil vigente no passo 6;
  - os cinco "outros casos" estão cobertos: 98,20 com dois transportes, "sem posicao" no log, interessado removido,
    cópias de `getLog()`/`getMensagens()` e aviso imutável da 2.1.4.
- **6.3:** os textos do log e das mensagens batem com a `CentralDeControle` e o `Cliente`. O teste do cliente removido
  cobre também a troca de assinatura do cenário 8.
- **8.8:** o nome `AvisosTest` é o da tabela de rastreabilidade.
- **Checklist da skill:** nenhuma linha passa de 120 caracteres, e não aparece `enum`, `Map`, `Set`, lambda nem
  `instanceof`.

**Depois da revisão:**
- **Aprovação:** deixada no GitHub com esse resumo.
- **Merge:** feito na `dev` (`f2144ee`), com merge commit e sem apagar a branch.
- **Recado ao Murilo:** `inbox/murilo/2026-12-03-de-ale-pr-163-mesclado-sincronizar-quadro.md` (commit `cdd1d77`).
- **Branch atualizada:** a `logitech/alexsant22` recebeu a `dev` (`cc9f4d7`) e foi enviada ao GitHub. A primeira
  tentativa do `git pull` falhou com "no candidates for merging" sem mudar nada, e a segunda funcionou.

## Decisões tomadas
- **Aprovar o #163 sem pedir mudanças:** os testes seguem a 8.7 e a 6.3, e as quebras simuladas que refiz deram o
  número de falhas que a Liliane informou.
- **Não pedir ajuste da origem:** o `transporteDoExemplo()` usa origem "Sao Paulo", a da 8.6, e o teste dos dois
  transportes cita "encomendas 1 e 3 do gabarito", cuja origem é Curitiba. O CO₂ não depende da origem, então o valor
  está certo. Ficou como detalhe opcional na revisão. Alternativa descartada: pedir que a Liliane trocasse a origem,
  o que atrasaria o merge sem mudar nenhum resultado.
- **Mesclar com uma aprovação só (a do Alexandre):** o `CLAUDE.md` põe o Alexandre como reviewer de todo PR da
  Liliane, e os PRs anteriores também foram mesclados com uma aprovação. Alternativa descartada: esperar o Murilo.
  Se ele achar algo, entra um PR de correção.

## Erros e rejeições da IA
Nenhum.

## Pendências
- **Murilo:** rodar o `/sincronizar-quadro`. Os recados pendentes dele são estes:
  - PR #160: o recado do PR aberto e o do merge;
  - PR #163: o recado da Liliane e o do merge.
- **Murilo:** marcar como concluído o recado `inbox/grupo/2026-12-02-de-murilo-distancia-enorme-infinity.md`, que os
  três já responderam ("imprimir como está").
- **Sem PR aberto no repositório**, depois do merge do #163.

## Próximos passos
- **Quadro:** conferir o que falta para a Etapa 2 (entrega em 04/12), já com o quadro sincronizado pelo Murilo.
- **Lote:** acompanhar o T41 (stress test do lote), que depende da decisão do `Infinity`.
