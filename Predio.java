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
                
                case EMBARCANDO:
                    Andar atual = andares.get(e.getAndarAtual());
                    ArrayList<Pessoa> embarque = new ArrayList<>();

                    for (Pessoa p : atual.getFila()){
                        if(embarque.size() + e.getPassageiros().size() >= 6){
                            break;
                        }
                        if (e.serve(p.getAndarDestino())){
                            embarque.add(p);
                        }
                    }

                    for(Pessoa p : embarque){
                        atual.getFila().remove(p);
                        somaEsperaEmbarque += p.getTempoEspera();
                        pessoasEmbarcadas++;
                    }

                    e.embarcar(embarque);
                
                case PARADO:
                    for(Elevador elevador : elevadores){
                        if(elevador.getEstado() != EstadoElevador.PARADO){
                            continue;
                        }

                        if(podeEmbarcarAqui(e)){
                            elevador.iniciarEmbarque();
                            continue;
                        }

                        int destinoPassageiro = destinoMaisProximo(e);
                        if (destinoPassageiro >= 0){
                            elevador.iniciarViagem(destinoPassageiro);
                            continue;
                        }

                        if(elevador.cheio()){
                            continue;
                        }
                        
                        Andar chamada = filaMaisAntigaCompativel(e);
                        if(chamada != null){
                            elevador.iniciarViagem(chamada.getNumero());
                        }
                    }
                    if (random.nextDouble() < 0.40){
                        int origem = random.nextInt(11);
                        int destino = origem == 0 ? 1 + random.nextInt(10) : 0;
                        criarPedido(origem, destino);
                    }
            }
        }
    }

    private boolean podeEmbarcarAqui(Elevador e){
        if(e.cheio() || !e.serve(e.getAndarAtual())){
            return false;
        }
        for (Pessoa p : andares.get(e.getAndarAtual()).getFila()){
            if(e.serve(p.getAndarDestino())){
                return true;
            }
        }
        return false;
    }

    private int destinoMaisProximo(Elevador e){
        int melhor = -1;
        int distancia = Integer.MAX_VALUE;

        for (Pessoa p : e.getPassageiros()){
            int d = Math.abs(p.getAndarDestino() - e.getAndarAtual());
            if(d<distancia){
                distancia = d;
                melhor = p.getAndarDestino();
            }
        }
        return melhor;
    }

    private Andar filaMaisAntigaCompativel(Elevador e){
        Andar melhor = null;
        int espera = -1;
        for(Andar a : andares){
            if (!e.serve(a.getNumero())){
                continue;
            }
            for (Pessoa p : a.getFila()){
                if(e.serve(p.getAndarDestino()) && (p.getTempoEspera() > espera || (p.getTempoEspera() == espera && (melhor == null || a.getNumero() < melhor.getNumero())))){
                    melhor = a;
                    espera = p.getTempoEspera();
                }
            }
        }
        return melhor;
    }

void mostrarEstado() {
        System.out.println("\nRELOGIO = " + relogio);

        for (Elevador e : elevadores) {
            System.out.println(
                    "Elevador " + e.getId()
                            + " | andar " + e.getAndarAtual()
                            + " | " + e.getEstado()
                            + " | passageiros " + e.getPassageiros()
            );
        }

        for (Andar a : andares) {
            System.out.println("Fila andar " + a.getNumero() + ": " + a.getFila());
        }
    }

    public void mostrarEstatisticas() {
        int emEspera = andares.stream()
                .mapToInt(a -> a.getFila().size())
                .sum();

        double media = pessoasEmbarcadas == 0
                ? 0
                : (double) somaEsperaEmbarque / pessoasEmbarcadas;

        System.out.println("Transportadas: " + transportadas);
        System.out.println("Atualmente em espera: " + emEspera);
        System.out.printf("Espera media ate embarque: %.2f ciclos%n", media);

        for (Elevador e : elevadores) {
            System.out.println(
                    "Viagens do elevador " + e.getId() + ": " + e.getViagens()
            );
         }
    }
}