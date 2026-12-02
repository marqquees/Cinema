package GrandeEcra.Admin;

import GrandeEcra.Main;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuAdmin {
    public static void menuAdmin() {
        try {
            Scanner input = new Scanner(System.in);
            int option;

            if (Administrator.isAdministrator()) {
                do {
                    System.out.println("\nMENU DO ADMINISTRADOR");
                    System.out.println("\n1. Consultar ficheiros.");
                    System.out.println("2. Estatísticas gerais de vendas.");
                    System.out.println("3. Receita por sala.");
                    System.out.println("4. Receita por filme.");
                    System.out.println("5. Top 3 filmes com maior receita.");
                    System.out.println("6. Restaurar a lotação de uma sala.");
                    System.out.println("0. Voltar.");

                    System.out.print("\nOpção: ");
                    option = input.nextInt();

                    switch (option) {
                        case 1:
                            Consult.consultFile();
                            break;
                        case 2:
                            Statistic.generalSaleStatistic();
                            break;
                        case 3:
                            Recipe.recipeByRoom();
                            break;
                        case 4:
                            Recipe.recipeByFilm();
                            break;
                        case 5:
                            Recipe.highestGrossingFilm();
                            break;
                        case 6:
                            System.out.println("\nEm desenvolvimento...");
                            break;
                        case 0:
                            Main.MainMenu();
                            break;
                        default:
                            System.out.print("Opção inválida! Digite novamente.");
                            break;
                    }
                } while (option != 0);
            } else {
                System.out.println("\nSenha inválida!");
                Main.MainMenu();
            }
        } catch (InputMismatchException ex) {
            System.out.println("O tipo de dados inserido é inválido! Digite um número inteiro.");
        }
    }
}
