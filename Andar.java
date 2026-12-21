import java.util.ArrayList;

public class Andar{

    private int numero;
    private ArrayList<Pessoa> fila;

    public Andar(int numero){
        this.numero = numero;
        fila = new ArrayList<Pessoa>();
    }

    public void addPessoa(Pessoa pessoa){
        fila.add(pessoa);
    }

    public void removePessoa(Pessoa pessoa){
        fila.remove(pessoa);
    }

    public int getNumero(){
        return numero;
    }

    public ArrayList<Pessoa> getFila(){
        return fila;
    }

    public boolean isFilaEmpty(){
        if(fila.isEmpty()){
            return true;
        }
        return false;
    }

    public int getNumeroPessoa(){
        return fila.size();
    }
}