import java.util.Scanner;
public class atividade {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // declaracao e entrada
        int maior;
        int n1;
        System.out.println("Digite um número inteiro : ");
        n1 = input.nextInt();
        int n2;
        System.out.println("Digite outro número inteiro : ");
        n2 = input.nextInt();
        int n3;
        System.out.println("Digite mais um número : ");

        // processamento
        maior = n1;
        if(maior < n2){
            System.out.println("O maior número é o n2: " + n2);
        }
        else if (maior < n3) {
            System.out.println("O maior número é o n3 " + n3);
        }
        else{
            System.out.println("O maior número é o n1 " + n1);
        }
    }

}
