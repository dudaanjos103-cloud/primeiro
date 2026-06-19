public class aquario {
    public static void main(String[] args) {
        // DECLARAÇÃO DAS VARIÁVEIS
        int largura = 20;
        int altura =30;
        int comprimento =40;
        int volume;
        int litros;
        // CÁLCULO
      volume = largura * altura * comprimento;
      litros = volume / 1000;
        System.out.println("A quantidade total de água é de " + litros + " litros." );
    }
}
