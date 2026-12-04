---
data: 2026-12-01
autor: Alexandre Santos
assunto: T25 a T28 (modais, valores base, sobretaxa, perfis) e Encomenda, PR #96
---

## Resumo

A sessão começou com o `/atualizar-branch`, que trouxe o recado de prioridade máxima do Murilo
(`inbox/ale/2026-12-01-de-murilo-prioridade-t25.md`): fazer o T25 antes dos outros cartões, porque a T23 e a T24 dele
só começam com o PR na `dev`. O Alexandre assumiu a `Encomenda`, que nenhum cartão citava. O T25 sozinho não destrava
o Murilo, porque a `FabricaDeCodigos` cria os perfis (T28) e o construtor da `Encomenda` recebe um `Perfil`. Por isso
o PR #96 (`logitech/alexsant22` → `dev`, reviewers Liliane e Murilo) levou o T25, o T26, o T27, o T28 e a `Encomenda`
juntos, no commit `2aa19da`. Os 22 testes passam: 8 da `MainTest` e 14 novos.

Classes criadas, todas seguindo o catálogo 2.2.1 e 2.2.2 e os diagramas 3.2 e 3.3:

- `model.calculo`:
  - `Modal` (abstrata), com `freteBase`, `tempoBase`, `co2Base`, `excedeCapacidade` e as seis etapas
    `protected abstract`;
  - `Rodoviario`, `Aereo` e `Aquaviario`, com os números da RN 2;
  - `PerfilPorMultiplicadores` (abstrata), e `Economico`, `Rapido` e `Ecologico`, com os números da RN 4.
- `model.calculo.interfaces`: `Perfil`.
- `model.transporte`: `Encomenda`, com o construtor da 3.3 e sete getters.
- Testes: `ModalTest`, `PerfilTest` e `EncomendaTest`. Cobrem o gabarito da RN 12, a sobretaxa com 1000 kg exatos,
  1001 kg e distância 0, o `excedeCapacidade` no limite e logo acima, e os perfis na base 100.
- Os `.gitkeep` de `model/calculo`, `model/calculo/interfaces` e `model/transporte` saíram.

A descrição do PR #96 explica por que a variação por modal é resolvida por polimorfismo, sem `instanceof`, como o
Murilo pediu. O texto cobre:

- a exigência da ET 3.2;
- o Template Method da `Modal`;
- a ligação dinâmica quando quem chama guarda o tipo `Modal`;
- o exemplo `excedeCapacidade(6000)`, que dá `true` no aéreo e `false` no rodoviário;
- o cenário do ferroviário (7.1);
- a tabela 4.3, em que o tipo concreto aparece só para criar o objeto.

Inbox, enviada direto para a `dev` no commit `7c09db5`:

- a Resposta no recado de prioridade, com o status mudado para `aceito`;
- o recado `inbox/murilo/2026-12-01-de-ale-sincronizar-quadro-pr-96.md`.

O workflow abriu a issue #97 para o Murilo.

## Decisões tomadas

1. **Um PR só para o T25 a T28 e a `Encomenda`.** O T25 sozinho não destravava a T23 e a T24, e os quatro cartões são
   do Alexandre e pequenos. Alternativa descartada: um PR por cartão, que faria o Murilo esperar vários merges.
2. **A `Encomenda` entra sem o `calcular(perfil)`.** O método devolve `ResultadoCalculo`, que é do T29 (Murilo). A
   T23 e a T24 usam só o construtor e os getters. Alternativa descartada: o Alexandre criar o `ResultadoCalculo`
   antes, entrando num cartão do Murilo. **Mudança de rumo** para a seção "Do projeto ao código".
3. **Constante `KG_POR_TONELADA` (1000) em `Modal`**, para o `peso / 1000` do CO₂ não ser número mágico. Ela não
   está no catálogo da 2.2.1. Alternativa descartada: escrever `/ 1000` direto na fórmula. **Mudança de rumo** para
   "Do projeto ao código".
4. **As etapas devolvem o número direto** (`return 1.50;`), sem constante, como a 7.1 descreve ("escrever o `return`
   de cada etapa"). O nome do método dá o significado, e o ferroviário ao vivo fica mais curto. Alternativa
   descartada: seis constantes por modal, que dobram o arquivo e o tempo do cenário 1.
5. **Constantes da sobretaxa `private static final`**, como o `-` do diagrama 3.2. Ninguém de fora usa os valores,
   então elas não precisam ser públicas.
6. **O T28 fica parcial.** Os perfis estão prontos, mas a "troca em execução" é o `trocarPerfil` do `Transporte`, que
   depende do T30.

## Erros e rejeições da IA

- **Erro (processo): o Claude apagou a pasta `LogiTech/out` inteira, de novo.** Antes de rodar os testes pelo terminal,
  usou `rm -rf out out-test` duas vezes, o que apagou também a `LogiTech/out/vscode`, saída do compilador do VS Code.
  É o mesmo erro da T22, registrado em `docs/relatorio_ia_notas.md`. O próprio Claude percebeu ao ler o relatório no
  `/salvar-memoria`. O VS Code recompilou sozinho as classes do `src`, mas as dos testes sumiram, e o "Run Test" pode
  falhar até recompilar. Correção daqui em diante: compilar em `out-terminal` e `out-test` e apagar só essas pastas.
- **Erro (processo): o Claude encadeou comandos de git sem conferir o estado.** Para enviar os recados à `dev`, mandou
  `git switch dev` com o recado do Alexandre alterado no disco. O switch falhou, e o `git push origin dev` seguinte
  tentou enviar a `dev` local, que estava atrás da remota. O GitHub recusou, e nada mudou. O Claude percebeu na saída
  e refez com `git stash`, `switch`, `pull`, `stash pop`, conferiu que o commit tinha só os dois arquivos da inbox e
  então enviou.

## Pendências

- **Merge do PR #96**, que depende da revisão da Liliane e do Murilo. Depois do merge:
  - avisar o Murilo para rodar o `/sincronizar-quadro`;
  - marcar o recado `inbox/ale/2026-12-01-de-murilo-prioridade-t25.md` como `concluido`, o que fecha a issue #95.
- **`calcular(perfil)` da `Encomenda`**, depois do T29 do Murilo (`ResultadoCalculo` e `arredondar`).
- **Resto do T28** (troca de perfil em execução), junto do `Transporte`, depois do T30.
- **Anotar na seção "Do projeto ao código"** (T43): a `Encomenda` provisoriamente sem `calcular` e a constante
  `KG_POR_TONELADA`.
- **Commit de merge local `6cac2c9`** na `logitech/alexsant22`, ainda não enviado. Ele só traz os recados da `dev`.
- **Testes no VS Code:** recompilar o projeto (Java: Rebuild Projects) para o "Run Test" achar as classes de teste em
  `out/vscode`.

## Próximos passos

1. `git pull origin dev` na `logitech/alexsant22` e conferir as revisões do PR #96.
2. Começar o T30 (status do transporte e transições: `Status`, `Aguardando`, `EmTransito`, `Entregue`), que destrava
   o resto do T28 e o T31 da Liliane.
3. Depois do T29, acrescentar o `calcular(perfil)` na `Encomenda`, com o `EncomendaTest` dos valores finais do
   gabarito.
