import java.util.concurrent.Semaphore;

public class Elevador {
    private int andarAtual = 0;
    private final Semaphore capacidade = new Semaphore(3); // até 3 pessoas

    public synchronized void moverParaAndar(int andar) throws InterruptedException {
        System.out.println("Elevador indo do andar " + andarAtual + " para o andar " + andar);
        Thread.sleep(1000); // simula tempo de deslocamento
        andarAtual = andar;
        System.out.println("Elevador chegou ao andar " + andarAtual);
    } 

    public int getAndarAtual() {
        return andarAtual;
    }

    public Semaphore getCapacidade() {
        return capacidade;
    }
}