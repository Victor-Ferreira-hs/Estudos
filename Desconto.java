public class Desconto {
    public static void main(String[] args) {
        double precoOriginal = 99.99;
        double percentualDesconto = 10;
        double  valorComDesconto = (precoOriginal * percentualDesconto)/100;
        double valorTotalDesconto = precoOriginal - valorComDesconto;
        System.out.println("O preço em reais do produto com desconto é: " + valorTotalDesconto);


    }
}
