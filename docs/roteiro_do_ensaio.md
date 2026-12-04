# Roteiro do ensaio dos cenários de evolução (T45)

**Para quê:** na defesa, o professor pode pedir que qualquer um de nós implemente um cenário da seção 7 do Documento
de Projeto ao vivo, em no máximo 5 minutos. Este roteiro diz, cenário por cenário, o que digitar, o que rodar e o que
deve aparecer, para o ensaio ser só cronometrar.

**Como foi conferido (Alexandre, com o Claude, 2026-12-03):** cada cenário foi aplicado numa cópia da `dev` no merge do
PR #169 (`7f6f3c5`), compilado e rodado com as linhas de entrada abaixo. Depois a suíte JUnit foi rodada inteira, e a
cópia foi descartada. O código de cada bloco é o que compilou. As saídas esperadas são as que o programa deu, e todas
conferem com as contas à mão da seção 7. Os tempos são **estimativas** pelo método da 7.13. O tempo real é o do
cronômetro no ensaio.

## 1. Quem ensaia o quê

| Quem | Cenário | Por quê |
|---|---|---|
| Alexandre | 7.4, SMS por região | O mais arriscado da 7.13, que manda ensaiar primeiro |
| Murilo | 7.1, ferroviário | Com as constantes do PR #167 ele passa de 5 min digitado do zero. O Murilo sugeriu duplicar o `Rodoviario` |
| Liliane | 7.7, CANCELADO | No limite da 7.13. A Liliane escreveu a 7.5 a 7.8 |

Na defesa, o professor escolhe o cenário, então vale cada um passar também pelos outros depois do seu.

## 2. Antes de começar

1. `git switch logitech/<usuario>` e `git pull origin dev`. O projeto precisa compilar e os 208 testes precisam passar.
   **O `git status` precisa estar limpo:** commite ou guarde com `git stash` o que estiver pendente, porque o passo 5
   desfaz toda mudança não commitada, e não só a do ensaio.
2. No IntelliJ, deixe pronta a configuração de Run da `Main` com **Redirect input** (`COMO_EXECUTAR.md`, seção 3).
3. Crie um arquivo `LogiTech/ensaio.txt` e aponte o Redirect input para ele. As linhas de cada cenário vão nele.
4. Escolha os números fictícios antes de ligar o cronômetro (7.1 e 7.2).
5. **O ensaio não é commitado.** No fim, desfaça tudo de um destes jeitos e confira com `git status` que nada sobrou.
   - **IntelliJ, Git > Rollback:** se ele perguntou "Add file to Git?" e você aceitou, a classe nova está adicionada ao
     Git. Marque no Rollback a opção de apagar as cópias locais dos arquivos adicionados (*Delete local copies of the
     added files*). O Rollback não apaga arquivo que o Git não acompanha, como o `ensaio.txt` ou uma classe em que você
     recusou o "Add file to Git?": apague esses pelo painel Project.
   - **Terminal, na pasta do projeto:** `git reset`, `git checkout -- .` e `git clean -fd`, nessa ordem. O `git reset`
     tira do Git o que o IntelliJ adicionou, o `checkout` desfaz as classes alteradas, e o `clean` apaga os arquivos
     novos. Por isso o `git status` precisa estar limpo antes de começar (item 1).

**Atalhos que entram na conta:**
- Alt+Enter: "Implement methods" e `import`;
- Ctrl+O: "Override methods";
- Alt+Insert: "Generate", por exemplo um construtor;
- Ctrl+F9: compilar;
- Ctrl+C e Ctrl+V sobre uma classe no painel Project: duplicar a classe com outro nome.

## 3. Resumo

| Cenário | O que muda | Estimativa (7.13) | Na 7.13 (Etapa 1) | Testes depois da mudança |
|---|---|---|---|---|
| 7.1 Ferroviário, duplicando o `Rodoviario` | 1 classe criada, a fábrica | ~3 min 30 s | ~3 min 40 s | 208 passam |
| 7.1 Ferroviário, digitado do zero | o mesmo | ~5 min 10 s | — | 208 passam |
| 7.2 Corporativo, duplicando o `Economico` | 1 classe criada, a fábrica | ~2 min 45 s | ~3 min | 208 passam |
| 7.3 Troca do perfil ativo | nada | ~1 min | ~1 min | — |
| 7.4 SMS por região | 1 classe criada e 1 teste | **~5 min 20 s** | ~6 min | 209 passam |
| 7.5 Simulação | nada | ~1 min | ~1 min | — |
| 7.6 Configuração externa | 4 classes, 41 linhas | **~9 min 30 s, não cabe** | ~9 min 30 s | 208 passam |
| 7.7 CANCELADO | 1 classe criada, 4 alteradas, 1 teste | **~5 min 55 s** | ~5 min 30 s | 209 passam |
| 7.8 Troca de assinatura | nada | ~1 min | ~1 min | — |
| 7.9 Peso mínimo | o `InterpretadorDeLinha` | ~2 min 25 s | ~2 min | 208 passam |
| 7.10 Sobretaxa de 8% | o `Modal` | ~2 min | ~2 min | **13 falham, e é o esperado** |
| 7.11 PREMIUM, duplicando o `Economico` | 1 classe criada, a fábrica | ~3 min 55 s | ~4 min | 208 passam |
| 7.12 Separador `,` | o `InterpretadorDeLinha` | ~3 min | ~3 min | **40 falham, e é o esperado** |

