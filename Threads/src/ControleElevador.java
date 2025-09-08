public class ControleElevador {
    private Elevador elevador = new Elevador();

    public void entrarElevador(Pessoa pessoa) throws InterruptedException {
        elevador.moverParaAndar(pessoa.getOrigem());
        elevador.getCapacidade().acquire();
        System.out.println(pessoa.getNome() + " entrou no elevador no andar " + pessoa.getOrigem());
    }

    public void sairElevador(Pessoa pessoa) throws InterruptedException {
        elevador.moverParaAndar(pessoa.getDestino());
        System.out.println(pessoa.getNome() + " saiu do elevador no andar " + pessoa.getDestino());
        elevador.getCapacidade().release();
    }
}
