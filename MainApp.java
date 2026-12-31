/*
 * FUNDAMENTOS DE PROGRAMACAO — Simulador de elevadores
*
 * Grupo: David Miguel Barroso Lucero, Gonçalo Cesário Henriques, Gonçalo Arsénio Cardim
 * Numeros: 2026181894, 2026184112, 2026180871
 * Professora Teórica: Paula Miranda (TP1)
 * Professor Laboratório: Pedro Mesquita (PL2)
 *
 * Politica de funcionamento dos elevadores:
 * - O elevador 1 serve os andares 0 a 5.
 * - O elevador 2 serve o andar 0 e os andares 6 a 10.
 * - O elevador 3 serve todos os andares, do 0 ao 10.
 * - Do andar 0, cada pessoa escolhe um destino entre 1 e 10. Dos restantes
 *   andares, o destino e sempre o andar 0.
 * - Um elevador parado embarca primeiro pessoas compativeis que estejam no
 *   andar onde se encontra. Se nao houver, escolhe a fila compativel cuja
 *   pessoa espera ha mais tempo. Em caso de empate, escolhe o andar menor.
 * - Os elevadores sao considerados por ordem de ID e levam no maximo seis
 *   pessoas. Cada ciclo de movimento desloca o elevador um andar.
 * - Desembarque e embarque ocupam ciclos separados. O tempo de espera aumenta
 *   uma unidade por ciclo para cada pessoa que continua numa fila.
 * - Em cada ciclo existe 40% de probabilidade de aparecer uma nova pessoa.
 */

import java.util.Scanner;

public class MainApp {

    private static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        Predio predio = new Predio();
        int opcao = 0;

        while (opcao != 99) {
            mostrarMenu();
            opcao = lerInteiro("Opcao: ");

            switch (opcao) {
                case 1:
                    criarPedido(predio);
                    break;

                case 2:
                    predio.simularPasso();
                    System.out.println("Ciclo " + predio.getRelogio() + " concluido.");
                    break;

                case 3:
                    predio.simularPasso();
                    predio.mostrarEstado();
                    break;

                case 4:
                    predio.mostrarEstado();
                    break;

                case 5:
                    predio.mostrarEstatisticas();
                    break;

                case 99:
                    System.out.println("Simulacao terminada.");
                    break;

                default:
                    System.out.println("Opcao invalida.");
                    break;
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("=== SIMULADOR DE ELEVADORES ===");
        System.out.println("1 - Criar pedido");
        System.out.println("2 - Avancar um ciclo");
        System.out.println("3 - Avancar um ciclo e mostrar o estado");
        System.out.println("4 - Mostrar filas e elevadores");
        System.out.println("5 - Mostrar estatisticas");
        System.out.println("99 - Sair");
    }

    private static void criarPedido(Predio predio) {
        int origem = lerInteiro("Andar de origem (0-10): ");
        int destino;

        if (origem == 0) {
            destino = lerInteiro("Andar de destino (1-10): ");
        } else {
            destino = 0;
            System.out.println("O destino sera o andar 0.");
        }

        Pessoa pessoa = predio.criarPedido(origem, destino);

        if (pessoa != null) {
            System.out.println(
                    "Pedido " + pessoa.getId()
                            + " adicionado a fila do andar " + origem + "."
            );
        }
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = teclado.nextLine();

            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException erro) {
                System.out.println("Escreve um numero inteiro, por favor.");
            }
        }
    }
}