O que mudou desde a 7.13:
- **7.1:** as seis constantes do PR #167 levam o ferroviário digitado do zero a ~5 min 10 s. Duplicando o
  `Rodoviario`, as constantes e os seis métodos já vêm prontos, e só os valores mudam.
- **7.7:** o teste mínimo passou a conferir a mensagem do cliente, como pede o passo 6 da 7.7. São três linhas a
  mais, e o teste vai de 90 s para 120 s na conta.
- **7.9:** o motivo entra como constante, como os outros seis (9.3.7).

## 4. Os cenários

### 7.1 Ferroviário (Murilo)

1. No painel Project, Ctrl+C no `Rodoviario` e Ctrl+V no mesmo pacote, com o nome `Ferroviario`.
2. Trocar os seis valores. Os do ensaio foram estes:
   ```java
   private static final double CUSTO_POR_KM = 0.80;
   private static final double CUSTO_POR_KG = 0.10;
   private static final double VELOCIDADE = 50;
   private static final double MANUSEIO = 6;
   private static final double FATOR_EMISSAO = 0.020;
   private static final double CAPACIDADE_MAXIMA = 50000;
   ```
3. Na `FabricaDeCodigos`, depois do `AQUAVIARIO`, escrever a linha abaixo e fazer o `import` com Alt+Enter:
   ```java
   this.modais.add(new CodigoDeModal("FERROVIARIO", new Ferroviario()));
   ```
4. Compilar e rodar com estas linhas:
   ```
   10;FERROVIARIO;500;1000;Santos;Campinas;ECONOMICO
   11;FERROVIARIO;50001;10;A;B;ECONOMICO
   12;ferroviario;500;1000;A;B;ECONOMICO
   ```
   Saída:
   ```
   VALIDA;10;722,50;32,50;10,00
   REJEITADA;11;capacidade excedida
   REJEITADA;12;codigo inexistente
   RELATORIO;722,50;32,50;10,00;1;2
   ```
   Conta: frete (1000 × 0,80 + 500 × 0,10) × 0,85 = 722,50; tempo (1000/50 + 6) × 1,25 = 32,50; CO₂ 0,5 × 1000 ×
   0,020 = 10,00.

**Para explicar:** o `Ferroviario` não herda do `Rodoviario`, que é só o modelo copiado. Os dois estendem `Modal`, e
a sobretaxa vale para o modal novo sem ele saber dela (7.1, alternativa descartada).

### 7.2 Corporativo

1. Duplicar o `Economico` como `Corporativo` e trocar os três multiplicadores. No ensaio: 0.95, 1.10 e 0.90.
2. Na `FabricaDeCodigos`, depois do `ECOLOGICO`, com o `import`:
   ```java
   this.perfis.add(new CodigoDePerfil("CORPORATIVO", new Corporativo()));
   ```
3. Rodar `20;RODOVIARIO;500;1000;Curitiba;Recife;CORPORATIVO`. Saída: `VALIDA;20;1615,00;20,53;27,90`
   (1700 × 0,95; 18,667 × 1,10; 31 × 0,90).

### 7.3, 7.5 e 7.8: sem código

Basta rodar os testes que já existem e mostrar o que eles conferem:

| Cenário | Testes |
|---|---|
| 7.3 Troca do perfil ativo | `TransporteTest`: `trocaParaRapidoEmAguardandoMudaOsValoresAtuais`, `trocaEmTransitoEAceita`, `trocaEmEntregueERejeitadaEOPerfilNaoMuda` |
| 7.5 Simulação | `TransporteTest`: `simularRapidoDevolveOsValoresDeleENaoMudaOsAtuais` (2380,00 / 14,93 / 35,65, com o atual em 1445,00 / 23,33 / 31,00), `simularNaoAvisaNinguem` |
| 7.8 Troca de assinatura | `AvisosTest`: `clienteRemovidoNaoRecebeMaisEONovoPassaAReceber` |

