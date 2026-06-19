import java.util.Scanner;

public class exemplo {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int idade;
        System.out.println("Quantos anos você tem: ");
        idade = input.nextInt();

        if(idade >= 8 && idade <= 12){
            System.out.println("Você pertence ao grupo de crianças");

        } else if (idade>= 13 && idade <= 19) {
            System.out.println("Você pertence ao grupo de adolescentes");


        }
        else{
            System.out.println("Idade não é compatível com a seleção");
        }
    }
}
