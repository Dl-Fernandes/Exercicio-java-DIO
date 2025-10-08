import java.util.Random;

public class ExemploDoWhile {
    public static void main(String[] args) {
        //Testa a condição após a execução do bloco, 
        //garantindo que o bloco seja executado pelo menos uma vez.
        System.out.println("Discando...");

        do{
            //Executando repetidamente até alguém atender
            System.out.println("Telefone tocando...");

        }while(tocando());
        System.out.println("Alô, quem fala?");

    }
    private static boolean tocando(){
        boolean atendeu = new Random().nextInt(3) == 1;
        System.out.println("Atendeu? " + atendeu);
        //negando o ato de continuar tocando
        return !atendeu;
    }
}