### 7.4 SMS por região (Alexandre)

1. Criar `AlertaSmsPorRegiao` em `model.aviso`, com `implements InteressadoEmPosicao`.
2. Escrever os seis atributos. O construtor sai pelo Alt+Insert, com os quatro limites.
3. Alt+Enter para o `posicaoMudou` e escrever a regra.
4. O `getMensagens()` pode ser copiado do `Cliente`.

```java
package br.edu.ifsp.logitech.model.aviso;

import br.edu.ifsp.logitech.model.aviso.interfaces.InteressadoEmPosicao;
import br.edu.ifsp.logitech.model.transporte.Posicao;

import java.util.ArrayList;
import java.util.List;

public class AlertaSmsPorRegiao implements InteressadoEmPosicao {
    private double latitudeMinima;
    private double latitudeMaxima;
    private double longitudeMinima;
    private double longitudeMaxima;
    private boolean estavaNaRegiao = false;
    private List<String> mensagens = new ArrayList<>();

    public AlertaSmsPorRegiao(double latitudeMinima, double latitudeMaxima, double longitudeMinima,
                              double longitudeMaxima) {
        this.latitudeMinima = latitudeMinima;
        this.latitudeMaxima = latitudeMaxima;
        this.longitudeMinima = longitudeMinima;
        this.longitudeMaxima = longitudeMaxima;
    }

    @Override
    public void posicaoMudou(Aviso aviso) {
        Posicao posicao = aviso.getPosicao();
        boolean estaNaRegiao = posicao.getLatitude() >= this.latitudeMinima
                && posicao.getLatitude() <= this.latitudeMaxima
                && posicao.getLongitude() >= this.longitudeMinima
                && posicao.getLongitude() <= this.longitudeMaxima;
        if (estaNaRegiao && !this.estavaNaRegiao) {
            this.mensagens.add("SMS: encomenda " + aviso.getId() + " entrou na regiao");
        }
        this.estavaNaRegiao = estaNaRegiao;
    }

    public List<String> getMensagens() {
        return new ArrayList<>(this.mensagens);
    }
}
```

5. Teste mínimo, com uma posição fora e outra dentro, no `TransporteTest`, que já tem o `novoTransporte()` (encomenda
   de exemplo da 8.6). O `import` do `AlertaSmsPorRegiao` sai pelo Alt+Enter:
   ```java
   @Test
   public void alertaMandaSmsAoEntrarNaRegiao() {
       Transporte transporte = this.novoTransporte();
       AlertaSmsPorRegiao alerta = new AlertaSmsPorRegiao(-24, -23, -47, -46);
       transporte.adicionarInteressadoEmPosicao(alerta);

       assertTrue(transporte.atualizarPosicao(-10, -40));
       assertEquals(0, alerta.getMensagens().size());

       assertTrue(transporte.atualizarPosicao(-23.5, -46.6));
       assertEquals(1, alerta.getMensagens().size());
   }
   ```
   O `atualizarPosicao` devolve `boolean` e pode recusar a posição, então o teste confere o retorno (`/padrao-codigo`,
   bug 2). Passa junto com os 208.

   **Por que no `TransporteTest`:** o Documento (7.4, "Testes") prevê um `AlertaSmsPorRegiaoTest` próprio, com os dez
   casos da lista. Na defesa, o teste fica no `TransporteTest` só para caber nos 5 minutos: lá o `novoTransporte()` e os
   `import`s do JUnit já existem. Os outros casos entrariam depois, na classe própria.

**Para explicar:**
- o `aviso.getPosicao()` nunca chega `null` aqui, porque o transporte só avisa a posição depois de gravá-la;
- o `Transporte` não muda, e o alerta implementa só `InteressadoEmPosicao` (7.4, "Por que funciona").

**Atenção ao tempo:** ainda passa de 5 min na estimativa. O que mais pesa são os seis atributos e a condição dos quatro
limites. Se apertar, mostre o teste com a classe pronta e explique o restante.

### 7.6 Configuração externa: não cabe, explicar

A decisão da 7.13 continua: explicar a cadeia de criação e implementar na ordem fábrica → interpretador → processador
→ `Main`. O código abaixo foi conferido, para quem precisar mostrar a primeira parte.

