import java.util.Scanner;
public class ContaTerminal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        float saldo = 2500;

        System.out.println("Por favor, digite o numero da agencia? ");
        int numero = scanner.nextInt();
        scanner.nextLine(); // Limpa o sobrou do nextInt, ele pula a próxima pergunta se nao usar ele
        System.out.println("Por favor, digite sua agencia? ");
        String agencia = scanner.nextLine();
        System.out.println("Por favor, digite o seu nome? ");
        String nomeCliente = scanner.nextLine();

        System.out.println("Olá "+ nomeCliente+ ", obrigado por criar uma conta em nosso banco, sua agência é "+ agencia+ ", conta " + numero+ " e seu saldo "+saldo+" já está disponivel para saque.");





    }
}
