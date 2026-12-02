package GrandeEcra.Client;

import GrandeEcra.Main;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuClient {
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
                        View.viewRoomMap();
                        break;
                    case 5:
                        System.out.println("\nEm desenvolvimento...");
                        break;
                    case 6:
                        Recommend.recommendFilm();
                        break;
                    case 7:
                        System.out.println("\nEm desenvolvimento...");
                        break;
                    case 0:
                        Main.MainMenu();
                    default:
                        break;
                }
            } while (option != 0);
        } catch (InputMismatchException ex) {
            System.out.println("O tipo de dados inserido é inválido! Digite um número inteiro.");
        }
    }


}