**`FabricaDeCodigos`:**
- duas constantes: `MANTER_CAMPOS_VAZIOS = -1` e `PARTES_DA_CONFIGURACAO = 2`;
- o construtor sem parâmetro passa a ser `this(new ArrayList<>())`;
- o construtor novo, `FabricaDeCodigos(List<String> configuracao)`, faz as linhas fixas de hoje e depois o laço abaixo.

  ```java
  for (String linha : configuracao) {
      String[] partes = linha.split(";", MANTER_CAMPOS_VAZIOS);
      if (partes.length == PARTES_DA_CONFIGURACAO) {
          String codigoExterno = partes[0].trim();
          String codigoConhecido = partes[1].trim();
          if (!codigoExterno.isEmpty() && this.existeModal(codigoConhecido) && !this.existeModal(codigoExterno)) {
              this.modais.add(new CodigoDeModal(codigoExterno, this.criarModal(codigoConhecido)));
          }
      }
  }
  ```

**`InterpretadorDeLinha` e `ProcessadorDeLote`:** cada um ganha o construtor `(List<String> configuracao)`, que repassa
a lista ao colaborador que já cria. O construtor sem parâmetro passa a ser `this(new ArrayList<>())`.

**`Main`:**
- a constante `ARQUIVO_DE_MODAIS = "modais.txt"`;
- o bloco abaixo, antes de criar o processador.

  O `lerLinhas` reaproveitado também tira o BOM da primeira linha do arquivo.
  ```java
  List<String> configuracao = new ArrayList<>();
  try {
      configuracao = lerLinhas(new Scanner(new File(ARQUIVO_DE_MODAIS)));
  } catch (FileNotFoundException e) {
      // Sem o arquivo, ficam só os três códigos fixos (7.6, decisão 1).
  }
  ProcessadorDeLote processador = new ProcessadorDeLote(configuracao);
  ```

**Como rodar:** um `modais.txt` com `RODO;RODOVIARIO`, `AEREO;RODOVIARIO`, `;X` e `R;RODO`, na pasta `LogiTech/`, que é
a pasta de trabalho do Run e do `executar.cmd`. Com ele:
- `10;RODO;500;1000;Santos;Campinas;ECONOMICO` sai `VALIDA;10;1445,00;23,33;31,00`;
- o `R` sai igual;
- o `AEREO` continua aéreo: com 500 kg, 1000 km e `RAPIDO`, sai `7350,00;5,80;346,15`.

Sem o arquivo, o `RODO` sai `codigo inexistente`. Os 208 testes passam.

### 7.7 CANCELADO (Liliane)

1. Criar `Cancelado extends Status` em `model.status`. O `getNome()` sai pelo Alt+Enter, e o `permiteTrocaDePerfil()`
   pelo Ctrl+O:
   ```java
   public class Cancelado extends Status {

       @Override
       public boolean permiteTrocaDePerfil() {
           return false;
       }

       @Override
       public String getNome() {
           return "CANCELADO";
       }
   }
   ```
2. Em `Status`:
   ```java
   public Status cancelar() {
       return this;
   }
   ```
3. Em `Aguardando` e em `EmTransito`, com Ctrl+O. O de `EmTransito` pode ser copiado do `Aguardando`.
   ```java
   @Override
   public Status cancelar() {
       return new Cancelado();
   }
   ```
4. No `Transporte`, ao lado do `entregar()`:
   ```java
   public boolean cancelar() {
       return this.aplicarTransicao(this.status.cancelar());
   }
   ```
5. Teste mínimo no `TransporteTest`, com o `novoTransporte()`. Ele confere o que o passo 6 da 7.7 no Documento pede: o
   `true`, o nome `CANCELADO` e a mensagem do cliente. O `Cliente` já é importado no `TransporteTest`.
   ```java
   @Test
   public void cancelarEmAguardandoEAceito() {
       Transporte transporte = this.novoTransporte();
       Cliente cliente = new Cliente();
       transporte.adicionarInteressadoEmStatus(cliente);

       assertTrue(transporte.cancelar());
       assertEquals("CANCELADO", transporte.getStatus().getNome());
       assertEquals("Encomenda 1: status CANCELADO", cliente.getMensagens().get(0));
       assertFalse(transporte.iniciarTransito());
   }
   ```
   Passa junto com os 208. Os outros casos da 7.7 ("Testes": `EM_TRANSITO`, `ENTREGUE`, cancelar de novo,
   `trocarPerfil(...)`, a central e a auditoria) ficam fora dos 5 minutos.

**Para explicar:**
- o `Entregue` e o `Cancelado` herdam o `cancelar()` que devolve `this`, então cancelar depois da entrega, ou cancelar
  duas vezes, é rejeitado sem código novo;
