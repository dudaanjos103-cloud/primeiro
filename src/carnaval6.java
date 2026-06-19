public class carnaval6 {
    static void main(String[] args) {
        // declaração
        double produto = 200.99;
        double desconto = 15;
        // calculo
        double valordesconto = produto * (desconto / 100);
        double precoFinal = produto - valordesconto;
        // saída
        System.out.println("O valor do produto sem desconto é " + produto + " o valor do desconto é " + valordesconto + " o valor do produto com desconto é " + precoFinal);

    }
}
