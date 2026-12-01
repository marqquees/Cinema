package GrandeEcra.Admin;

import GrandeEcra.GeneralLibrary;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class LibraryAdmin {

    /**
     * Esta função verifica se o utilizador tem a permissão para acessar o menu de Administrador.
     *
     * @return true se os dados inseridos estiverem corretos e false se não estiverem.
     */
    public static boolean isAdministrator() {
        try {
            File file = new File("ficheiros/csv/GrandeEcra_AdminLogin.csv");
            Scanner scanner = new Scanner(file);
            Scanner input = new Scanner(System.in);
            String userName, password;

            System.out.println("\nADMINISTRADOR");

            System.out.print("\nNome do Usuário: ");
            userName = input.next();

            System.out.print("Senha: ");
            password = input.next();

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] itensLine = line.split(";");

                if (userName.equals(itensLine[0]) && password.equals(itensLine[1])) {
                    scanner.close();
                    return true;
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Ficheiro não encontrado.");
        }
        return false;
    }

    /**
     * Apresentar um submenu com os nove ficheiros do projeto e permite selecionar cada um deles.
     * Imprime o conteúdo integral do ficheiro escolhido, incluindo o cabeçalho quando existir.
     * O ficheiro de autenticação é exclusivamente de consulta ADMIN.
     */
    public static void consultFile() {

        try {
            Scanner input = new Scanner(System.in);
            int option;

            System.out.println("\nCONSULTAR FICHEIROS");
            System.out.println("\n1. GrandeEcra_AdminLogin.csv");
            System.out.println("2. GrandeEcra_Bilhetes.csv");
            System.out.println("3. GrandeEcra_Filmes.csv");
            System.out.println("4. GrandeEcra_Quiz.csv");
            System.out.println("5. Sala_Mar.csv");
            System.out.println("6. Sala_Sol.csv");
            System.out.println("7. Sala_Terra.csv");
            System.out.println("8. GrandeEcra_Cartaz.txt");
            System.out.println("9. GrandeEcra_Copyright.txt");

            System.out.print("\nOpção: ");
            option = input.nextInt();
            System.out.println();

            switch (option) {
                case 1:
                    GeneralLibrary.printFile("ficheiros/csv/GrandeEcra_AdminLogin.csv");
                    break;
                case 2:
                    GeneralLibrary.printFile("ficheiros/csv/GrandeEcra_Bilhetes.csv");
                    break;
                case 3:
                    GeneralLibrary.printFile("ficheiros/csv/GrandeEcra_Filmes.csv");
                    break;
                case 4:
                    GeneralLibrary.printFile("ficheiros/csv/GrandeEcra_Quiz.csv");
                    break;
                case 5:
                    GeneralLibrary.printFile("ficheiros/csv/Sala_Mar.csv");
                    break;
                case 6:
                    GeneralLibrary.printFile("ficheiros/csv/Sala_Sol.csv");
                    break;
                case 7:
                    GeneralLibrary.printFile("ficheiros/csv/Sala_Terra.csv");
                    break;
                case 8:
                    GeneralLibrary.printFile("ficheiros/txt/GrandeEcra_Cartaz.txt");
                    break;
                case 9:
                    GeneralLibrary.printFile("ficheiros/txt/GrandeEcra_Copyright.txt");
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        } catch (InputMismatchException ex) {
            System.out.println("O tipo de dados inserido é inválido! Digite um número inteiro.");
        }
    }

    /**
     * Esta função calcula e imprime a partir do histórico de bilhetes, o número total de bilhetes vendidos,
     * a receita total e o valor médio por bilhete.
     * Se não existirem bilhetes, apresentar zero nos três indicadores.
     *
     * @param pathFile caminho para o ficheiro.
     */
    public static void generalSaleStatistic(String pathFile) {
        try {
            File file = new File(pathFile);
            Scanner scanner = new Scanner(file);
            float totalTicketRevenue = 0, averageTicketPrice;
            int totalTicketsSold = 0;

            // Avança uma linha para ignorar o cabeçalho.
            scanner.nextLine();
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] itemsLine = line.split(";");

                totalTicketsSold++;
                totalTicketRevenue += Float.parseFloat(itemsLine[10]);
            }

            System.out.println("\nESTATÍSTICAS GERAIS DE VENDAS");
            System.out.println("\nTotal de Bilhetes Vendidos: " + totalTicketsSold);
            System.out.printf("Receita total: %.2f EUR%n", totalTicketRevenue);
            averageTicketPrice = totalTicketRevenue / totalTicketsSold;
            System.out.printf("Valor médio por Bilhete: %.2f EUR%n", averageTicketPrice);

            scanner.close();
        } catch (FileNotFoundException ex) {
            System.out.println("Ficheiro não encontrado.");
        }
    }

    /**
     * Para cada uma das três salas, apresentar o número de bilhetes vendidos e o valor total faturado.
     * Incluir salas sem vendas, com valores a zero.
     */
    public static void recipePerRoom() {
        try {
            File file = new File("ficheiros/csv/GrandeEcra_Bilhetes.csv");
            Scanner scanner = new Scanner(file);
            int ticketSalaMar = 0, ticketSalaSol = 0, ticketSalaTerra = 0;
            float recipeSalaMar = 0, recipeSalaSol = 0, recipeSalaTerra = 0;

            scanner.nextLine();
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] itemsLine = line.split(";");

                if (itemsLine[6].equals("Mar")) {
                    ticketSalaMar++;
                    recipeSalaMar += Float.parseFloat(itemsLine[10]);
                } else if (itemsLine[6].equals("Sol")) {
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
            System.out.printf("Receita: %.2f %n", recipeSalaMar);

            System.out.println("\nSALA SOL");
            System.out.println("Bilhetes: " + ticketSalaSol);
            System.out.printf("Receita: %.2f %n", recipeSalaSol);

            System.out.println("\nSALA TERRA");
            System.out.println("Bilhetes: " + ticketSalaTerra);
            System.out.printf("Receita: %.2f %n", recipeSalaTerra);

            scanner.close();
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
