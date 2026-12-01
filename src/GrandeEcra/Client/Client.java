package GrandeEcra.Client;

import GrandeEcra.GeneralLibrary;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Client {
    public static void menuCustomer() {
        try {
            Scanner input = new Scanner(System.in);
            int option;

            do {
                System.out.println("\nMENU DO CLIENTE");
                System.out.println("\n1. Novo registo.");
                System.out.println("2. Consultar cartaz cinematográfico.");
                System.out.println("3. Pesquisar filmes.");
                System.out.println("4. Visualizar mapa de uma sala.");
                System.out.println("5. Reservar bilhetes.");
                System.out.println("6. Recomendar filmes.");
                System.out.println("7. Quiz cinematográfico.");
                System.out.println("0. Voltar.");

                System.out.print("\nOpção: ");
                option = input.nextInt();

                switch (option) {
                    case 1:
                        New.newCustomer();
                        break;
                    case 2:
                        View.viewMoviePosters();
                        break;
                    case 3:
                        Search.searchMovie();
                        break;
                    case 4:
                        viewRoomMap();
                        break;
                    default:
                        break;
                }
            } while (option != 0);
        } catch (InputMismatchException ex) {
            System.out.println("O tipo de dados inserido é inválido! Digite um número inteiro.");
        }
    }

    /**
     * Permitir selecionar uma das três salas. Lê o respetivo CSV e apresentar o mapa.
     */
    public static void viewRoomMap() {
        Scanner input = new Scanner(System.in);
        int option;

        try {
            do {
                System.out.println("\nVISUALIZAR O MAPA DE UMA SALA");

                System.out.println("\n1. Sala Mar");
                System.out.println("2. Sala Terra");
                System.out.println("3. Sala Sol");

                System.out.print("\nSelecione uma sala: ");
                option = input.nextInt();

                switch (option) {
                    case 1:
                        LibraryClient.room("ficheiros/csv/Sala_Mar.csv", "MAR");
                        break;
                    case 2:
                        LibraryClient.room("ficheiros/csv/Sala_Terra.csv", "TERRA");
                        break;
                    case 3:
                        LibraryClient.room("ficheiros/csv/Sala_Sol.csv", "SOL");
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
}
