import java.util.Scanner;

public class ComparadorNumeros {

    public static void main(String[] args) {

        // 1. Inicializar o Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // 2. Solicitar e ler o primeiro número inteiro
        System.out.print("Digite o primeiro número inteiro: ");
        int numero1 = scanner.nextInt();

        // 3. Solicitar e ler o segundo número inteiro
        System.out.print("Digite o segundo número inteiro: ");
        int numero2 = scanner.nextInt();

        // 4. Verificar as condições usando if, else if, else
        if (numero1 > numero2) {
            // Se o primeiro número for maior
            System.out.println("O maior número é: " + numero1 + ".");
        } else if (numero2 > numero1) {
            // Se o segundo número for maior
            System.out.println("O maior número é: " + numero2 + ".");
        } else {
            // Se nenhum for maior, eles são iguais
            System.out.println("Os números são iguais!");
        }

        // 5. Fechar o scanner (boa prática)
        scanner.close();
    }
}