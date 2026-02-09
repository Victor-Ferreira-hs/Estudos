import java.util.Random;
import java.util.Scanner;

public class JogoDeAdivinhação {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int numeroGerado = new Random().nextInt(100);
        int tentativas = 0;
        int numeroDigitado = 0;

        while (tentativas < 5) {
            System.out.println("Digite um numero entre 0 e 100: ");
            numeroDigitado = leitor.nextInt();
            tentativas++;

            if (numeroDigitado == numeroGerado) {
                System.out.println("Parabéns Acertou o numero escondido em" + tentativas + " tentativas");
                break;
            } else if (numeroDigitado < numeroGerado) {
                System.out.println("O numero digitado é menor que o numero gerado");
            }else {
                System.out.println("O numero digitado é maior que o numero gerado");
            }
        }
        if (tentativas == 5 && numeroDigitado != numeroGerado) {
            System.out.println("Voce não conseguiu acertar o numero gerado em 5 tentativas. O numero era: " + numeroGerado);
        }
    }
}
