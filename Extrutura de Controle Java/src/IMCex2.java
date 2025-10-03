import java.util.Scanner;

public class IMCex2 {
   public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.println("Bem vindo a calculadora de IMC");
        System.out.println("==============================");
        System.out.println("Digite seu peso: ");
        var peso = scanner.nextDouble();
        System.out.println("Digite sua altura: ");
        var alt = scanner.nextDouble();
        var IMC = (peso/(alt*alt));

        if (IMC <= 18.5){
            System.out.printf("Seu IMC é % .2f você está abaixo do peso ideal. \n", IMC);
        
        }else if (IMC >= 18.6 && IMC <= 24.9){ 
            System.out.printf("Seu IMC é % .2f você está no peso ideal. \n", IMC);

        }else if (IMC >= 25.0 && IMC <= 29.9){ 
            System.out.printf("Seu IMC é % .2f você está com obesidade grau I. \n", IMC);

        }else if (IMC >= 30.0 && IMC <= 34.9){ 
            System.out.printf("Seu IMC é % .2f você está com obesidade grau II. \n", IMC);

        }else if (IMC >= 35.0 && IMC <= 39.9){ 
            System.out.printf("Seu IMC é % .2f você está com obesidade grau III (severa). \n", IMC);

        }else if (IMC >= 40.0){ 
            System.out.printf("Seu IMC é % .2f você está com obesidade mórbida. \n", IMC);

        }

        scanner.close();

   } 
}
