import java.util.Scanner;

public class Leitura {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite seu filme favorito");
        String nomeFilme = leitura.nextLine();

        System.out.println("Qual o ano de lançamento? ");
        int anoLancamento = leitura.nextInt();
        System.out.println("Diga sua avaliação para o filme: ");
        double notaDoFilme = leitura.nextDouble();

        System.out.println(nomeFilme);
        System.out.println(anoLancamento);
        System.out.println(notaDoFilme);
    }
}
