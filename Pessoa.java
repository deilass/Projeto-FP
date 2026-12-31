public class Pessoa {

    private int id;
    private int andarOrigem;
    private int andarDestino;
    private int tempoEspera;

    public Pessoa(int id, int andarOrigem, int andarDestino) {
        this.id = id;
        this.andarOrigem = andarOrigem;
        this.andarDestino = andarDestino;
        // tempoEspera comeca em 0 automaticamente.
    }

    public int getId() {
        return id;
    }

    public int getAndarOrigem() {
        return andarOrigem;
    }

    public int getAndarDestino() {
        return andarDestino;
    }

    public int getTempoEspera() {
        return tempoEspera;
    }

    public void incrementarTempoEspera() {
        tempoEspera++;
    }

    @Override
    public String toString() {
        return "Pessoa " + id + " (destino: andar " + andarDestino + ")";
    }
}
