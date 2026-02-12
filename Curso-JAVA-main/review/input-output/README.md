# Entrada e saída de dados (I/O) em Java 

Basicamente é a forma como seu programa **recebe informações (entrada)** e como ele **mostra/salva informações (saída).**

---

## 1) Saída 

O objeto **System.out** representa a saída padrão, permitindo exibir dados no console quando executamos uma aplicação em Java. O System.out possui diversos métodos para gerar as saídas, sendo os mais utilizados os métodos **println, printf e print.**

### ✅ Método println()

O método System.out.println() gera uma string de texto, cria uma nova linha abaixo da atual e então posiciona o cursor nesta linha.

**Exemplos:**
```java
System.out.println("O Grêmio vai sair campeão.")
System.out.println("E o Inter não!")
```

### ✅ Método print() 

O método System.out.print() gera uma string de texto, porém diferentemente do método println, não cria uma nova linha abaixo da atual, deixando o cursor na mesma linha onde a string foi impressa.

**Exemplos:**
```java
System.out.print("O Grêmio vai sair campeão.")
System.out.print("E o Inter não!")
```

### ✅ Método printf() 

O método System.out.printf() mostra os dados na saída formatados. Um especificador de formato se inicia com o símbolo %, seguido por um caractere que representa o tipos de dado.

**Exemplos:**
```java
Double numDecimal = 23.8954;
int minhaIdade = 29;
String meuNome = "Renato Gaucho";
char gremio = 'G';

System.out.printf("Número = %.2f%n", numDecimal);
System.out.printf("Minha idade: %d%n", minhaIdade);
System.out.printf("Meu nome = %s%n", meuNome);
System.out.printf("Primeira letra = %C", gremio);
```

## 2) Entrada

Para ler as entradas de dados digitadas (teclado) pelo usuário, o Java precisa da classe Sacnner que faz parte do pacote java.util e fornece métodos para analisar dados de entrada em diferentes tipos primitivos, como inteiros, números de ponto flutuante, strings e outros. 

### ✅ Principais métodos 

|     Método     |         Tipo de leitura      |
|----------------|------------------------------|
| `nextInt()`    | lê um inteiro                |
| `nextDouble()` | lê número de ponto flutuante |
| `nextLine()`   | lê uma linha de texto        |

**Exemplos:**
```java
// Importar a classe Scanner no início do arquivo
import java.util.Scanner;

public class ExemploScanner {
  public static void main(String[] args) {
    // Criar uma instância do Scanner
    Scanner scanner = new Scanner(System.in);

    System.out.print("Digite seu nome: ");
    String name = scanner.nextLine();

    System.out.print("Digite sua idade: ");
    int age = scanner.nextInt();

    System.out.println("Seu nome é " + name + " e você tem " + age + " anos.");

    // Após terminar de usar o Scanner, é uma boa prática fechá-lo para liberar recursos do sistema.
    scanner.close();
  }
}
```