- a auditoria não soma, porque o `Cancelado` herda o `contaParaAuditoria()` padrão.

**Atenção ao tempo:** com o cliente no teste, a estimativa passa de 5 min. O que mais pesa são as quatro classes
alteradas. Se apertar, escreva o teste sem as linhas do cliente e explique que a mensagem sai pelo `getNome()`, sem
mudar o `Cliente`.

### 7.9 Peso mínimo

1. No `InterpretadorDeLinha`, junto das outras constantes:
   ```java
   private static final String MOTIVO_PESO_MINIMO = "peso minimo";
   private static final double PESO_MINIMO_KG = 0.5;
   ```
2. Logo depois do `if` do `MOTIVO_PESO`:
   ```java
   if (peso < PESO_MINIMO_KG) {
       return this.rejeitar(identificador, MOTIVO_PESO_MINIMO);
   }
   ```
3. Rodar estas linhas:
   ```
   7;RODOVIARIO;0.4;10;A;B;ECONOMICO
   8;RODOVIARIO;0.5;10;A;B;ECONOMICO
   9;AEREO;0.3;-5;A;B;RAPIDO
   ```
   Saída: `REJEITADA;7;peso minimo`, `VALIDA;8;12,92;2,71;0,00` e `REJEITADA;9;peso minimo` (o peso vem antes da
   distância).

### 7.10 Sobretaxa de 8% acima de 2000 kg

1. No `Modal`, trocar `LIMITE_CARGA_PESADA_KG` para `2000` e `FATOR_SOBRETAXA` para `1.08`.
2. Rodar `1;RODOVIARIO;2000;100;A;B;ECONOMICO` e `2;RODOVIARIO;2001;100;A;B;ECONOMICO`. Saída:
   `VALIDA;1;807,50;4,58;12,40` e `VALIDA;2;872,47;4,58;12,41`.
3. **Se rodar os testes, 13 falham**, todos de sobretaxa. É o que a 7.10 prevê (decisão 3), porque a regra do enunciado
   mudou. Os valores novos que eles recebem são os da tabela da 7.10:
   - o gabarito 3 vai para 2310,00;
   - o rodoviário de 1001 kg vai para 467,84;
   - o aquaviário de 2000 kg com 0 km vai para 255,00.

### 7.11 PREMIUM

1. Duplicar o `Economico` como `Premium` e trocar os multiplicadores para 1.20, 0.90 e 1.00.
2. Declarar `private static final double FRETE_MINIMO = 50.0;`.
3. Ctrl+O no `aplicarFrete`:
   ```java
   @Override
   public double aplicarFrete(double base) {
       double frete = super.aplicarFrete(base);
       if (frete < FRETE_MINIMO) {
           return FRETE_MINIMO;
       }
       return frete;
   }
   ```
4. Na fábrica, com o `import`:
   ```java
   this.perfis.add(new CodigoDePerfil("PREMIUM", new Premium()));
   ```
5. Rodar:
   ```
   10;RODOVIARIO;10;10;A;B;PREMIUM
   11;RODOVIARIO;500;1000;A;B;PREMIUM
   12;RODOVIARIO;104;0;A;B;PREMIUM
   13;RODOVIARIO;105;0;A;B;PREMIUM
   ```
   Saída: `50,00;1,95;0,01` (piso), `2040,00;16,80;31,00`, `50,00;1,80;0,00` (49,92 sobe para o piso) e
   `50,40;1,80;0,00`.

### 7.12 Separador `,`

1. No `InterpretadorDeLinha`, trocar o `";"` do `split` por `","`.
2. Rodar uma base escrita com `,`. No ensaio foi o `lote/entrada.txt` inteiro, com cada `;` trocado por `,`, e a saída
   saiu **igual** ao `lote/saida_esperada.txt`, com `;`. O `10,5` da linha 22 vira dois campos e continua
   `formato invalido`.
3. **Se rodar os testes, 40 falham**, porque as entradas deles continuam com `;`. É o que a 7.12 prevê: reescrevê-las
   fica fora dos 5 minutos.

## 5. Registro do ensaio

Cada um preenche a sua linha depois de cronometrar. Se o tempo real ficar longe da estimativa, a diferença vai para a
seção 9 do Documento ("Do projeto ao código"), como a 7.13 pede.

| Cenário | Quem | Data | Tempo real | Compilou e saiu certo? | O que atrasou |
|---|---|---|---|---|---|
| 7.4 SMS por região | Alexandre | | | | |
| 7.1 Ferroviário | Murilo | | | | |
| 7.7 CANCELADO | Liliane | | | | |
