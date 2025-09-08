import java.util.Random;

public class Pessoa extends Thread {
    private int origem;
    private int destino;
    private ControleElevador controle;
    private String nome;

    public Pessoa(String nome, ControleElevador controle) {
        this.nome = nome;
        this.controle = controle;
        Random rand = new Random();
        this.origem = rand.nextInt(5);
        do {
            this.destino = rand.nextInt(5);
        } while (destino == origem);
    }

    @Override
    public void run() {
        try {
            System.out.println(nome + " está no andar " + origem + " e quer ir para o andar " + destino);
            controle.entrarElevador(this);
            controle.sairElevador(this);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public int getOrigem() { return origem; }
    public int getDestino() { return destino; }
    public String getNome() { return nome; }
}
