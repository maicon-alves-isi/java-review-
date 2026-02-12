public class DataTypes {
  public static void main(String[] args) {
      // Inteiros
      byte idade = 32;
      short ano = 2026;
      int quantidade = 1500;
      long populacao = 2147483648L;

      // Reais
      float altura = 1.75f;
      double salario = 3500.90;

      // Caracteres e Lógico
      char inicial = 'A';
      boolean ativo = true;

      char lineBreak = 13;
      System.out.print(lineBreak);
      
      // Texto
      String nome = "Andrei";
      String mensagem = "Olá, mundo!";

      // Arrays
      int[] notas = {10, 8, 9};
      String[] alunos = {"Ana", "João", "Maria"};

      // Classes
      Aluno aluno = new Aluno();
      Pessoa pessoa = new Pessoa();

      // Enum
      enum Status { ATIVO, INATIVO }
      Status status = Status.ATIVO;

  }
}