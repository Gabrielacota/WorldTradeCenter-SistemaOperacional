public class Main {
    public static void main(String[] args) {
        ControleElevador controle = new ControleElevador();

        // Cria e inicia múltiplas pessoas
        for (int i = 1; i <= 10; i++) {
            Pessoa pessoa = new Pessoa("Pessoa " + i, controle);
            pessoa.start();
        }
    }
}
