/**
 * Classe main che calcola anche il tempo totale di apertura delle poste.
 */
public class SimulatorePoste {
    public static void main(String[] args) {

        long tempoAperturaInizio = System.currentTimeMillis();

        ListaClienti listaClienti = new ListaClienti(10000);

        Thread arriviThread = new Thread(new GestoreArrivi(listaClienti));
        Thread sportelloThread1 = new Thread(new Sportello(listaClienti, "Maria"));
        Thread sportelloThread2 = new Thread(new Sportello(listaClienti, "Ciro"));

        arriviThread.start();
        sportelloThread1.start();
        sportelloThread2.start();

        try {
            arriviThread.join();
            sportelloThread1.join();
            sportelloThread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        long tempoAperturaFine = System.currentTimeMillis();
        long durata = (tempoAperturaFine - tempoAperturaInizio) / 1000;

        System.out.println("\n=== POSTE CHIUSE ===");
        System.out.println("Tempo totale di apertura: " + durata + " secondi");
    }
}
