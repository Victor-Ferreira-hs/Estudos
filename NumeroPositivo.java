import java.util.Scanner;

public class NumeroPositivo {
    public static void main(String[] args) {
        int numero = 0;
        Scanner leitor = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        numero = leitor.nextInt();
        if (numero >0) {
            System.out.println("É um numero positivo");
        }
        else {
            System.out.println("É um numero negativo");
        }
    }
}
