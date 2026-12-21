import java.util.ArrayList;

public class Elevador {
    private E1 elevador1; //Elevador 1: Andar 0 a 5
    private E2 elevador2; //Elevador 2: Andar 0 e 6 a 10
    private E3 elevador3; //Elevador 3: Andar 0 a 10
    private int id;
    private int andarAtual;
    private EstadoElevador estado;
    private ArrayList<Pessoa> passageiros;
    private int capacidade;
    private int viagens;

    public void elevador(int andarAtual){
        this.capacidade=6;
        this.viagens=0;
        if(andarAtual==0){
            
        }
    }
    
}
