import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Predio{

    private final ArrayList<Andar> andares = new ArrayList<>();
    private final ArrayList<Elevador> elevadores = new ArrayList<>();
    private final Random random = new Random();
    private int relogio;
    private int proximoIdPessoa = 1;
    private int transportadas;
    private int somaEsperaEmbarque;
    private int pessoasEmbarcadas;


    public Predio(){
        for(int i = 0; i <= 10; i++){
            andares.add(new Andar(i));
        }

        for(int a = 1; a <= 3; a++){
            elevadores.add(new Elevador(a));
        }
    }

    public int getRelogio(){
        return relogio;
    }

    public Pessoa criarPedido(int origem, int destino){
        if(origem < 0 || origem > 10 || destino < 0 || destino > 10 || origem == destino){
            System.out.println("Erro: os andares devem estar entre 0 e 10 e ser diferentes.");
            return null;
        }

        if ((origem == 0 && destino == 0) || (origem > 0 && destino != 0)) {
            System.out.println("Erro: do andar 0 escolhe-se um destino entre 1 e 10; dos outros andares vai-se para 0.");
            return null;
        }

        Pessoa p = new Pessoa(proximoIdPessoa++, origem, destino);
        andares.get(origem).addPessoa(p);

        return p;
    }

    public void simularPasso(){
        relogio++;

        for (Andar andar : andares){
            for (Pessoa p : andar.getFila()){
                p.incrementarTempoEspera();
            }
        }

        for (Elevador e : elevadores){
            switch(e.getEstado()){
                case SUBINDO, DESCENDO: e.avancarMovimento();

                case DESEMBARCANDO:
                    List<Pessoa> saida = e.desembarcar();
                    transportadas += saida.size();

                    if (podeEmbarcarAqui(e)){
                        e.iniciarEmbarque();
                    }
            }
        }
    }

}