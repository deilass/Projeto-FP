public class Pessoa{
    private int id;
    private int andarOrigem;
    private int andarDestino;
    private int tempoEspera;

    public Pessoa(int id, int andarOrigem, int andarDestino, int tempoEspera){
        this.id = id;
        this.andarOrigem = andarOrigem;
        this.andarDestino = andarDestino;
        this.tempoEspera = 0;
    }
    public int getId(){
    return id;
    }
    public int getAndarOrigem(){
        return andarOrigem;
    }
    public int getAndarDestino(){
        return andarDestino;
    }
    public int getTempoEspera(){
        return tempoEspera;
    }
    public void incrementarTempoEspera(){
        tempoEspera++;
    }

    public String toString(){
        return String.format("Pessoa %d | Origem: %d | Destino: %d | Espera: %d",
                id, andarOrigem, andarDestino, tempoEspera);
    }
}
