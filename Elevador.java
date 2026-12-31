import java.util.ArrayList;
import java.util.List;

public class Elevador {

    private int id;
    private int capacidade = 6;
    private ArrayList<Pessoa> passageiros = new ArrayList<Pessoa>();

    private int andarAtual = 0;
    private int viagens;
    private int alvo = -1;

    private EstadoElevador estado = EstadoElevador.PARADO;

    public Elevador(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public int getAndarAtual() {
        return andarAtual;
    }

    public int getViagens() {
        return viagens;
    }

    public EstadoElevador getEstado() {
        return estado;
    }

    public ArrayList<Pessoa> getPassageiros() {
        return passageiros;
    }

    // O elevador 1 serve 0-5, o 2 serve 0 e 6-10, e o 3 serve todos.
    public boolean serve(int andar) {
        if (id == 1) {
            return andar >= 0 && andar <= 5;
        }

        if (id == 2) {
            return andar == 0 || (andar >= 6 && andar <= 10);
        }

        return andar >= 0 && andar <= 10;
    }

    public boolean cheio() {
        return passageiros.size() >= capacidade;
    }

    public boolean temDesembarqueNoAndarAtual() {
        for (Pessoa pessoa : passageiros) {
            if (pessoa.getAndarDestino() == andarAtual) {
                return true;
            }
        }

        return false;
    }

    public void iniciarViagem(int destino) {
        alvo = destino;

        if (destino > andarAtual) {
            estado = EstadoElevador.SUBINDO;
        } else if (destino < andarAtual) {
            estado = EstadoElevador.DESCENDO;
        } else {
            estado = EstadoElevador.PARADO;
        }
    }

    // Move o elevador um andar por ciclo.
    public void avancarMovimento() {
        if (estado == EstadoElevador.SUBINDO) {
            andarAtual++;
        } else if (estado == EstadoElevador.DESCENDO) {
            andarAtual--;
        }

        if (andarAtual == alvo) {
            if (temDesembarqueNoAndarAtual()) {
                estado = EstadoElevador.DESEMBARCANDO;
            } else {
                estado = EstadoElevador.EMBARCANDO;
            }
        }
    }

    public void iniciarEmbarque() {
        estado = EstadoElevador.EMBARCANDO;
    }

    public void embarcar(List<Pessoa> pessoas) {
        estado = EstadoElevador.EMBARCANDO;

        for (Pessoa pessoa : pessoas) {
            if (!cheio()) {
                passageiros.add(pessoa);
            }
        }

        estado = EstadoElevador.PARADO;
    }

    public List<Pessoa> desembarcar() {
        estado = EstadoElevador.DESEMBARCANDO;
        ArrayList<Pessoa> pessoasQueSaem = new ArrayList<Pessoa>();

        for (Pessoa pessoa : passageiros) {
            if (pessoa.getAndarDestino() == andarAtual) {
                pessoasQueSaem.add(pessoa);
            }
        }

        passageiros.removeAll(pessoasQueSaem);

        if (!pessoasQueSaem.isEmpty()) {
            viagens++;
        }

        estado = EstadoElevador.PARADO;
        return pessoasQueSaem;
    }
}
