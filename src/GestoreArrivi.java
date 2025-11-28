/**
 * Thread produttore dei clienti.
 */
public class GestoreArrivi implements Runnable {

    private ListaClienti listaClienti;
    private final int attesaArrivi = 2000;

    public GestoreArrivi(ListaClienti listaClienti) {
        this.listaClienti = listaClienti;
    }

    public void run() {
        try {
            while (!Thread.interrupted()) {

                Thread.sleep(attesaArrivi);

                Integer clienteArrivato = listaClienti.addCliente();

                if (clienteArrivato == null) {
                    System.out.println("Totem: impossibile aggiungere altri clienti (coda piena).");
                    break;
                }

                System.out.println("Arrivo Cliente Numero \t " + clienteArrivato);
            }
        } catch (InterruptedException e) {
            System.out.println("Thread interrotto durante lo sleep");
        } finally {
            System.out.println("Posta Chiusa");
        }
    }
}
