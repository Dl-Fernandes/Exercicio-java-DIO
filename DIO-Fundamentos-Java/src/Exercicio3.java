import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        var ret = new Scanner(System.in);
        System.out.println("Qual é a base do retângulo? ");
        var base = ret.nextInt();
        System.out.println("Qual é a altura do retângulo? ");
        var altura = ret.nextInt();
        var area = base * altura;
        System.out.printf("A área do retÂngulo é %s cm2. \n", area);
    }
    
}
