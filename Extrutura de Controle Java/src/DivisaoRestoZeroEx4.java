import java.util.Scanner;

public class DivisaoRestoZeroEx4 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Digite um número: ");
        var n1 = scanner.nextInt();
        
        while (true) {
            System.out.println("Digite outro número: ");
            var n2 = scanner.nextInt();
            if(n2<n1){
                System.out.printf("Tente novamente o número tem que ser maior que %s. \n", n1);
                continue;
            }

            var result = n2 % n1;
            var div = n2 / n1;
            System.out.printf("%s / %s = %s \n", n2, n1, div);

            if (result != 0){
                System.out.printf("%s não é divisivel por %s.\n", n2, n1);
                System.out.println("\n Fim do programa! \n"); break;
            }
            
        }
        scanner.close();
    }
}
