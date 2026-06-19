import java.util.Scanner;

public class atividade2 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // input
        int base;
        int altura;
        // perguntas
        System.out.println("Digite a base do triângulo: ");
        base = input.nextInt();
        System.out.println("Digite a altura do triângulo: ");
        altura = input.nextInt();
        // calculo
        int calculo = base * altura;
        int area = calculo / 2;
        // saida
        System.out.println("A área do triângulo é " + area);
    }

}
