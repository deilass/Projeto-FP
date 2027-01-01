# Simulador de Elevadores

Projeto final da unidade curricular de **Fundamentos de Programação**. O programa simula o funcionamento de três elevadores num prédio com 11 andares, do rés-do-chão (andar 0) ao andar 10.

## Grupo

- David Miguel Barroso Lucero
- Gonçalo Cesário Henriques
- Gonçalo Arsénio Cardim 

## O que o programa faz

- Cria pedidos de pessoas e coloca-as na fila do andar de origem.
- Avança a simulação um ciclo de cada vez.
- Move os elevadores, faz embarques e desembarques.
- Aumenta o tempo de espera das pessoas que ainda estão nas filas.
- Gera uma nova pessoa aleatoriamente com 40% de probabilidade por ciclo.
- Mostra o estado dos elevadores e as filas dos andares.
- Apresenta estatísticas da simulação.

## Regras dos elevadores

| Elevador | Andares servidos |
| --- | --- |
| 1 | 0 a 5 |
| 2 | 0 e 6 a 10 |
| 3 | 0 a 10 |

Cada elevador leva no máximo seis pessoas. Uma pessoa que esteja no andar 0 escolhe um destino entre 1 e 10. Uma pessoa que esteja nos andares 1 a 10 vai para o andar 0.

Cada ciclo de simulação avança o relógio uma unidade. O elevador desloca-se um andar por ciclo. Embarque e desembarque ocupam ciclos separados. Mostrar o estado ou as estatísticas não avança o relógio.

Quando um elevador está parado, primeiro considera pessoas que esperam no andar onde está. Se não houver pedidos compatíveis nesse andar, escolhe a fila compatível cuja pessoa espera há mais tempo. Em caso de empate, escolhe o andar de número menor.

## Ficheiros do projeto

```text
Projeto-FP/
├── Andar.java
├── Elevador.java
├── EstadoElevador.java
├── MainApp.java
├── Pessoa.java
├── Predio.java
└── README.md
```

- `MainApp.java` apresenta o menu e contém o método `main`.
- `Pessoa.java` guarda o identificador, origem, destino e tempo de espera.
- `Andar.java` guarda o número do andar e a fila de pessoas.
- `Elevador.java` guarda a posição, estado, passageiros e número de viagens.
- `EstadoElevador.java` define os estados possíveis do elevador.
- `Predio.java` coordena os andares, elevadores, pedidos e ciclos da simulação.

## Como compilar e executar

É necessário ter o Java instalado. Abre o terminal na pasta `Projeto-FP` e executa:

```bash
javac *.java
java MainApp
```

## Menu

- `1` — criar um pedido manual;
- `2` — avançar um ciclo;
- `3` — avançar um ciclo e mostrar o estado;
- `4` — mostrar as filas e os elevadores;
- `5` — mostrar estatísticas;
- `99` — sair.

## Estatísticas apresentadas

- total de pessoas transportadas;
- total de pessoas que ainda estão à espera;
- tempo médio de espera até ao embarque;
- viagens registadas por elevador.
