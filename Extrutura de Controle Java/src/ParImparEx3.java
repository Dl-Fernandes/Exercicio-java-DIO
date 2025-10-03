import java.util.Scanner;

public class ParImparEx3 {
    public static void main(String[] args)  {
        var scanner = new Scanner(System.in);
        System.out.println("digite um número:");
        var n1 = scanner.nextInt();

        while (true) {
            System.out.println("Digite um número maior que o primeiro: ");
            var n2 = scanner.nextInt();
            if(n2<n1){
                System.out.printf("Tente novamente. O número deve ser menor que %s.", n1);
                continue;
            }
            System.out.println("Digite 1 para ver os números ímpares e 2 para ver os números pares: ");
        var opc = scanner.nextInt();
        var i = 0;


            if (opc == 1){
                for (i = n2; i >= n1; i--){
                    if (i % 2 != 0){
                        System.out.println(i);
                    }

                }
            }else if (opc == 2){
                for (i = n2; i >= n1; i--){
                    if (i % 2 == 0){
                        System.out.println(i);
                    }

                }
            }else {
                System.out.println("Opção Invalida.");
            
            }
        scanner.close();
        }      
        
    }
    
}
