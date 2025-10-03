import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Qual é o seu nome? ");
        var nome = scanner.next();
        System.out.println("qual ano você nasceu? ");
        var nasc = scanner.nextInt();
        var idade = 2025 - nasc;
        System.out.printf("Olá %s, você tem %s anos. \n", nome, idade);
    }
}
