import java.util.Scanner;

public class entradaDados {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // declaração
        int idade;
        double altura;
        String nomeCompleto;
        // pergunta
        System.out.println("Digite sua idade ");
        idade = input.nextInt();
        System.out.println("Digite sua altura ");
        altura = input.nextDouble();
        input.nextLine();
        System.out.println("Digite seu nome completo ");
        nomeCompleto = input.nextLine();
        System.out.println("Nome " + nomeCompleto + " Idade " + idade + " Altura " + altura);

    }

}
