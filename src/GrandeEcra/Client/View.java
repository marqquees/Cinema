package GrandeEcra.Client;

import GrandeEcra.GeneralLibrary;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class View {
    /**
     * A função imprime integralmente o conteúdo do Cartaz.
     */
    public static void viewMoviePosters() {
        GeneralLibrary.printFile("ficheiros/txt/GrandeEcra_Cartaz.txt");
    }

    /**
     * Esta função permite selecionar uma das três salas. Lê o ficheiro CSV e apresenta o mapa.
     */
    public static void viewRoomMap() {
        try {
            Scanner input = new Scanner(System.in);
            int option;
            do {
                System.out.println("\nVISUALIZAR O MAPA DE UMA SALA");
                System.out.println("\n1. Sala Mar");
                System.out.println("2. Sala Terra");
                System.out.println("3. Sala Sol");

                System.out.print("\nSelecione uma sala: ");
                option = input.nextInt();

                switch (option) {
                    case 1:
                        room("ficheiros/csv/Sala_Mar.csv", "MAR");
                        break;
                    case 2:
                        room("ficheiros/csv/Sala_Terra.csv", "TERRA");
                        break;
                    case 3:
                        room("ficheiros/csv/Sala_Sol.csv", "SOL");
                        break;
                    default:
                        System.out.println("Opção inválida. Digite um número inteiro entre 1 e 3.");
                        break;
                }
            } while (option != 1 && option != 2 && option != 3);
        } catch (InputMismatchException ex) {
            System.out.println("O tipo de dados inserido é inválido! Digite um número inteiro.");
        }
    }

    /**
     * Esta função lê o ficheiro CSV e apresentar o mapa,
     * identificando as filas por letras (A, B, C, …) e os lugares por números, a partir de 1.
     * Usar O para lugares disponíveis e X para lugares ocupados.
     * Apresentar ainda a lotação total, lugares livres, lugares ocupados e taxa de ocupação atual.
     *
     * @param pathFile caminho do ficheiro.
     * @param roomName nome da sala.
     */
    public static void room(String pathFile, String roomName) {
        try {
            File file = new File(pathFile);
            Scanner scanner = new Scanner(file);

            int rowTotal = rowTotal(file);
            int columnTotal = columnTotal(file, ";");

            int[][] matrixRoom = new int[rowTotal][columnTotal];
            int totalCapacity, availableSeats = 0, occupiedSeats = 0, lineFill = 0;
            float occupancyRate;

            System.out.println("\nSALA " + roomName);
            System.out.println("\n     ECRÃ        ");
            System.out.println("===================");

            // Imprime os números das colunas.
            System.out.print("  ");
            for (int column = 1; column <= columnTotal; column++)
                System.out.printf("%3d", column);
            System.out.println();

            while (scanner.hasNextLine()) {
                String[] itemsLine = scanner.nextLine().split(";");

                for (int i = 0; i < itemsLine.length; i++)
                    matrixRoom[lineFill][i] = Integer.parseInt(itemsLine[i]);
                lineFill++;
            }

            for (int row = 0; row < rowTotal; row++) {
                // Imprime as letras das filas.
                char letterRow = (char) ('A' + row);
                System.out.printf("%-2c", letterRow);

                for (int column = 0; column < columnTotal; column++) {
                    if (matrixRoom[row][column] == 0) {
                        System.out.printf("%3s", "O");
                        availableSeats++;
                    } else {
                        System.out.printf("%3s", "X");
                        occupiedSeats++;
                    }
                }
                System.out.println();
            }
            System.out.println("===================");
            System.out.println("\nO: Disponível");
            System.out.println("X: Ocupado");

            totalCapacity = rowTotal * columnTotal;
            System.out.println("\nLotação total: " + totalCapacity + " lugares.");

            System.out.println("Lugares disponíveis: " + availableSeats);
            System.out.println("Lugares ocupados: " + occupiedSeats);

            occupancyRate = ((float) occupiedSeats / totalCapacity) * 100;
            System.out.printf("Taxa de Ocupação: %.2f%% %n", occupancyRate);
        } catch (FileNotFoundException ex) {
            System.out.println("Ficheiro não encontrado.");
        } catch (InputMismatchException ex) {
            System.out.println("O tipo de dados é inválido neste contexto!");
        }
    }

    /**
     * A função realiza a contagem do número de colunas de um ficheiro sem cabeçalho,
     * delimitado pelo separador.
     *
     * @param file      caminho do ficheiro.
     * @param separator separador.
     */
    public static int columnTotal(File file, String separator) {
        String[] itemLine = new String[0];
        try {
            Scanner scanner = new Scanner(file);
            itemLine = scanner.nextLine().split(separator);
        } catch (FileNotFoundException ex) {
            System.out.print("O respetivo ficheiro não foi encontrado.");
        }
        return itemLine.length;
    }

    /**
     * A função realiza a contagem do número de linhas de um ficheiro sem cabeçalho.
     *
     * @param file caminho do ficheiro.
     */
    public static int rowTotal(File file) {
        int lineNumber = 0;
        try {
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                scanner.nextLine();
                lineNumber++;
            }
        } catch (FileNotFoundException ex) {
            System.out.print("O respetivo ficheiro não foi encontrado.");
        }
        return lineNumber;
    }
}
