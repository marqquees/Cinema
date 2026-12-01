package GrandeEcra.Admin;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Recipe {
    /**
     * Para cada uma das três salas, apresentar o número de bilhetes vendidos e o valor total faturado.
     * Incluir salas sem vendas, com valores a zero.
     */
    public static void recipeByRoom() {
        try {
            File file = new File("ficheiros/csv/GrandeEcra_Bilhetes.csv");
            Scanner scanner = new Scanner(file);
            int ticketSalaMar = 0, ticketSalaSol = 0, ticketSalaTerra = 0;
            float recipeSalaMar = 0, recipeSalaSol = 0, recipeSalaTerra = 0;

            scanner.nextLine();
            while (scanner.hasNextLine()) {
                String[] itemsLine = scanner.nextLine().split(";");

                if (itemsLine[6].equalsIgnoreCase("Mar")) {
                    ticketSalaMar++;
                    recipeSalaMar += Float.parseFloat(itemsLine[10]);
                } else if (itemsLine[6].equalsIgnoreCase("Sol")) {
                    ticketSalaSol++;
                    recipeSalaSol += Float.parseFloat(itemsLine[10]);
                } else {
                    ticketSalaTerra++;
                    recipeSalaTerra += Float.parseFloat(itemsLine[10]);
                }
            }

            System.out.println("\nRECEITA POR SALA");
            System.out.println("\nSALA MAR");
            System.out.println("Bilhetes: " + ticketSalaMar);
            System.out.printf("Receita: %.2f EUR%n", recipeSalaMar);

            System.out.println("\nSALA SOL");
            System.out.println("Bilhetes: " + ticketSalaSol);
            System.out.printf("Receita: %.2f EUR%n", recipeSalaSol);

            System.out.println("\nSALA TERRA");
            System.out.println("Bilhetes: " + ticketSalaTerra);
            System.out.printf("Receita: %.2f EUR%n", recipeSalaTerra);

        } catch (FileNotFoundException ex) {
            System.out.println("O respetivo ficheiro não foi encontrado.");
        }
    }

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
                System.out.println("\nNão existem vendas associadas ao filme " + filmTitle + ".");
            } else {
                System.out.println("\nFilme: " + filmTitle);
                System.out.println("Bilhetes vendidos: " + quantityOfTicketsSold);
                System.out.printf("Receita total: %.2f EUR%n", totalFilmRevenue);
            }
        } catch (FileNotFoundException ex) {
            System.out.println("O(s) respetivo(s) ficheiro(s) não foi/foram encontrado(s).");
        }
    }

    /**
     * Esta função calcula a receita total de cada filme e apresentar os três filmes com maior faturação, por ordem decrescente.
     * Para cada filme, imprime o título, número de bilhetes vendidos e a receita total.
     * Em caso de empate, ordena pelo título (ordem alfabética).
     * Se existirem menos de três filmes com vendas, apresentar apenas os existentes.
     */
    public static void highestGrossingFilm() {
        try {
            File fileTicket = new File("ficheiros/csv/GrandeEcra_Bilhetes.csv");
            Scanner scannerTicket = new Scanner(fileTicket);

            File fileFilm = new File("ficheiros/csv/GrandeEcra_Filmes.csv");
            Scanner scannerFilm = new Scanner(fileFilm);
            int quantityFilm = quantityLine(fileFilm);

            String[] titlesFilm = new String[quantityFilm];
            int[] totalTicketFilm = new int[quantityFilm];
            float[] totalRevenue = new float[quantityFilm];

            // Leitura do Catálogo de Filmes e Inicialização da Memória
            scannerFilm.nextLine();
            int index = 0;
            while (scannerFilm.hasNextLine() && index < quantityFilm) {
                String[] itemsFilm = scannerFilm.nextLine().split(";");
                titlesFilm[index] = itemsFilm[1];
                index++;
            }

            // Processamento do Histórico de Bilhetes e Acumulação dos Dados
            scannerTicket.nextLine();
            while (scannerTicket.hasNextLine()) {
                String[] itemsTicket = scannerTicket.nextLine().split(";");

                for (int i = 0; i < quantityFilm; i++) {
                    if (titlesFilm[i].equalsIgnoreCase(itemsTicket[5])) {
                        totalTicketFilm[i]++;
                        totalRevenue[i] += Float.parseFloat(itemsTicket[10]);
                        break;
                    }
                }
            }

            // Ordenação Decrescente por Receita (com Desempate Alfabético)
            for (int i = 0; i < quantityFilm - 1; i++) {
                int maximumIndex = i;

                for (int j = i + 1; j < quantityFilm; j++) {
                    if (totalRevenue[j] > totalRevenue[maximumIndex])
                        maximumIndex = j;
                    else if (totalRevenue[j] == totalRevenue[maximumIndex]) {
                        if (titlesFilm[j].compareToIgnoreCase(titlesFilm[maximumIndex]) < 0)
                            maximumIndex = j;
                    }
                }

                // Troca sincronizada dos valores nos três vetores
                if (maximumIndex != i) {
                    // Trocar Receita
                    float tempRevenue = totalRevenue[i];
                    totalRevenue[i] = totalRevenue[maximumIndex];
                    totalRevenue[maximumIndex] = tempRevenue;

                    // Trocar Bilhete(s)
                    int tempTicket = totalTicketFilm[i];
                    totalTicketFilm[i] = totalTicketFilm[maximumIndex];
                    totalTicketFilm[maximumIndex] = tempTicket;

                    // Trocar Título
                    String tempTitle = titlesFilm[i];
                    titlesFilm[i] = titlesFilm[maximumIndex];
                    titlesFilm[maximumIndex] = tempTitle;
                }
            }

            // Exibição Formatada do Top 3
            System.out.println("\nTOP 3 FILME COM MAIOR RECEITA");
            int limit = Math.min(3, quantityFilm);
            for (int i = 0; i < limit; i++) {
                System.out.println("\nPosição: " + (i + 1));
                System.out.println("Filme: " + titlesFilm[i]);
                System.out.println("Bilhete(s): " + totalTicketFilm[i]);
                System.out.printf("Receita %.2f EUR%n", totalRevenue[i]);
            }
        } catch (FileNotFoundException ex) {
            System.out.println("O(s) respetivo(s) ficheiro(s) não foi/foram encontrado(s).");
        }
    }

    /**
     * Esta função calcula o número de linha de um ficheiro considerando o cabeçalho.
     *
     * @param file caminho do ficheiro.
     * @return quantidade de linha.
     */
    public static int quantityLine(File file) {
        int counter = 0;
        try {
            Scanner scanner = new Scanner(file);

            scanner.nextLine();
            while (scanner.hasNextLine()) {
                scanner.nextLine();
                counter++;
            }
        } catch (FileNotFoundException ex) {
            System.out.println("O respetivo ficheiro não foi encontrado.");
        }
        return counter;
    }
}
