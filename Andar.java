import java.util.ArrayList;

public class Andar {

    private int numero;
    private ArrayList<Pessoa> fila;

    public Andar(int numero) {
        this.numero = numero;
        fila = new ArrayList<Pessoa>();
    }

    // Adiciona uma pessoa ao fim da fila.
    public void addPessoa(Pessoa pessoa) {
        fila.add(pessoa);
    }

    // Remove uma pessoa da fila.
    public void removePessoa(Pessoa pessoa) {
        fila.remove(pessoa);
    }

    public int getNumero() {
        return numero;
    }

    public ArrayList<Pessoa> getFila() {
        return fila;
    }

    public boolean isFilaEmpty() {
        return fila.isEmpty();
    }

    public int getNumeroPessoa() {
        return fila.size();
    }
}
