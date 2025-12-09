import java.util.ArrayList;

/**
 * Risorsa condivisa tra i thread.
 * Versione senza wait/notify, con limite massimo clienti.
 */
public class ListaClienti {

    private ArrayList<Integer> listaNumeri;
    private int ultimoArrivo;
    private int ultimoServito;

    private final int numeroMassimo;  // limite configurabile

    public ListaClienti(int numeroMassimo) {
        this.listaNumeri = new ArrayList<>();
        this.ultimoArrivo = 0;
        this.ultimoServito = 0;
        this.numeroMassimo = numeroMassimo;
    }

    public synchronized Integer rimuoviCliente() {
        if (ultimoServito < ultimoArrivo) {
            ultimoServito++;
            return ultimoServito;
        }
        return null;
    }

    public synchronized Integer addCliente() {
        if (ultimoArrivo < numeroMassimo) {
            ultimoArrivo++;
            listaNumeri.add(ultimoArrivo);
            return ultimoArrivo;
        }
        return null; // coda piena
    }

    public synchronized boolean tuttiServiti() {
        return ultimoServito == ultimoArrivo && ultimoArrivo == numeroMassimo;
    }

}
