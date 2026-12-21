import java.util.ArrayList;

public class Andar{

    private int numero;
    private ArrayList<Pessoa> fila;

    public Andar(int numero){
        this.numero = numero;
        fila = new ArrayList<Pessoa>;
    }

    public void addFila(Pessoa pessoa){
        fila.add(pessoa);
    }

    public void removeFila(Pessoa pessoa){
        fila.remove(pessoa);
    }
}