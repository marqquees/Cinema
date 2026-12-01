package GrandeEcra.Admin;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LibraryAdmin {
    /**
     * Esta função solicitar o título de um filme e apresenta a quantidade de bilhetes vendidos e
     * a receita total do filme associado.
     * Caso não existam vendas para o título introduzido, informa o mesmo ao utilizador.
     */
    public static void recipeByFilm() {
        try {
            File fileFilm = new File("ficheiros/csv/GrandeEcra_Filmes.csv");
            Scanner scannerFilm = new Scanner(fileFilm);

            File fileTicket = new File("ficheiros/csv/GrandeEcra_Bilhetes.csv");
            Scanner scannerTicket = new Scanner(fileTicket);

            Scanner input = new Scanner(System.in);
            String filmTitle;
            int quantityOfTicketsSold = 0;
            float totalFilmRevenue = 0;
            boolean hasFilm = false;

            System.out.println("\nRECEITA POR FILME");
            System.out.print("\nTítulo do Filme: ");
            filmTitle = input.nextLine();

            scannerFilm.nextLine();
            while (scannerFilm.hasNextLine()) {
                String[] itemLineFilm = scannerFilm.nextLine().split(";");

                if (filmTitle.equalsIgnoreCase(itemLineFilm[1])) {
                    scannerTicket.nextLine();
                    while (scannerTicket.hasNextLine()) {
                        String[] itemLineTicket = scannerTicket.nextLine().split(";");

                        if (filmTitle.equalsIgnoreCase(itemLineTicket[5])) {
                            quantityOfTicketsSold++;
                            totalFilmRevenue += Float.parseFloat(itemLineTicket[10]);
                            hasFilm = true;
                        }
                    }
                }
            }
            if (!hasFilm) {
                System.out.println("\nNão existem vendas para o filme " + filmTitle + ".");
            } else {
                System.out.println("\nFilme: " + filmTitle);
                System.out.println("Bilhetes vendidos: " + quantityOfTicketsSold);
                System.out.printf("Receita total: %.2f %n", totalFilmRevenue);
            }
        } catch (FileNotFoundException ex) {
            System.out.println("O respetivo ficheiro não foi encontrado.");
        }
    }
}
