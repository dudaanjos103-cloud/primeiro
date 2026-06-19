import java.util.Scanner;

public class atividade1 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // input
        double nota1;
        double nota2;
        double nota3;
        // perguntas
        System.out.println("Digite sua primeira nota: ");
        nota1 = input.nextDouble();
        System.out.println("Digite sua segunda nota: ");
        nota2 = input.nextDouble();
        System.out.println("digite sua terceira nota: ");
        nota3 = input.nextDouble();
        // calculo
        double media = (nota1 + nota2 + nota3 ) / 3;
        // saída
        System.out.println("Sua média final é " + media );






    }
}
