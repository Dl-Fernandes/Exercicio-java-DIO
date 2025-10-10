package Lanchonete;

import Lanchonete.Atendimento.Atendente;
import Lanchonete.Atendimento.cozinha.Almoxarife;
import Lanchonete.Atendimento.cozinha.Cozinheiro;

public class Estabelecimento {
    public static void main(String[] args) {
        Cozinheiro cozinheiro = new Cozinheiro();
    
        //ações que estabelecimento precisa ter cliente
        cozinheiro.adicionarLancheBalcao();
        cozinheiro.adicionarSucoBalcao();
        cozinheiro.adicionarComboBalcao();

                      

        Atendente atendente = new Atendente();
        
        atendente.servindoMesa();   
        atendente.receberPagamento();

        

        Cliente cliente = new Cliente();
        cliente.escolherLanche();   
        cliente.fazerPedido(atendente);
        cliente.pagarConta();

             

    }
}
