# Operadores condicionais

As **estruturas de condição (if, else if, else, switch case)** são fundamentais em qualquer linguagem de programação. Elas permitem que os desenvolvedores controlem o fluxo do programa com base em **condições específicas.**

---

## 1) Estrutura if

A estrutura **if** em Java permite executar um bloco de código **se uma condição for avaliada como verdadeira (true).**

**Exemplos:**
```java
int idade = 18;

if (idade >= 18) {
    System.out.println("Você é maior de idade.");
}
```

## 2) Estrutura else if 

Para lidar com múltiplas condições, usamos as estruturas **else if e else.**

**Exemplos:**
```java
int idade = 18;

if (idade < 18) {
    System.out.println("Você é menor de idade.");
} else if (idade == 18) {
    System.out.println("Você tem exatamente 18 anos.");
} else {
    System.out.println("Você é maior de idade.");
}
```

## 3) Estrutura else

O else (que significa "senão" em inglês) é um comando de controle de fluxo na programação usado para definir um caminho alternativo quando uma condição "se" (if) não é atendida. Ele funciona em par com o if: se o if for falso, o else é executado automaticamente. O else nunca trabalha sozinho, ele sempre precisa de um if anterior para saber qual é o cenário contrário. 

**Exemplos:**
```java
if condicao:
  // executa se for verdadeiro
else:
  // executa se a condição do if for falsa
```

## 4) Estrutura switch case

A estrutura switch-case é uma forma alternativa de lidar com múltiplas condições em Java. Ela permite avaliar uma expressão e executar diferentes blocos de código com base nos valores possíveis dessa expressão.

**Exemplos:**
```java
int diaDaSemana = 3;
String nomeDoDia;
switch (diaDaSemana) {
    case 1:
        nomeDoDia = "Domingo";
        break;
    case 2:
        nomeDoDia = "Segunda-feira";
        break;
    case 3:
        nomeDoDia = "Terça-feira";
        break;
    case 4:
        nomeDoDia = "Quarta-feira";
        break;
    case 5:
        nomeDoDia = "Quinta-feira";
        break;
    case 6:
        nomeDoDia = "Sexta-feira";
        break;
    case 7:
        nomeDoDia = "Sábado";
        break;
    default:
        nomeDoDia = "Dia inválido";
}
System.out.println("Hoje é " + nomeDoDia);
```