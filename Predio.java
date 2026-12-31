import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Predio {

    private ArrayList<Andar> andares = new ArrayList<Andar>();
    private ArrayList<Elevador> elevadores = new ArrayList<Elevador>();
    private Random random = new Random();

    private int relogio;
    private int proximoIdPessoa = 1;

    private int transportadas;
    private int somaEsperaEmbarque;
    private int pessoasEmbarcadas;

    public Predio() {
        for (int i = 0; i <= 10; i++) {
            andares.add(new Andar(i));
        }

        for (int i = 1; i <= 3; i++) {
            elevadores.add(new Elevador(i));
        }
    }

    public int getRelogio() {
        return relogio;
    }

    public Pessoa criarPedido(int origem, int destino) {
        if (origem < 0 || origem > 10 || destino < 0 || destino > 10 || origem == destino) {
            System.out.println("Erro: os andares devem estar entre 0 e 10 e ser diferentes.");
            return null;
        }

        if (origem > 0 && destino != 0) {
            System.out.println("Erro: dos andares 1 a 10, o destino tem de ser o andar 0.");
            return null;
        }

        Pessoa pessoa = new Pessoa(proximoIdPessoa, origem, destino);
        proximoIdPessoa++;

        andares.get(origem).addPessoa(pessoa);
        return pessoa;
    }

    public void simularPasso() {
        relogio++;

        aumentarTempoDeEspera();
        atualizarElevadores();
        escolherPedidosParaElevadores();
        tentarCriarPessoaAleatoria();
    }

    private void aumentarTempoDeEspera() {
        for (Andar andar : andares) {
            for (Pessoa pessoa : andar.getFila()) {
                pessoa.incrementarTempoEspera();
            }
        }
    }

    private void atualizarElevadores() {
        for (Elevador elevador : elevadores) {
            switch (elevador.getEstado()) {
                case SUBINDO:
                case DESCENDO:
                    elevador.avancarMovimento();
                    break;

                case DESEMBARCANDO:
                    List<Pessoa> pessoasQueSaem = elevador.desembarcar();
                    transportadas += pessoasQueSaem.size();

                    if (podeEmbarcarAqui(elevador)) {
                        elevador.iniciarEmbarque();
                    }
                    break;

                case EMBARCANDO:
                    embarcarPessoas(elevador);
                    break;

                case PARADO:
                    // Os elevadores parados sao tratados em escolherPedidosParaElevadores().
                    break;
            }
        }
    }

    private void embarcarPessoas(Elevador elevador) {
        Andar andarAtual = andares.get(elevador.getAndarAtual());
        ArrayList<Pessoa> pessoasQueEntram = new ArrayList<Pessoa>();

        for (Pessoa pessoa : andarAtual.getFila()) {
            if (elevador.getPassageiros().size() + pessoasQueEntram.size() >= 6) {
                break;
            }

            if (elevador.serve(pessoa.getAndarDestino())) {
                pessoasQueEntram.add(pessoa);
            }
        }

        for (Pessoa pessoa : pessoasQueEntram) {
            andarAtual.removePessoa(pessoa);
            somaEsperaEmbarque += pessoa.getTempoEspera();
            pessoasEmbarcadas++;
        }

        elevador.embarcar(pessoasQueEntram);
    }

    private void escolherPedidosParaElevadores() {
        for (Elevador elevador : elevadores) {
            if (elevador.getEstado() != EstadoElevador.PARADO) {
                continue;
            }

            if (podeEmbarcarAqui(elevador)) {
                elevador.iniciarEmbarque();
                continue;
            }

            int destinoPassageiro = destinoMaisProximo(elevador);
            if (destinoPassageiro >= 0) {
                elevador.iniciarViagem(destinoPassageiro);
                continue;
            }

            if (!elevador.cheio()) {
                Andar chamada = filaMaisAntigaCompativel(elevador);

                if (chamada != null) {
                    elevador.iniciarViagem(chamada.getNumero());
                }
            }
        }
    }

    private boolean podeEmbarcarAqui(Elevador elevador) {
        if (elevador.cheio() || !elevador.serve(elevador.getAndarAtual())) {
            return false;
        }

        Andar andarAtual = andares.get(elevador.getAndarAtual());

        for (Pessoa pessoa : andarAtual.getFila()) {
            if (elevador.serve(pessoa.getAndarDestino())) {
                return true;
            }
        }

        return false;
    }

    private int destinoMaisProximo(Elevador elevador) {
        int melhorDestino = -1;
        int menorDistancia = Integer.MAX_VALUE;

        for (Pessoa pessoa : elevador.getPassageiros()) {
            int distancia = Math.abs(pessoa.getAndarDestino() - elevador.getAndarAtual());

            if (distancia < menorDistancia) {
                menorDistancia = distancia;
                melhorDestino = pessoa.getAndarDestino();
            }
        }

        return melhorDestino;
    }

    private Andar filaMaisAntigaCompativel(Elevador elevador) {
        Andar melhorAndar = null;
        int maiorEspera = -1;

        for (Andar andar : andares) {
            if (!elevador.serve(andar.getNumero())) {
                continue;
            }

            for (Pessoa pessoa : andar.getFila()) {
                if (!elevador.serve(pessoa.getAndarDestino())) {
                    continue;
                }

                boolean esperaMais = pessoa.getTempoEspera() > maiorEspera;
                boolean empateEAndarMenor = pessoa.getTempoEspera() == maiorEspera
                        && (melhorAndar == null || andar.getNumero() < melhorAndar.getNumero());

                if (esperaMais || empateEAndarMenor) {
                    melhorAndar = andar;
                    maiorEspera = pessoa.getTempoEspera();
                }
            }
        }

        return melhorAndar;
    }

    private void tentarCriarPessoaAleatoria() {
        if (random.nextDouble() < 0.40) {
            int origem = random.nextInt(11);
            int destino;

            if (origem == 0) {
                destino = 1 + random.nextInt(10);
            } else {
                destino = 0;
            }

            criarPedido(origem, destino);
        }
    }

    public void mostrarEstado() {
        System.out.println("\nRelogio: " + relogio);

        for (Elevador elevador : elevadores) {
            System.out.println(
                    "Elevador " + elevador.getId()
                            + " | andar " + elevador.getAndarAtual()
                            + " | estado " + elevador.getEstado()
                            + " | passageiros " + elevador.getPassageiros()
            );
        }

        for (Andar andar : andares) {
            System.out.println("Fila do andar " + andar.getNumero() + ": " + andar.getFila());
        }
    }

    public void mostrarEstatisticas() {
        int pessoasEmEspera = 0;

        for (Andar andar : andares) {
            pessoasEmEspera += andar.getNumeroPessoa();
        }

        double esperaMedia = 0;
        if (pessoasEmbarcadas > 0) {
            esperaMedia = (double) somaEsperaEmbarque / pessoasEmbarcadas;
        }

        System.out.println("Pessoas transportadas: " + transportadas);
        System.out.println("Pessoas atualmente em espera: " + pessoasEmEspera);
        System.out.printf("Tempo medio de espera: %.2f ciclos%n", esperaMedia);

        for (Elevador elevador : elevadores) {
            System.out.println(
                    "Viagens do elevador " + elevador.getId() + ": " + elevador.getViagens()
            );
        }
    }
}
