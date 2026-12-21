import java.util.ArrayList;
import java.util.List;

public class Elevador {
    private final int id;
    private final int capacidade=6;
    private final ArrayList<Pessoa> passageiros = new ArrayList<>();    
    private int andarAtual=0;
    private int viagens;
    private int alvo=-1;
    private EstadoElevador estado = EstadoElevador.PARADO;

    public Elevador(int id){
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

     //Indica se este elevador pode servir o andar indicado.
    public boolean serve(int andar) {
        if (id == 1) {
            return andar >= 0 && andar <= 5;
        }

        if (id == 2) {
            return andar == 0 || (andar >= 6 && andar <= 10);
        }

        return andar >= 0 && andar <= 10;
    }

    public boolean cheio(){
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

    /** Define para que andar o elevador se deve deslocar. */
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

    /** Move o elevador um andar na direção do alvo. */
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

    /** Adiciona passageiros sem ultrapassar a capacidade máxima. */
    public void embarcar(List<Pessoa> pessoas) {
        estado = EstadoElevador.EMBARCANDO;

        for (Pessoa pessoa : pessoas) {
            if (!cheio()) {
                passageiros.add(pessoa);
            }
        }

        estado = EstadoElevador.PARADO;
    }

    /** Remove todos os passageiros cujo destino é o andar atual. */
    public List<Pessoa> desembarcar() {
        estado = EstadoElevador.DESEMBARCANDO;
        ArrayList<Pessoa> pessoasQueSaem = new ArrayList<>();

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

