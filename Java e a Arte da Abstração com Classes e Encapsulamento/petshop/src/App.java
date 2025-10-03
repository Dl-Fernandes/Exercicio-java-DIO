import java.util.Scanner;

public class App {

    private final static Scanner scanner = new Scanner(System.in);
    private final static PetMachine petMachine = new PetMachine();

    public static void main(String[] args) {
        
        var opcao = -1;

        do{
            System.out.println("***Escolha uma das opções***");
            System.out.println("============================");
            System.out.println("1 - Dar banho no pet");
            System.out.println("2 -Abastecer a máquina com água");
            System.out.println("3 - Abastecer a máquina com shampoo");
            System.out.println("4 - verificar água da máquina");
            System.out.println("5 - Verificar shampoo da máquina");
            System.out.println("6 - Verificar se tem pet no banho");
            System.out.println("7 - Colocar pet na máquina");
            System.out.println("8 - Retirar pet da máquina");
            System.out.println("9 - Limpar máquina");
            System.out.println("0 - Sair");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1 : petMachine.darBanho();
                break;
                case 2 : setAgua();
                break;
                case 3 : setShampoo();
                break;
                case 4 : verificarAgua();
                break;
                case 5 : verificarShampoo();                
                break;
                case 6 : verificaSeTemPetNaMaquina();
                break;
                case 7 : setPetNaMaquina();            
                break;
                case 8 :  petMachine.retirarPet();
                break;
                case 9 : petMachine.lavaMaquina();
                break;
                case 0 : System.exit(0);
                default: System.out.println("Opção invalida");
                break;
            }

        }while (opcao != 0);
    }

    private static void setShampoo(){
        System.out.println("Tentando colocar shampoo na máquina");
        petMachine.addShampoo();
    }
    private static void setAgua(){
        System.out.println("Tentando colocar água na máquina");
        petMachine.addAgua();
    }

     private static void verificarAgua() {
        var amount = petMachine.getAgua();
        System.out.println("A máquina está no momento com " + amount + "Litro(s) de água");
    }


    private static void verificarShampoo() {
        var amount = petMachine.getShampoo();
        System.out.println("A máquina está no momento com " + amount + "Litro(s) de shampoo");
    }

    private static void verificaSeTemPetNaMaquina() {
        var temPet = petMachine.temPet();
        System.out.println(temPet ? "Tem pet na máquina" : "Não tem pet na máquina");
    }

    public static void setPetNaMaquina(){
        System.out.println("Informe o nome do pet: ");
        var nome = scanner.next();
        var pet = new Pet(nome);
        petMachine.setPet(pet);
        System.out.println("O pet " + pet.getNome() + " foi colocado na máquina.");
    }

 
}
