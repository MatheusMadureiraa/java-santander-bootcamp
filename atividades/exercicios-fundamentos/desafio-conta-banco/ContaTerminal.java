import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.println("Por favor, digite o número da conta (ex: 1021): ");
        int numero = scanner.nextInt();

        System.out.println("Por favor, digite o número da agência (ex: 067-8)");
        String agencia = scanner.next();

        scanner.nextLine();

        System.out.println("Por favor, digite seu nome (ex: MATHEUS MADUREIRA): ");
        String nomeCliente = scanner.nextLine();

        System.out.println("Por favor, digite o saldo (ex: 1979,80): ");
        double saldo = scanner.nextDouble();

        System.out.println("Olá " + nomeCliente +
                ", obrigado por criar uma conta em nosso banco, sua agência é " + agencia +
                ", conta " + numero +
                " e seu saldo " + String.format("%.2f", saldo) +
                " já está disponível para saque.");

        scanner.close();
    }
}