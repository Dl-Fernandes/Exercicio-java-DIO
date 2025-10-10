package Lanchonete.Atendimento.cozinha;

import Lanchonete.Atendimento.Atendente;

public class Cozinheiro {
   //pode ser default
   public void adicionarLancheBalcao(){
        System.out.println("ADICIONADO  HAMBURGUER NATURAL NO BALCÃO");
   }
   //pode ser default
   public void adicionarSucoBalcao(){
        System.out.println("ADICIONADO SUCO NO BALCÃO");
   }
    //pode ser default  
    public void adicionarComboBalcao(){
        adicionarLancheBalcao();
        adicionarSucoBalcao();
    }

    private void prepararLanche(){
        System.out.println("PREPARANDO HAMBURGUER NATURAL");
    }
    private void prepararSuco(){
        System.out.println("PREPARANDO SUCO");
    }
    private void prepararCombo(){
        prepararLanche();
        prepararSuco();
    }

    private void selecionarIngredientesLanche(){
        System.out.println("SELECIONANDO O PÃO, SALADA, HAMBURGUER E MOLHOS");
    }
    private void selecionarIngredientesSuco(){
        System.out.println("SELECIONANDO AS FRUTAS");
    }
    private void lavarIngredientes(){
        System.out.println("LAVANDO OS INGREDIENTES");
    }
    private void baterSuco(){
        System.out.println("BATENDO O SUCO");
    }
    private void montarLanche(){
        System.out.println("MONTANDO O HAMBURGUER NATURAL");
    }


    private void pedirParaTrocarGas(Almoxarife meuAmigo){
        meuAmigo.trocarGas();
    }
    private void pedirIngredientes(Almoxarife meuAmigo){
        meuAmigo.entregarIngredientes();
    }

}
