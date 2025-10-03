import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {

        int conta;
        String nomeTitular, agencia;
        double saldo;

        Scanner scan = new Scanner(System.in);
        System.out.println("Por favor, digite o número da agência:");
        agencia = scan.nextLine();
        System.out.println("Por favor, digite o número da conta:");
        conta = scan.nextInt();
        scan.nextLine(); // Consumir a quebra de linha pendente
        System.out.println("Por favor, digite o nome do titular da conta:");
        nomeTitular = scan.nextLine();
        System.out.println("Por favor, digite o saldo da conta:");
        saldo = scan.nextDouble();

        System.out.printf("Olá %s obrigado por criar uma conta em nosso banco. Sua agência é %s, conta %s e seu saldo %.2f está disponível para saque.", nomeTitular, agencia, conta, saldo);
        scan.close();
    }
}
