public class Desafio {
    public static void main(String[] args) {
        double temperatura = 38.2;
        double conversao = (temperatura * 1.8) + 32;
        String mensagem = String.format("A temperatura em C é %.2f e em F é %.2f", temperatura, conversao);
        System.out.println(mensagem);

        int conversaoFahrenheit =  (int) conversao; //casting
        System.out.println(conversaoFahrenheit);
    }
}
