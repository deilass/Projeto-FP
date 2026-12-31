/*
 * FUNDAMENTOS DE PROGRAMACAO — Simulador de elevadores
 * Grupo: David Miguel Barroso Lucero, Goncalo Cesario Henriques, Goncalo Arsenio Cardim
 * Numeros: 2026181894, 2026184112, 2026180871
 * Professora Teórica: Paula Miranda
 * Professor Laboratório: Pedro Mesquita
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
