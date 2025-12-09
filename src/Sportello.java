public class Sportello implements Runnable {

    private ListaClienti listaClienti;

    private final int minTempoServizio = 1000;
    private final int maxTempoServizio = 4000;
    private String nome;

    public Sportello(ListaClienti listaClienti, String nome) {
        this.listaClienti = listaClienti;
        this.nome = nome;
    }

    public void run() {
        try {
            while (!Thread.interrupted()) {

                Integer clienteServito = listaClienti.rimuoviCliente();

                if (clienteServito == null) {
                    System.out.println("[" + nome + "] Nessun cliente in coda.");
                    Thread.sleep(500);
                    continue;
                }

                int tempoServizio = (int) (Math.random() *
                        (maxTempoServizio - minTempoServizio + 1) + minTempoServizio);

                Thread.sleep(tempoServizio);

                System.out.println("Servito Cliente Numero \t "
                        + clienteServito + " dallo sportello " + nome);

                // Se tutti sono stati serviti, fermo il thread
                if (listaClienti.tuttiServiti()) break;
            }
        } catch (InterruptedException e) {
            System.out.println("Thread interrotto durante lo sleep");
        } finally {
            System.out.println("Sportello " + nome + " Chiuso");
        }
    }
}
