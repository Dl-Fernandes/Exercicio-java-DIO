import java.util.concurrent.ThreadLocalRandom;

public class ExemploWhile {
    public static void main(String[] args) {
        //Testa a condição antes de executar, se for falsa, não executa nenhuma vez
        double mesada = 50.0;
        while (mesada>0) {
            Double valorDoce = valorAleatorio();
            if (valorDoce > mesada)
                valorDoce = mesada;

            System.out.println("Valor do doce: " + valorDoce + "adicionado ao carrinho");
            mesada = mesada - valorDoce;
        }

        System.out.println("Mesada: " + mesada);
        System.out.println("Acabou a mesada");

        }    
        private static double valorAleatorio() {
            return ThreadLocalRandom.current().nextDouble(2.0, 8.0);
    }
}
