public class ForEach {
     public static void main(String[] args){

        //Em arrays o índice inicia em ZERO
        String alunos[] = { "Felipe", "Jonas", "Julia", "Marcos"};

        // Forma abreviada
        for(String aluno : alunos){
            System.out.println("O aluno é " + aluno);
        }
    }
}
