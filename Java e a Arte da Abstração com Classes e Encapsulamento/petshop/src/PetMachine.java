public class PetMachine {
    private boolean clean = true;

    private int agua = 30;

    private int shampoo = 10;

    private Pet pet;

    
    public void darBanho(){
        if (this.pet == null){
            System.out.println("Coloque o pet na máquina para iniciar o banho.");
            return;
        }

        this.agua -= 10;
        this.shampoo -= 2;
        pet.setClean(true);
        System.out.println("O pet " + pet.getNome() + " está limpo.");
    }

    public void addAgua(){
        if (agua == 30){
            System.out.println("A capacidade de água da máquina está no máximo.");
            return;
        }
        agua += 2;
    }

    public void addShampoo(){
        if (shampoo == 10){
            System.out.println("A capacidade de shampoo da máquina está no máximo.");
            return;
        }
        shampoo += 2;
    }

    public int getAgua() {
        return agua;
    }

    public int getShampoo() {
        return shampoo;
    }

    public boolean temPet(){
        return pet != null;
    }

    public void setPet(Pet pet) {
        if (!this.clean){
            System.out.println("A máquina está suja. Para colocar pet é necessário limpa-la.");
            return;

        }
        if (temPet()){
            System.out.println("O pet " + this.pet.getNome() + " está na máquina nesse momento.");
        }
        this.pet = pet;
    }

    public void retirarPet (){
        this.clean = this.pet.isClean();
        System.out.println("O pet " + this.pet.getNome() + " está limpo.");
        this.pet = null;
    }
    
    public void lavaMaquina(){
         this.agua -= 10;
        this.shampoo -= 2;
        this.clean = true;
        System.out.println("A máquina foi limpa.");
    }

    
}
