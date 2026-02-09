import java.util.Scanner;

public class Loo {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        double mediaAvaliacao = 0;
        double nota = 0;

        for (int i = 0; i < 5; i++) {
            System.out.println("Diga sua avaliação para o filme: ");
            nota = leitura.nextDouble();
            mediaAvaliacao += nota;
            //mediaAvaliacao = mediaAvaliacao + nota; igual a linha de cima
        }
        System.out.println("Média de avaliação" + mediaAvaliacao/3);
    }
}
