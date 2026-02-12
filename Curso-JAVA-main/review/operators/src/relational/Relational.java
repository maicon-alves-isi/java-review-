public class Relational {
  public static void main(String[] args) {
    int a = 10;
    int b = 5;
    int c = 10;

    System.out.println(a == c); // true (10 é igual a 10)
    System.out.println(a == b); // false (10 não é igual a 5)
    System.out.println(a > b);  // true (10 é maior que 5)
    System.out.println(a <= c); // true (10 é menor ou igual a 10)
    System.out.println(b != a); // true (5 é diferente de 10)
  }
}