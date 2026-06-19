import java.util.Scanner;

public class Velocidade {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // DECLARAÇÃO DE VARIÁVEIS
        int distancia = 520;  // distancia em km
        int tempo = 3; // tempo em horas
        int velocidadeMedia;
        // PROCESSAMENTO
        velocidadeMedia = distancia / tempo;
        // SAÍDA DO PROGRAMA
        System.out.println("A velocidade média é de " + velocidadeMedia + "km/h");


    }
}
