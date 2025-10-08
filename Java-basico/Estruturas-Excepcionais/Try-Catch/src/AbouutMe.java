import java.util.Locale;
import java.util.Scanner;
import java.util.InputMismatchException;


public class AbouutMe {
    public static void main(String[] args) {
        try {
         
        //Fluxo de Exceções
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("Digite seu nome: ");
        String nome = scanner.next();
        System.out.println("Digite seu sobrenome: ");
        String sobrenome = scanner.next();
        System.out.println("Digite sua idade: ");
        int idade = scanner.nextInt();  
        System.out.println("Digite sua altura: ");
        double altura = scanner.nextDouble();

        //Saída de Dados
        System.out.println("Olá, me chamo " + nome.toUpperCase() + " " + sobrenome.toUpperCase());
        System.out.println("Tenho " + idade + " anos e " + altura + " de altura.");
        scanner.close();
        }catch(InputMismatchException e){
            System.out.println("Entrada inválida. Por favor, insira os dados corretamente.");
        }
    }

}
