# Como executar o LogiTech

| Item | Valor |
|---|---|
| JDK | 26 (testado com o 26.0.2) |
| Classe principal | `br.edu.ifsp.logitech.Main` |
| Pasta dos comandos | `LogiTech/` (a que contém `src`, `test`, `lib` e `lote`) |
| Entrada | entrada padrão (`System.in`), uma encomenda por linha |
| Saída | saída padrão, uma linha por encomenda e o `RELATORIO` no fim |

O código fica em pacotes, por isso o `java Main < entrada.txt` do enunciado vira
`java -cp out br.edu.ifsp.logitech.Main < entrada.txt`. O programa não usa nenhuma biblioteca externa. O JAR da pasta
`lib` é o JUnit, usado só pelos testes.

## 1. Compilar e executar no Windows (Prompt de Comando)

Abra o **Prompt de Comando** (`cmd`) na pasta `LogiTech` e rode:

```bat
javac -encoding UTF-8 -sourcepath src -d out src\br\edu\ifsp\logitech\Main.java
java -cp out br.edu.ifsp.logitech.Main < lote\entrada.txt
```

Para usar outra base, troque `lote\entrada.txt` pelo caminho dela, entre aspas se tiver espaços:

```bat
java -cp out br.edu.ifsp.logitech.Main < "C:\caminho da base\base.txt"
```

**Atalho:** o `executar.cmd` compila e executa de uma vez.

```bat
.\executar.cmd lote\entrada.txt
```

### No PowerShell

O PowerShell não aceita o `<`. Compile com o mesmo `javac` acima e execute pelo `cmd /c`, ou use o `executar.cmd`:

```powershell
cmd /c "java -cp out br.edu.ifsp.logitech.Main < lote\entrada.txt"
```

**Prefira o `cmd /c` ao `Get-Content entrada.txt | java ...`.** No Windows PowerShell 5.1, o `Get-Content` troca os
acentos e, conforme a configuração, põe um caractere invisível (BOM) no começo da entrada. O programa ignora esse BOM
e os resultados saem certos, mas o `>` do PowerShell 5.1 grava a saída em UTF-16, e aí o `fc` da seção 4 acusa
diferença em todas as linhas.

## 2. Compilar e executar no Linux ou no macOS

Na pasta `LogiTech`:

```sh
javac -encoding UTF-8 -sourcepath src -d out src/br/edu/ifsp/logitech/Main.java
java -cp out br.edu.ifsp.logitech.Main < lote/entrada.txt
```

## 3. Executar no IntelliJ

1. Abra a pasta `LogiTech` como projeto, com o JDK 26.
2. Na `Main.java`, clique no triângulo verde ao lado de `public class Main` e escolha **Modify Run Configuration...**
3. Em **Modify options**, marque **Redirect input**.
4. No campo **Redirect input from**, escolha `lote/entrada.txt` (ou a base desejada).
5. Confira se **Working directory** é a pasta `LogiTech` e clique em **OK**.
6. Selecione **Main** no topo da janela e execute (`Shift+F10`).

Se o programa ficar parado sem imprimir nada, ele está esperando o teclado: o redirecionamento não foi aplicado.

## 4. Conferir a saída

O lote de exemplo (`lote/entrada.txt`) tem a saída esperada em `lote/saida_esperada.txt`.

Windows (`cmd`):

```bat
java -cp out br.edu.ifsp.logitech.Main < lote\entrada.txt > out\saida_obtida.txt
fc lote\saida_esperada.txt out\saida_obtida.txt
```

Linux ou macOS:

```sh
java -cp out br.edu.ifsp.logitech.Main < lote/entrada.txt > out/saida_obtida.txt
diff lote/saida_esperada.txt out/saida_obtida.txt
```

O `fc` não deve encontrar diferenças, e o `diff` não deve imprimir nada. A última linha da saída é:

```
RELATORIO;4226144,34;4443,26;2546549,51;16;32
```

Com a entrada vazia, a saída é só `RELATORIO;0,00;0,00;0,00;0;0`.

## 5. Rodar os testes (JUnit 5)

Windows (`cmd` ou PowerShell), na pasta `LogiTech`:

```bat
javac -encoding UTF-8 -cp lib\junit-platform-console-standalone-1.14.5.jar -sourcepath src -d out-test test\br\edu\ifsp\logitech\testes\*.java
java -jar lib\junit-platform-console-standalone-1.14.5.jar execute --class-path out-test --scan-class-path
```

Linux ou macOS:

```sh
javac -encoding UTF-8 -cp lib/junit-platform-console-standalone-1.14.5.jar -sourcepath src -d out-test test/br/edu/ifsp/logitech/testes/*.java
java -jar lib/junit-platform-console-standalone-1.14.5.jar execute --class-path out-test --scan-class-path
```

O resumo no fim deve mostrar `0 tests failed`. No IntelliJ, clique com o botão direito na pasta `test` e escolha
**Run 'All Tests'**.

## 6. Cuidados com os arquivos

- **Arquivo de entrada:** salve em **UTF-8**, com ou sem BOM. O BOM é o caractere invisível que alguns editores do
  Windows gravam no começo do arquivo, e o programa o ignora.
- **Pasta de trabalho:** os caminhos relativos partem da pasta em que o comando é digitado ou, no IntelliJ, do campo
  **Working directory**. Nos dois casos, use `LogiTech/`.
- **`modais.txt`:** a versão atual não lê esse arquivo. Ele só existe se o cenário de evolução 7.6 do Documento de
  Projeto (modal vindo de configuração externa) for implementado, e fica direto em `LogiTech/`, não em `src/`.
