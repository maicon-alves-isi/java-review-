# Tipos de Dados em Java

Os **tipos de dados** desempenham um papel fundamental na definição e manipulação de informações dentro de um programa.  
Eles determinam **o que pode ser armazenado**, **como é armazenado na memória** e **quais operações podem ser feitas** com aquele valor.

---

## 1) Tipos de Dados Primitivos (8)

Os **tipos primitivos** representam os valores mais básicos que a linguagem consegue manipular diretamente.  
Eles **não são objetos** e possuem **tamanho fixo**.

### ✅ Inteiros (números sem casas decimais)

| Tipo   | Bits | Intervalo aproximado |
|--------|------|-----------------------|
| `byte` | 8    | -128 a 127 |
| `short`| 16   | -32.768 a 32.767 |
| `int`  | 32   | -2.147.483.648 a 2.147.483.647 |
| `long` | 64   | valores bem maiores |

**Exemplos:**
```java
byte idade = 32;
short ano = 2026;
int quantidade = 1500;
long populacao = 2147483648L; // use "L" para long
```

### ✅ Reais (ponto flutuante / números com casas decimais)

| Tipo     | Bits | Observação                    |
| -------- | ---- | ----------------------------- |
| `float`  | 32   | usar sufixo `f` (`3.14f`)     |
| `double` | 64   | padrão para decimais (`3.14`) |

**Exemplos:**
```java
float altura = 1.75f;
double salario = 3500.90;
```

#### **Observação:** para dinheiro e valores que exigem alta precisão, prefira BigDecimal, pois float/double podem gerar erros de arredondamento.

### ✅ Caracteres e Lógico

| Tipo      | Bits | O que representa                   |
| --------- | ---- | ---------------------------------- |
| `char`    | 16   | 1 caractere Unicode (`'A'`, `'ç'`) |
| `boolean` | -    | verdadeiro/falso (`true`/`false`)  |

**Exemplos:**
```java
char inicial = 'A';
boolean ativo = true;
```

## 2) Tipos de Referência (Objetos)

Tudo que não é **primitivo** em Java é um **tipo de referência**, ou seja:
em vez de guardar o valor diretamente, a variável guarda uma referência (endereço) para um objeto na memória.

### **Regra prática:**
- Primitivos guardam o valor “direto”

- Referências guardam “um ponteiro” para o objeto

### ✅ String (texto)

Strings representam sequências de caracteres.

```java
String nome = "Andrei";
String mensagem = "Olá, mundo!";
```

### ✅ Arrays (coleções de tamanho fixo)

Arrays representam coleções ordenadas de elementos do mesmo tipo.
```java
int[] notas = {10, 8, 9};
String[] alunos = {"Ana", "João", "Maria"};
```

### ✅ Classes / Objetos (definidos por você)

Você pode criar seus próprios tipos com class.

```java
Aluno aluno = new Aluno();
Pessoa pessoa = new Pessoa();
```

### ✅ Wrappers (versões objeto dos primitivos)

Wrappers são úteis quando você precisa usar tipos primitivos em estruturas que exigem objetos (ex.: Collections).
Eles representam os primitivos como objetos:

- Byte, Short, Integer, Long

- Float, Double

- Character, Boolean
```java
Integer idade = 32;     // wrapper do int
Double valor = 99.90;   // wrapper do double
Boolean ok = true;      // wrapper do boolean
```

### ✅ Collections (estruturas prontas do Java)

Coleções são estruturas mais flexíveis que arrays:

List → lista ordenada (permite repetidos)

Set → conjunto (não repete elementos)

Map → chave-valor
```java
import java.util.*;

List<String> nomes = List.of("Andrei", "Carlos");
Set<Integer> ids = Set.of(1, 2, 3);
Map<String, Integer> estoque = Map.of("Teclado", 10, "Mouse", 20);
```

### ✅ Enums (valores fixos e controlados)

Enums são ótimos para representar estados e categorias com valores bem definidos.
```java
enum Status { ATIVO, INATIVO }

Status status = Status.ATIVO;
```

