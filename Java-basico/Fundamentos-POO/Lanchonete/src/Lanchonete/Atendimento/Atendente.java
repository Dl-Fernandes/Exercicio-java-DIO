package Lanchonete.Atendimento;

public class Atendente {
    public void servindoMesa(){
        pegarLancheCozinha();
        System.out.println("SERVINDO A MESA");
    }
    private void pegarLancheCozinha(){
        System.out.println("PEGANDO O LANCHE NA COZINHA");
    }
    public void receberPagamento(){
        System.out.println("RECEBENDO O PAGAMENTO");
    }
     void trocarGas(){
        System.out.println("TROCANDO O GÁS DO FOGÃO");
    }
    private void pegarPedidoBalcao(){
        System.out.println("PEGANDO O PEDIDO NO BALCÃO");
    }
}
