import java.util.ArrayList;

public class Predio{

    private ArrayList<Andar> andares;
    private ArrayList<Elevador> elevadores;

    public Predio(){
        andares = new ArrayList<Andar>();
        elevadores = new ArrayList<Elevador>();
    }

    for(int i = 0; i <= 10; i++){
        andares.add(new Andar(i));
    }

    for(int = 1; i <= 3; i++){
        elevadores.add(new Elevador(i));
    }
}