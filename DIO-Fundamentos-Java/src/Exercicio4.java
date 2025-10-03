import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        var pessoa = new Scanner(System.in);
        System.out.println("Qual é o nome da primeira pessoa?");
        var nome1  = pessoa.nextLine();
        System.out.printf("Quantos anos %s tem? \n", nome1);
        var idade1 = pessoa.nextInt();
        pessoa.nextLine(); // Consumir a quebra de linha pendente
        
        System.out.println("Qual é o nome da segunda pessoa? ");
        var nome2 = pessoa.nextLine();
        System.out.printf("Quantos anos %s tem? \n", nome2);
        var idade2 = pessoa.nextInt();

        if(idade1 >= idade2){
            var result = idade1 - idade2;
            System.out.printf("%s é %s anos mais velho que %s.", nome1, result, nome2);
        }
        else{
            var result = idade2 - idade1;
            System.out.printf("%s é %s anos mais velho que %s. \n", nome2, result, nome1 );
        }

    }
}
