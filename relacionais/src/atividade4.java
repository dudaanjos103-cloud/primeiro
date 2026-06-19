import java.util.Scanner;


public class atividade4 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // entrada de variaveis
        double produto;
        System.out.println("Digite o valor do produto : ");
        produto = input.nextDouble();
        // conta
        double conta = produto * 0.07;
        double desconto = produto - conta;
        System.out.println("O valor final do seu produto com 7% de desconto é : R$ " + desconto);
    }

}
