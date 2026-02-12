import java.util.Scanner;

public class InputOutput {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Digite seu nome: ");
    String name = scanner.nextLine();

    System.out.print("Digite sua idade: ");
    int age = scanner.nextInt();

    System.out.println("Seu nome é " + name + " e você tem " + age + " anos.");

    scanner.close();
  }
}