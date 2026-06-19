import java.util.Scanner;

public class atividade5 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int minutos;
        // entrada
        System.out.println("Digite o valor total de minutos: ");
        minutos = input.nextInt();
        // conta
        double horas = minutos / 60;
        double minutosrestantes = horas % 60;
        // saída
        System.out.println("A quantidade de minutos convertida para horas é de: " + horas + minutosrestantes );

    }
}