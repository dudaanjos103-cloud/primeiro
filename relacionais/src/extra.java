import java.util.Scanner;

public class extra {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int idade;
        System.out.println("Digite sua idade: ");
        idade = input.nextInt();

        if(idade >= 3 &&  <= 5){
            System.out.println("Você pertence ao grupo FRALDINHA");
        } else if (idade >= 6 && <= 8){
            System.out.println("Você pertence ao grupo DENTINHO");
        }

    }
}
