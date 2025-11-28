import java.util.ArrayList;


public class ListaClienti {

    private ArrayList<Integer> listaNumeri;
    private int ultimoArrivo;
    private int ultimoServito;
    private final int numeroMassimo = 10;

    public ListaClienti() {
        listaNumeri = new ArrayList<>();
        ultimoArrivo = 0;
        ultimoServito = 0;
    }


    public synchronized Integer rimuoviCliente() {
        if (ultimoServito < ultimoArrivo) {
            ultimoServito++;
            return ultimoServito;
        }
        return null; // niente da servire
    }

    /**
     * Metodo produttore.
     */
    public synchronized Integer addCliente() {
        if (ultimoArrivo < numeroMassimo) {
            ultimoArrivo++;
            listaNumeri.add(ultimoArrivo);
            return ultimoArrivo;
        }
        return null;
    }
}

