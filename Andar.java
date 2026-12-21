import java.util.ArrayList;

public class Andar{

    private int numero;
    private ArrayList<Pessoa> fila;

    public Andar(int numero){
        this.numero = numero;
        fila = new ArrayList<Pessoa>();
    }

    //adiciona pessoas à fila
    public void addPessoa(Pessoa pessoa){
        fila.add(pessoa);
    }

    //remove pessoas da fila
    public void removePessoa(Pessoa pessoa){
        fila.remove(pessoa);
    }

    //indica o número do andar
    public int getNumero(){
        return numero;
    }

    //indica os elementos da fila
    public ArrayList<Pessoa> getFila(){
        return fila;
    }

    //verifica se a fila está vazia
    public boolean isFilaEmpty(){
        if(fila.isEmpty()){
            return true;
        }
        return false;
    }

    //indica a quantidade de pessoas na fila
    public int getNumeroPessoa(){
        return fila.size();
    }
}